package gruppe3._0pbackend.mapper;

import gruppe3._0pbackend.model.Product;
import gruppe3._0pbackend.model.dto.ProductDTO;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper implements Mapper<Product, ProductDTO> {
    @Override
    public ProductDTO mapTo(Product product) {
        return new ProductDTO(
                product.getName(),
                product.getOrderStatus(),
                product.getStockStatus()
        );
    }

    @Override
    public Product mapFrom(ProductDTO productDTO) {
        return new Product(
                productDTO.name(),
                productDTO.orderStatus(),
                productDTO.stockStatus()
        );
    }
}