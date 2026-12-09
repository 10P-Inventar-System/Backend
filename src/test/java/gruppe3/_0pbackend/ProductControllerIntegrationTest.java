package gruppe3._0pbackend;

import gruppe3._0pbackend.model.OrderStatus;
import gruppe3._0pbackend.model.Product;
import gruppe3._0pbackend.model.StockStatus;
import gruppe3._0pbackend.repository.ProductRepository;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class ProductControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ProductRepository productRepository;

    private Product mælk;

    @BeforeEach
    void setUp() {
        productRepository.deleteAll();
        mælk = productRepository.save(new Product("Mælkevejen", OrderStatus.DELIVERED, StockStatus.GREEN));
        productRepository.save(new Product("Choko", OrderStatus.DELIVERED, StockStatus.YELLOW));
    }

    @Test
    void getAll_returnsAllProducts() throws Exception {
        mockMvc.perform(get("/product/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));
    }

    @Test
    void getById_returnsTheProductWithItsColor() throws Exception {
        mockMvc.perform(get("/product/{id}", mælk.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("All good"))
                .andExpect(jsonPath("$.stockStatus").value("GREEN"));

    }

    @Test
    void updateColor_changesTheColor() throws Exception {
        mockMvc.perform(put("/product/color")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                            {"name": "Mælkevejen", "stockStatus": "YELLOW"}
                            """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.stockStatus").value("YELLOW"));

        mockMvc.perform(get("/product/{id}", mælk.getId()))
                .andExpect(jsonPath("$.stockStatus").value("YELLOW"));
    }
}