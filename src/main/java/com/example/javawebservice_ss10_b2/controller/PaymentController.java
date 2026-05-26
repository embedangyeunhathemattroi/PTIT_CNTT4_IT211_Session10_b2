package com.example.javawebservice_ss10_b2.controller;


import com.example.javawebservice_ss10_b2.model.dto.request.CreateAccountRequest;
import com.example.javawebservice_ss10_b2.model.dto.request.CreateOrderRequest;
import com.example.javawebservice_ss10_b2.model.dto.request.PaymentRequest;
import com.example.javawebservice_ss10_b2.model.enity.Order;
import com.example.javawebservice_ss10_b2.model.enity.UserAccount;
import com.example.javawebservice_ss10_b2.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@Slf4j
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/accounts")
    public ResponseEntity<UserAccount> createAccount(@Valid @RequestBody CreateAccountRequest request) {
        log.info("Nhận request POST /api/accounts: {}", request);
        UserAccount account = paymentService.createAccount(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(account);
    }

    @PostMapping("/orders")
    public ResponseEntity<Order> createOrder(@Valid @RequestBody CreateOrderRequest request) {
        log.info("Nhận request POST /api/orders: {}", request);
        Order order = paymentService.createOrder(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(order);
    }

    @PostMapping("/payment/pay")
    public ResponseEntity<Order> pay(@Valid @RequestBody PaymentRequest request) {
        log.info("Nhận request POST /api/payment/pay: {}", request);
        Order order = paymentService.processPayment(request);
        return ResponseEntity.ok(order);
    }
}
