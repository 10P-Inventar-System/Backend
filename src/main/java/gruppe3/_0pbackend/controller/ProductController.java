package gruppe3._0pbackend.controller;

import gruppe3._0pbackend.mapper.ProductMapper;
import gruppe3._0pbackend.model.Product;
import gruppe3._0pbackend.model.dto.ProductDTO;
import gruppe3._0pbackend.service.ProductService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;
    private final ProductMapper productMapper;

    public ProductController(ProductService productService, ProductMapper productMapper) {
        this.productService = productService;
        this.productMapper = productMapper;
    }

    @GetMapping
    public List<ProductDTO> getAllProducts() {
        return productService.getAllProducts()
                .stream()
                .map(productMapper::mapTo)
                .toList();
    }
}
