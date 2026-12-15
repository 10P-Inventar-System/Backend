package gruppe3._0pbackend.service;

import gruppe3._0pbackend.model.enums.StockStatus;
import org.springframework.stereotype.Component;

@Component
public class StockStatusCalculator {

    public StockStatus calculate(double quantity, double avgDailyUsage) {
        if (quantity <= 0) {
            return StockStatus.RED;
        }
        if (avgDailyUsage <= 0) {
            return StockStatus.GREEN;
        }

        double daysLeft = quantity / avgDailyUsage;
        if (daysLeft >= 7) {
            return StockStatus.GREEN;
        }
        if (daysLeft >= 2) {
            return StockStatus.YELLOW;
        }
        return StockStatus.RED;
    }
}
