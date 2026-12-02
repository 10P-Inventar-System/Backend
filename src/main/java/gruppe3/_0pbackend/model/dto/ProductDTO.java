package gruppe3._0pbackend.model.dto;

import gruppe3._0pbackend.model.OrderStatus;
import gruppe3._0pbackend.model.StockStatus;

public record ProductDTO(
        String name,
        OrderStatus orderStatus,
        StockStatus stockStatus
) {

}
