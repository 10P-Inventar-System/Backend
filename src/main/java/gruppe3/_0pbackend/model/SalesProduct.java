package gruppe3._0pbackend.model;

import jakarta.persistence.*;

import java.util.Objects;

// Et produkt, der sælges i caféen (fx "C/L - Mælk" eller "Espresso").
// Navnene matcher kolonnerne i CSV-filerne og er unikke, så et produkt kun findes én gang.
@Entity
@Table(name = "sales_products")
public class SalesProduct {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    @ManyToOne
    @JoinColumn(name = "cup_type_id")
    private CupType cupType;

    public SalesProduct() {

    }

    public SalesProduct(String name) {
        this.name = name;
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

    public CupType getCupType() {
        return cupType;
    }

    public void setCupType(CupType cupType) {
        this.cupType = cupType;
    }

    // Navnet er unikt, så to SalesProduct er "det samme produkt", hvis navnet er ens.
    // Det er vigtigt, fordi SalesProduct bruges som nøgle i DailySales.salesMap.
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof SalesProduct other)) return false;
        return Objects.equals(getName(), other.getName());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getName());
    }
}
