package gruppe3._0pbackend.model;

import gruppe3._0pbackend.model.enums.DayStatus;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Entity
@Table(name = "daily_sales", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"date"}) // Forhindrer to registreringer med samme dato i DB
})
public class DailySales {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate date;

    @Enumerated(EnumType.STRING) //Gemmer enum som String i DB, altså om cafeen var OPEN eller CLOSED(status
    @Column(nullable = false) //sikrer at alle registrerede dage har en status.
    private DayStatus dayStatus; // gemmer om cafeen var åben eller lukket den dag.

    // Antal solgte pr. salgsprodukt den dag. Nøglen er nu en rigtig SalesProduct (fremmednøgle sales_product_id),
    // så salgstallene kan kobles til produkter og senere til forbrug (ProductConsumption).
    // En lukket dag har et tomt map.
    @ElementCollection
    @CollectionTable(
            name = "daily_sales_items",
            joinColumns = @JoinColumn(name = "daily_sales_id")
    )
    @MapKeyJoinColumn(name = "sales_product_id")
    @Column(name = "quantity_sold")
    private Map<SalesProduct, Integer> salesMap;

    public DailySales(LocalDate date, DayStatus dayStatus, Map<SalesProduct, Integer> salesMap) {
        this.date = date;
        this.dayStatus = dayStatus;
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

    public DayStatus getDayStatus() {
        return dayStatus;
    }

    public void setDayStatus(DayStatus dayStatus) {
        this.dayStatus = dayStatus;

    }

    public Long getId() {
        return id;
    }

    public Map<SalesProduct, Integer> getSalesMap() {
        return salesMap;
    }

    // Antal solgt af ét produkt ud fra navn (fx "Espresso"). Returnerer null, hvis produktet ikke blev solgt den dag.
    public Integer getProductSaleAmount(String productName) {
        return salesMap.get(new SalesProduct(productName));
    }

    public List<Integer> getAllSaleAmounts() {
        return salesMap.values().stream().toList();
    }

}
