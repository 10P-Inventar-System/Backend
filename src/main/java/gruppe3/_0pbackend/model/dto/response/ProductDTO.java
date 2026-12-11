package gruppe3._0pbackend.model.dto.response;

import gruppe3._0pbackend.model.enums.OrderStatus;
import gruppe3._0pbackend.model.enums.StockStatus;

public record ProductDTO(
        Long id,
        String name,
        OrderStatus orderStatus,
        StockStatus stockStatus
) {

}
