package gruppe3._0pbackend.model.dto;

import gruppe3._0pbackend.model.enums.OrderStatus;
import gruppe3._0pbackend.model.enums.StockStatus;

public record ProductDTO(
        String name,
        OrderStatus orderStatus,
        StockStatus stockStatus
) {

}
