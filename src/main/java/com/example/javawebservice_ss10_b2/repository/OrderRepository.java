package com.example.javawebservice_ss10_b2.repository;

import com.example.javawebservice_ss10_b2.model.enity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
}