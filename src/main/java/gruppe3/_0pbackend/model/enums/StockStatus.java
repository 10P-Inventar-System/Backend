package gruppe3._0pbackend.model.enums;

public enum StockStatus {
    GREEN("All good"),
    YELLOW("Check stock"),
    RED("Critical");

    StockStatus(String message) {
    }
}
