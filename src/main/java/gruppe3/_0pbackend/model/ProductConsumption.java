package gruppe3._0pbackend.model;

import gruppe3._0pbackend.model.enums.ConsumptionUnit;
import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "product_consumption")
public class ProductConsumption {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Mange ProductConsumption kan tilhøre ét salgsprodukt. (fx espressobønne og mælk kan tilhøre samme salgsprodukt/C/L - mælk)
    @ManyToOne
    @JoinColumn(name = "sales_product_id")
    private SalesProduct salesProduct;

    // Mange ProductConsumption kan referere til samme lagerprodukt. (fx C/L - mælk og Flat white - havre bruger begge Espressobønne.)
    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;

    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    private ConsumptionUnit unit;

    public ProductConsumption() {
    }

    public ProductConsumption(
            SalesProduct salesProduct,
            Product product,
            BigDecimal amount,
            ConsumptionUnit unit) {
        this.salesProduct = salesProduct;
        this.product = product;
        this.amount = amount;
        this.unit = unit;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public SalesProduct getSalesProduct() {
        return salesProduct;
    }

    public void setSalesProduct(SalesProduct salesProduct) {
        this.salesProduct = salesProduct;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public ConsumptionUnit getUnit() {
        return unit;
    }

    public void setUnit(ConsumptionUnit unit) {
        this.unit = unit;
    }

}
