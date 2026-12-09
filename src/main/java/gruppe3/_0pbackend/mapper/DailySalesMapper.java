package gruppe3._0pbackend.mapper;

import gruppe3._0pbackend.model.DailySales;
import gruppe3._0pbackend.model.dto.DailySalesCsvDTO;
import gruppe3._0pbackend.model.enums.DayStatus;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

@Component
public class DailySalesMapper implements Mapper<DailySales, DailySalesCsvDTO> {

    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    @Override
    public DailySales mapFrom(DailySalesCsvDTO csv) {
        LocalDate date = LocalDate.parse(csv.getDate().trim(), DATE_FORMAT);

        Map<String, Integer> salesMap = new HashMap<>();
        addIfPresent(salesMap, "C/L - Mælk", csv.getClMilk());
        addIfPresent(salesMap, "C/L - Havre", csv.getClOat());
        addIfPresent(salesMap, "Flat White - Mælk", csv.getFlatWhiteMilk());
        addIfPresent(salesMap, "Flat White - Havre", csv.getFlatWhiteOat());
        addIfPresent(salesMap, "Cortado - Mælk", csv.getCortadoMilk());
        addIfPresent(salesMap, "Cortado - Havre", csv.getCortadoOat());
        addIfPresent(salesMap, "Americano", csv.getAmericano());
        addIfPresent(salesMap, "Iced Americano", csv.getIcedAmericano());
        addIfPresent(salesMap, "Iced Latte", csv.getIcedLatte());
        addIfPresent(salesMap, "Filter", csv.getFilter());
        addIfPresent(salesMap, "Espresso", csv.getEspresso());

        // En dag uden salgstal er en lukket dag uanset hvad status kolonnen siger
        DayStatus dayStatus = salesMap.isEmpty()
                ? DayStatus.CLOSED
                : DayStatus.valueOf(csv.getStatus().trim());

        return new DailySales(date, dayStatus, salesMap);
    }

    @Override
    public DailySalesCsvDTO mapTo(DailySales dailySales) {
        throw new UnsupportedOperationException("DailySales skal ikke mappes tilbage til CSV.");
    }

    private void addIfPresent(Map<String, Integer> map, String productName, Integer amount) {
        if (amount != null) {
            map.put(productName, amount);
        }
    }
}
