package gruppe3._0pbackend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long productId;
    private String name;
    private String description;
    private int quantity;

    @Enumerated(EnumType.STRING)
    private OrderStatus orderStatus;

    @Enumerated(EnumType.STRING)
    private StockStatus stockStatus;

    public Product() {}

    public Product(String name, String description, int quantity, OrderStatus orderStatus, StockStatus stockStatus) {
        this.name = name;
        this.description = description;
        this.quantity = quantity;
        this.orderStatus = orderStatus;
        this.stockStatus = stockStatus;
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public OrderStatus getOrderStatus() { return orderStatus; }

    public void setOrderStatus(OrderStatus orderStatus) { this.orderStatus = orderStatus; }

    public StockStatus getStockStatus() { return stockStatus; }

    public void setStockStatus(StockStatus stockStatus) { this.stockStatus = stockStatus; }
}