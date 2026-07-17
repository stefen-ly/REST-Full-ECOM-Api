package org.example.resfullapiite.dto.order;

import java.math.BigDecimal;
import java.util.List;

public record OrderRequest(
        Long customerId,
        String address ,
        String remark,
        BigDecimal discount ,
        List<OrderItemRequest> items
) {

}
