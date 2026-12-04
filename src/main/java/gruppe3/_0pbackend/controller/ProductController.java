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

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public List<ProductDTO> getAllProducts() {
        return productService.getAll();
    }
}
