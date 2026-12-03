package gruppe3._0pbackend.model.dto;

import gruppe3._0pbackend.model.StockStatus;

public record ProductColorDTO(
        String name,
        StockStatus stockStatus
) {
}