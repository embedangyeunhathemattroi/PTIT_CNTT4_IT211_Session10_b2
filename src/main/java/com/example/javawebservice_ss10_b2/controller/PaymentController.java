package com.example.javawebservice_ss10_b2.controller;

import com.example.javawebservice_ss10_b2.model.dto.request.AccountRequest;
import com.example.javawebservice_ss10_b2.model.dto.request.OrderRequest;
import com.example.javawebservice_ss10_b2.model.dto.request.PaymentRequest;
import com.example.javawebservice_ss10_b2.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/accounts")
    public String createAccount(
            @RequestBody AccountRequest request
    ) {

        paymentService.createAccount(request);

        return "Create account success";
    }

    @PostMapping("/orders")
    public String createOrder(
            @RequestBody OrderRequest request
    ) {

        paymentService.createOrder(request);

        return "Create order success";
    }

    @PostMapping("/payment/pay")
    public String pay(
            @RequestBody PaymentRequest request
    ) {

        paymentService.pay(request);

        return "Payment success";
    }
}