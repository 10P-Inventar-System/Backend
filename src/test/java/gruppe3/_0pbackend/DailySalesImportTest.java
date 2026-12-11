package gruppe3._0pbackend;

import gruppe3._0pbackend.model.DailySales;
import gruppe3._0pbackend.model.enums.DayStatus;
import gruppe3._0pbackend.repository.DailySalesRepository;
import gruppe3._0pbackend.repository.SalesProductRepository;
import gruppe3._0pbackend.service.DailySalesImportService;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

// CSV-filerne importeres, når programmet starter. Her tjekker vi, hvad der ligger i databasen bagefter.
@SpringBootTest
@Transactional
class DailySalesImportTest {

    @Autowired
    private DailySalesRepository dailySalesRepository;

    @Autowired
    private SalesProductRepository salesProductRepository;

    @Autowired
    private DailySalesImportService importService;

    @Test
    void allDaysAreImported() {
        List<DailySales> days = dailySalesRepository.findAll();

        assertEquals(100, days.size());
        assertEquals(58, days.stream().filter(d -> d.getDayStatus() == DayStatus.OPEN).count());
        assertEquals(42, days.stream().filter(d -> d.getDayStatus() == DayStatus.CLOSED).count());
    }

    @Test
    void salesAreLinkedToTheElevenSalesProducts() {
        int totalSales = dailySalesRepository.findAll().stream().mapToInt(d -> d.getSalesMap().size()).sum();

        assertEquals(11, salesProductRepository.count());
        assertEquals(638, totalSales);
    }

    @Test
    void openDayHasTheAmountsFromTheCsvFile() {
        DailySales day = dailySalesRepository.findByDate(LocalDate.of(2026, 4, 20)).orElseThrow();

        assertEquals(32, day.getProductSaleAmount("C/L - Mælk"));
        assertEquals(11, day.getProductSaleAmount("C/L - Havre"));
        assertEquals(4, day.getProductSaleAmount("Espresso"));
    }

    @Test
    void daysWithoutNumbersAreClosed() {
        // 25/04 er CLOSED i filen. 11/05 er OPEN i filen, men har ingen tal.
        for (LocalDate date : List.of(LocalDate.of(2026, 4, 25), LocalDate.of(2026, 5, 11))) {
            DailySales day = dailySalesRepository.findByDate(date).orElseThrow();

            assertEquals(DayStatus.CLOSED, day.getDayStatus());
            assertTrue(day.getSalesMap().isEmpty());
        }
    }

    @Test
    void importingAgainAddsNothing() throws Exception {
        assertEquals(0, importService.importAll());
    }
}
