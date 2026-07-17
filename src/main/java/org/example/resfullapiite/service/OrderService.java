package org.example.resfullapiite.service;

import org.example.resfullapiite.dto.order.OrderRequest;
import org.example.resfullapiite.dto.order.OrderResponse;

import java.util.List;

public interface OrderService {
    OrderResponse createOrder(OrderRequest orderRequest);
    List<OrderResponse> findAllOrders();
    List<OrderResponse> findAllOrdersByCustomerId(Integer customerId);

}
