package org.example.resfullapiite.mapper;

import org.example.resfullapiite.dto.order.OrderItemResponse;
import org.example.resfullapiite.dto.order.OrderRequest;
import org.example.resfullapiite.dto.order.OrderResponse;
import org.example.resfullapiite.entity.Order;
import org.example.resfullapiite.entity.OrderLine;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.math.BigDecimal;

@Mapper(componentModel = "spring")
public interface OrderMapper {

    @Mapping(target = "customerId", source = "customer.id")
    @Mapping(target = "customerName", source = "customer.email")
    @Mapping(target = "total", expression = "java(calculateTotal(order))")
    @Mapping(target = "subTotal", expression = "java(calculateSubTotal(order))")
    OrderResponse toResponse (Order order);

    @Mapping(target = "productId", source = "product.id")
    @Mapping(target = "productName", source = "product.name")
    @Mapping(target = "thumbnail", source = "product.thumbnail")
    @Mapping(target = "lineTotal", expression = "java(orderLine.getUnitPrice().multiply(java.math.BigDecimal.valueOf(orderLine.getQuantity())))")
    OrderItemResponse toOrderItemResponse(OrderLine orderLine);

    default BigDecimal calculateSubTotal(Order order) {
        if (order.getItem() == null) {
            return BigDecimal.ZERO;
        }

        return order.getItem().stream()
                .map(line-> line.getUnitPrice().multiply(BigDecimal.valueOf(line.getQuantity())) )
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
    default BigDecimal calculateTotal(Order order) {
        BigDecimal discount = order.getDiscount() == null ?
                BigDecimal.ZERO
                : order.getDiscount();
        return calculateSubTotal(order).subtract(discount);
    }



    Order toOrder(OrderRequest orderRequest);

}
