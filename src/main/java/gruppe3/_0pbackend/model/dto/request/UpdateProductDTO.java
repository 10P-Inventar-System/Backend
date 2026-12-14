package gruppe3._0pbackend.model.dto.request;

import gruppe3._0pbackend.model.enums.OrderStatus;
import gruppe3._0pbackend.model.enums.StockStatus;

public record UpdateProductDTO(
        Long id,
        OrderStatus orderStatus,
        StockStatus stockStatus
) {

}