
package gruppe3._0pbackend.config;

import gruppe3._0pbackend.model.Product;
import gruppe3._0pbackend.model.enums.ConsumptionUnit;
import gruppe3._0pbackend.model.enums.OrderStatus;
import gruppe3._0pbackend.model.enums.StockStatus;
import gruppe3._0pbackend.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final ProductRepository productRepository;

    public DataInitializer(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public void run(String... args) {

        createProduct("Sødmælk", 60000, ConsumptionUnit.ML, 60000);
        createProduct("Havremælk", 40000, ConsumptionUnit.ML, 40000);

        createProduct("Espressobønner", 10000, ConsumptionUnit.GRAM, 10000);
        createProduct("Filterbønner", 5000, ConsumptionUnit.GRAM, 5000);

        createProduct("Vanilje sirup", 1000, ConsumptionUnit.ML, 1000);
        createProduct("Karamel sirup", 1000, ConsumptionUnit.ML, 1000);

        createProduct("Stor papkop", 400, ConsumptionUnit.STK, 400);
        createProduct("Mellem papkop", 400, ConsumptionUnit.STK, 400);
        createProduct("Lille papkop", 400, ConsumptionUnit.STK, 400);
        createProduct("Plastkop", 400, ConsumptionUnit.STK, 400);

        createProduct("Store låg", 400, ConsumptionUnit.STK, 400);
        createProduct("Mellem låg", 400, ConsumptionUnit.STK, 400);
        createProduct("Plastlåg", 400, ConsumptionUnit.STK, 400);

        createProduct("Rørsukker", 400, ConsumptionUnit.STK, 400);
        createProduct("Rørepinde", 500, ConsumptionUnit.STK, 500);
        createProduct("Sugerør", 500, ConsumptionUnit.STK, 500);
    }

    private void createProduct(String name, double quantity,
                               ConsumptionUnit unit, double packageSize) { // Hjælpemetode --> sikrer at vi ikke overskriver eksisterende aktuelle beholdning, når backend genstartes.

        if (productRepository.findByName(name).isEmpty()) {

            Product product = new Product(
                    name,
                    quantity,
                    unit,
                    packageSize,
                    OrderStatus.DELIVERED,
                    StockStatus.GREEN
            );

            productRepository.save(product);
        }
    }
}
