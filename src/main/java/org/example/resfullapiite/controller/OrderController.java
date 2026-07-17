package org.example.resfullapiite.controller;

import lombok.RequiredArgsConstructor;
import org.example.resfullapiite.dto.order.OrderRequest;
import org.example.resfullapiite.dto.order.OrderResponse;
import org.example.resfullapiite.service.OrderService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("api/v1/orders")
public class OrderController {
    private final OrderService orderService;

    @GetMapping
    public List<OrderResponse> getOrders() {
        return orderService.findAllOrders();
    }

    @PostMapping
    public OrderResponse createOrder(@RequestBody OrderRequest request){
        return orderService.createOrder(request);
    }
}
