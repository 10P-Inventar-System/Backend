package gruppe3._0pbackend.repository;

import gruppe3._0pbackend.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
