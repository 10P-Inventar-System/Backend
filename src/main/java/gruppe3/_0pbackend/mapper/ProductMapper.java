package gruppe3._0pbackend.mapper;

import gruppe3._0pbackend.model.Product;
import gruppe3._0pbackend.model.dto.ProductDTO;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper implements Mapper<Product, ProductDTO> {
    @Override
    public ProductDTO mapTo(Product product) {
        return new ProductDTO(
                product.getProductId(),
                product.getName(),
                product.getDescription(),
                product.getQuantity(),
                product.getOrderStatus(),
                product.getStockStatus()
        );
    }

    @Override
    public Product mapFrom(ProductDTO productDTO) {
        Product product = new Product();

                product.setName(productDTO.name());
                product.setDescription(productDTO.description());
                product.setQuantity(productDTO.quantity());

        return product;
    }
}