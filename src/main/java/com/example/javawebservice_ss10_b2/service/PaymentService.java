package com.example.javawebservice_ss10_b2.service;
import com.example.javawebservice_ss10_b2.model.dto.request.AccountRequest;
import com.example.javawebservice_ss10_b2.model.dto.request.OrderRequest;
import com.example.javawebservice_ss10_b2.model.dto.request.PaymentRequest;

public interface PaymentService {

    void createAccount(AccountRequest request);

    void createOrder(OrderRequest request);

    void pay(PaymentRequest request);
}