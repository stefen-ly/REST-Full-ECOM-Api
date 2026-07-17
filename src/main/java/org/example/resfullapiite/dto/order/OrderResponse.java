package org.example.resfullapiite.dto.order;

import org.example.resfullapiite.enumtype.OrderStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record OrderResponse(
        Long id,
        Long customerId,
        String customerName,
        OrderStatus status ,
        BigDecimal subTotal,
        BigDecimal discount,
        BigDecimal total ,
        LocalDateTime orderedAt,
        List<OrderItemResponse> items
) {
}
