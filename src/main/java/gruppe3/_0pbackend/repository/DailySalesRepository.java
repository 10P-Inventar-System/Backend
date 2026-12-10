package gruppe3._0pbackend.repository;

import gruppe3._0pbackend.model.DailySales;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Optional;

@Repository
public interface DailySalesRepository extends JpaRepository<DailySales, Long> {
    Optional<DailySales> findByDate(LocalDate date);

}