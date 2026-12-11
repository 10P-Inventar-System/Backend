package gruppe3._0pbackend.repository;

import gruppe3._0pbackend.model.SalesProduct;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SalesProductRepository extends JpaRepository<SalesProduct, Long> {

    Optional<SalesProduct> findByName(String name);
}
