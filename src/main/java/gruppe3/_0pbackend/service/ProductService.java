package gruppe3._0pbackend.service;

import gruppe3._0pbackend.mapper.ProductMapper;
import gruppe3._0pbackend.model.Product;
import gruppe3._0pbackend.model.dto.response.ProductDTO;
import gruppe3._0pbackend.model.enums.OrderStatus;
import gruppe3._0pbackend.model.enums.StockStatus;
import gruppe3._0pbackend.repository.ProductRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;
    private final StockStatusService stockStatusService;

    public ProductService(ProductRepository productRepository, ProductMapper productMapper,
                          StockStatusService stockStatusService) {
        this.productRepository = productRepository;
        this.productMapper = productMapper;
        this.stockStatusService = stockStatusService;
    }

    @Transactional
    public List<ProductDTO> getAll() {
        List<Product> products = productRepository.findAll();
        stockStatusService.updateStockStatuses(products);

        return products.stream()
                .map(productMapper::mapTo)
                .toList();
    }

    @Transactional
    public ProductDTO getById(Long id) {
        var product = productRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Product with that id not found."));

        stockStatusService.updateStockStatuses(List.of(product));

        return productMapper.mapTo(product);
    }

    @Transactional
    public ProductDTO updateProductByName(ProductDTO productDTO) {
        Product product = findProductByName(productDTO.name());

        product.setOrderStatus(productDTO.orderStatus());
        product.setStockStatus(productDTO.stockStatus());

        Product savedProduct = productRepository.save(product);

        return productMapper.mapTo(savedProduct);
    }
    @Transactional
    public ProductDTO receivedProduct(String name) {
        Product product = findProductByName(name);

        if (product.getOrderStatus() != OrderStatus.PENDING) {
            throw new IllegalStateException("Product has not been ordered.");
        }

        product.setQuantity(product.getQuantity() + product.getPackageSize());
        product.setStockStatus(StockStatus.GREEN);
        product.setOrderStatus(OrderStatus.DELIVERED);

        Product savedProduct = productRepository.save(product);

        return productMapper.mapTo(savedProduct);
    }
    private Product findProductByName(String name) {
        return productRepository.findByName(name)
                .orElseThrow(() -> new EntityNotFoundException("Product with that name not found."));
    }
}
