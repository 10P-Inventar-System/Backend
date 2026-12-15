package gruppe3._0pbackend.model;

import gruppe3._0pbackend.model.enums.ConsumptionUnit;
import gruppe3._0pbackend.model.enums.OrderStatus;
import gruppe3._0pbackend.model.enums.StockStatus;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private double quantity;

    @Enumerated(EnumType.STRING)
    private ConsumptionUnit unit;

    private double packageSize;

    @Enumerated(EnumType.STRING)
    private OrderStatus orderStatus;

    @Enumerated(EnumType.STRING)
    private StockStatus stockStatus; // Color: Red, yellow, green

    @OneToMany(mappedBy = "product")
    private List<ProductConsumption> consumptions = new ArrayList<>();

    public Product(String name, double quantity, ConsumptionUnit unit, double packageSize, OrderStatus orderStatus, StockStatus stockStatus) {
        this.name = name;
        this.quantity = quantity;
        this.unit = unit;
        this.packageSize = packageSize;
        this.orderStatus = orderStatus;
        this.stockStatus = stockStatus;
    }

    protected Product() {
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getQuantity() {
        return quantity;
    }

    public void setQuantity(double quantity) {
        this.quantity = quantity;
    }

    public ConsumptionUnit getUnit() {
        return unit;
    }

    public void setUnit(ConsumptionUnit unit) {
        this.unit = unit;
    }

    public double getPackageSize() {
        return packageSize;
    }

    public void setPackageSize(double packageSize) {
        this.packageSize = packageSize;
    }

    public OrderStatus getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(OrderStatus orderStatus) {
        this.orderStatus = orderStatus;
    }

    public StockStatus getStockStatus() {
        return stockStatus;
    }

    public void setStockStatus(StockStatus stockStatus) {
        this.stockStatus = stockStatus;
    }

    public List<ProductConsumption> getConsumptions() {
        return consumptions;
    }
}
