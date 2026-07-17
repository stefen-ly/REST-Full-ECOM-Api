package org.example.resfullapiite.dto.order;

public record OrderItemRequest(
        Long productId,
        Integer qty
) {
}
