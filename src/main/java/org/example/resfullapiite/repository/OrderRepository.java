package org.example.resfullapiite.repository;

import org.example.resfullapiite.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
