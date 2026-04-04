package com.orderservice.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.orderservice.Entity.Order;
@Repository
public interface orderRepository extends JpaRepository<Order, Long> {

    
}
