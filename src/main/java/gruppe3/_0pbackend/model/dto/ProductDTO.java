package gruppe3._0pbackend.model.dto;

import gruppe3._0pbackend.model.OrderStatus;
import gruppe3._0pbackend.model.StockStatus;

public record ProductDTO(
        Long productId,
        String name,
        String description,
        int quantity,
        OrderStatus orderStatus,
        StockStatus stockStatus
) {

}
