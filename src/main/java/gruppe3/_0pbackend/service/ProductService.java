package gruppe3._0pbackend.service;

import gruppe3._0pbackend.mapper.ProductMapper;
import gruppe3._0pbackend.model.Product;
import gruppe3._0pbackend.model.dto.ProductColorDTO;
import gruppe3._0pbackend.model.dto.ProductDTO;
import gruppe3._0pbackend.repository.ProductRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    public ProductService(ProductRepository productRepository, ProductMapper productMapper) {
        this.productRepository = productRepository;
        this.productMapper = productMapper;
    }

    public List<ProductDTO> getAll() {
        return productRepository.findAll()
                .stream()
                .map(productMapper::mapTo)
                .toList();
    }

    public ProductDTO getById(Long id) {
        var product = productRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Product with that id not found."));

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

    private Product findProductByName(String name) {
        return productRepository.findByName(name)
                .orElseThrow(() -> new EntityNotFoundException("Product with that name not found."));
    }

    @Transactional
    public ProductDTO updateColorByName(ProductColorDTO productColorDTO) {
        Product product = findProductByName(productColorDTO.name());

        product.setStockStatus(productColorDTO.stockStatus());

        Product savedProduct = productRepository.save(product);

        return productMapper.mapTo(savedProduct);

    }
}
