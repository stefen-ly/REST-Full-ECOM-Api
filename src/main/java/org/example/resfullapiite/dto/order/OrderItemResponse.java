package org.example.resfullapiite.dto.order;

import java.math.BigDecimal;

public record OrderItemResponse (
        Long productId,
        String productName,
        String thumbnail,
        Integer qty ,
        BigDecimal unitPrice,
        // unitPrice x qty
        BigDecimal lineTotal
){
}
