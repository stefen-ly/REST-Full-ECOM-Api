package org.example.resfullapiite.service.serviceImpl;

import lombok.RequiredArgsConstructor;
import org.example.resfullapiite.dto.order.OrderRequest;
import org.example.resfullapiite.dto.order.OrderResponse;
import org.example.resfullapiite.entity.Order;
import org.example.resfullapiite.entity.OrderLine;
import org.example.resfullapiite.enumtype.OrderStatus;
import org.example.resfullapiite.exception.NotfoundException;
import org.example.resfullapiite.mapper.OrderMapper;
import org.example.resfullapiite.repository.*;
import org.example.resfullapiite.service.OrderService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {
    private final OrderRepository orderRepository;
    private final OrderMapper orderMapper;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    // bad request
    @Override
    public OrderResponse createOrder(OrderRequest request) {
        // mapping
        Order order = orderMapper.toOrder(request);
        order.setOrderDate(LocalDateTime.now());
        order.setStatus(OrderStatus.PENDING);

        // 1. validation on customer existence
        var customer = userRepository.findById(request.customerId())
                .orElseThrow(()->new NoSuchElementException("Customer with id ="+request.customerId()+" not found!"));
        order.setCustomer(customer);

        // 2. validation on orderItems
        var orderLines = request.items().stream()
                .map(item-> {
                            // validate on product id
                            var product = productRepository.findById(item.productId())
                                    .orElseThrow(()-> new NoSuchElementException("Product with id ="+item.productId()+" not found!"));
                            // validation if the product available  or not
                            if(!product.getIsAvailable())
                                throw new NoSuchElementException("Product with id ="+item.productId()+" not available!");
                            product.setQty(product.getQty()- item.qty());
                            var orderLine = new OrderLine();
                            orderLine.setProduct(product);
                            orderLine.setUnitPrice(product.getPrice());
                            orderLine.setQuantity(item.qty());
                            orderLine.setOrder(order);
                            return orderLine;
                        }

                ).toList();
        // save all the orderItem inside our order
        order.setItem(orderLines);

        BigDecimal discount = request.discount()==null ?
                BigDecimal.ZERO :
                request.discount();

        Order savedOrder = orderRepository.save(order);
        return orderMapper.toResponse(savedOrder);
    }
    @Override
    public List<OrderResponse> findAllOrders() {
        return List.of();
    }

    @Override
    public List<OrderResponse> findAllOrdersByCustomerId(Integer customerId) {
        return List.of();
    }
}
