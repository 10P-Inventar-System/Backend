package gruppe3._0pbackend.mapper;

import gruppe3._0pbackend.model.Product;
import gruppe3._0pbackend.model.dto.response.ProductDTO;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper implements MapperTo<Product, ProductDTO> {
    @Override
    public ProductDTO mapTo(Product product) {
        return new ProductDTO(
                product.getId(),
                product.getName(),
                product.getOrderStatus(),
                product.getStockStatus()
        );
    }
}