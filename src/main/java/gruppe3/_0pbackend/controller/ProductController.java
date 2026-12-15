package gruppe3._0pbackend.controller;

import gruppe3._0pbackend.model.dto.response.ProductDTO;
import gruppe3._0pbackend.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/product")
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/all")
    public ResponseEntity<List<ProductDTO>> getAll() {
        return ResponseEntity.ok(productService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductDTO> getById(@PathVariable("id") Long id) {
        return ResponseEntity.ok(productService.getById(id));
    }

    @PostMapping("/update")
    public ResponseEntity<ProductDTO> updateProductByName(@RequestBody ProductDTO productDTO) {
        return ResponseEntity.ok(productService.updateProductByName(productDTO));
    }

    @PostMapping("/receive/{name}")
    public ResponseEntity<ProductDTO> receiveProduct(@PathVariable("name") String name) {
        return ResponseEntity.ok(productService.receivedProduct(name));
    }

    @PostMapping("/calculate")
    public void calculateService() {
        productService.calculateStatus();
    }

}
