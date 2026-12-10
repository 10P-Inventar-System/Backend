package gruppe3._0pbackend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "sales_products")
public class SalesProduct {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @ManyToOne
    @JoinColumn(name = "cup_type_id")
    private CupType cupType;

    public SalesProduct() {

    }
}
