package gruppe3._0pbackend.service;

import gruppe3._0pbackend.model.DailySales;
import gruppe3._0pbackend.model.Product;
import gruppe3._0pbackend.model.ProductConsumption;
import gruppe3._0pbackend.model.SalesProduct;
import gruppe3._0pbackend.model.enums.DayStatus;
import gruppe3._0pbackend.repository.DailySalesRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;

@Service
public class StockStatusService {

    private final DailySalesRepository dailySalesRepository;
    private final StockStatusCalculator calculator;

    public StockStatusService(DailySalesRepository dailySalesRepository, StockStatusCalculator calculator) {
        this.dailySalesRepository = dailySalesRepository;
        this.calculator = calculator;
    }

    @Transactional
    public void updateStockStatuses(Collection<Product> products) {
        List<DailySales> openDays = dailySalesRepository.findByDayStatus(DayStatus.OPEN);

        for (Product product : products) {
            double usage = dailyUsageOf(product, openDays);
            product.setStockStatus(calculator.calculate(product.getQuantity(), usage));
        }
    }

    private double dailyUsageOf(Product product, List<DailySales> openDays) {
        double usage = 0;

        for (ProductConsumption consumption : product.getConsumptions()) {
            double soldPerDay = averageSoldPerDay(consumption.getSalesProduct(), openDays);
            usage += soldPerDay * consumption.getAmount().doubleValue();
        }

        return usage;
    }

    private double averageSoldPerDay(SalesProduct salesProduct, List<DailySales> openDays) {
        if (openDays.isEmpty()) {
            return 0;
        }

        double totalSold = 0;

        for (DailySales day : openDays) {
            totalSold += day.getSalesMap().getOrDefault(salesProduct, 0);
        }

        return totalSold / openDays.size();
    }
}
