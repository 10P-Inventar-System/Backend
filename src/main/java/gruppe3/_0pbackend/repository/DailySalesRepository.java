package gruppe3._0pbackend.repository;

import gruppe3._0pbackend.model.DailySales;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Optional;

@Repository
public interface DailySalesRepository extends JpaRepository<DailySales, Long> { // Fortæller Spring, at repository skal arbejde med vores DailySales-entitet.
// Long fortæller, hvilken datatype entitetens primære nøgle (id) har. Dette har vi defineret i DailySales-klassen.
    Optional<DailySales> findByDate(LocalDate date); // Metode til at finde DailySales ud fra dato.
} // Optional betyder, at der enten returneres en DailySales eller en tom værdi, hvis der ikke findes en salgsdag med den pågældende dato.
// <DailySales> fortæller Java hvordan resultatet skal returneres --> DailySales objekt.
// Vi bruger Arv / Inheritance, da vi vil arve funktionaliteten fra JpaRepository
// Ved at arve fra JpaRepository får vi automatisk CRUD-funktionalitet (Create, Read, Update, Delete) for vores DailySales-entitet.
// Så vi behøver ikke selv skrive SQL-forespørgsler til de almindelige databasehandlinger.