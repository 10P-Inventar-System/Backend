package gruppe3._0pbackend.mapper;

import gruppe3._0pbackend.model.DailySales;
import gruppe3._0pbackend.model.SalesProduct;
import gruppe3._0pbackend.model.dto.DailySalesCsvDTO;
import gruppe3._0pbackend.model.enums.DayStatus;
import gruppe3._0pbackend.repository.SalesProductRepository;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

// Laver en række fra CSV-filen (DailySalesCsvDTO) om til en DailySales.
@Component
public class DailySalesMapper implements Mapper<DailySales, DailySalesCsvDTO> {

    private final SalesProductRepository salesProductRepository;

    public DailySalesMapper(SalesProductRepository salesProductRepository) {
        this.salesProductRepository = salesProductRepository;
    }

    @Override
    public DailySales mapFrom(DailySalesCsvDTO csv) {
        Map<SalesProduct, Integer> sales = new HashMap<>();

        add(sales, "C/L - Mælk", csv.getClMilk());
        add(sales, "C/L - Havre", csv.getClOat());
        add(sales, "Flat White - Mælk", csv.getFlatWhiteMilk());
        add(sales, "Flat White - Havre", csv.getFlatWhiteOat());
        add(sales, "Cortado - Mælk", csv.getCortadoMilk());
        add(sales, "Cortado - Havre", csv.getCortadoOat());
        add(sales, "Americano", csv.getAmericano());
        add(sales, "Iced Americano", csv.getIcedAmericano());
        add(sales, "Iced Latte", csv.getIcedLatte());
        add(sales, "Filter", csv.getFilter());
        add(sales, "Espresso", csv.getEspresso());


        DayStatus status = sales.isEmpty() ? DayStatus.CLOSED : DayStatus.OPEN;
        LocalDate date = LocalDate.parse(csv.getDate().trim(), DateTimeFormatter.ofPattern("dd/MM/yyyy"));

        return new DailySales(date, status, sales);
    }

    @Override
    public DailySalesCsvDTO mapTo(DailySales dailySales) {
        throw new UnsupportedOperationException();
    }

    // Lægger produktet i mappet, hvis der står et tal i CSV-filen.
    private void add(Map<SalesProduct, Integer> sales, String name, Integer amount) {
        if (amount != null) {
            sales.put(findOrCreate(name), amount);
        }
    }

    private SalesProduct findOrCreate(String name) {
        return salesProductRepository.findByName(name)
                .orElseGet(() -> salesProductRepository.save(new SalesProduct(name)));
    }
}
