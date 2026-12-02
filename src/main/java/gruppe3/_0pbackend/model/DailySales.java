package gruppe3._0pbackend.model;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Entity
@Table(name = "daily_sales")
public class DailySales {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate date;

    @ElementCollection
    @CollectionTable(name = "daily_sales_items", joinColumns = @JoinColumn(name = "daily_sales_id"))
    @MapKeyColumn(name = "product_name")
    @Column(name = "quantity_sold")
    private Map<String, Integer> salesMap;

    public DailySales(LocalDate date, Map<String, Integer> salesMap) {
        this.date = date;
        this.salesMap = new HashMap<>(salesMap);
    }

    protected DailySales() {
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public Long getId() {
        return id;
    }

    public Integer getProductSaleAmount(String productName) {
        return salesMap.get(productName);
    }

    public List<Integer> getAllSaleAmounts() {
        return salesMap.values().stream().toList();
    }

}
