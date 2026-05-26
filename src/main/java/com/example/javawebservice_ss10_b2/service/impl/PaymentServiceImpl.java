package com.example.javawebservice_ss10_b2.service.impl;

import com.example.javawebservice_ss10_b2.model.dto.request.AccountRequest;
import com.example.javawebservice_ss10_b2.model.dto.request.OrderRequest;
import com.example.javawebservice_ss10_b2.model.dto.request.PaymentRequest;
import com.example.javawebservice_ss10_b2.model.enity.Order;
import com.example.javawebservice_ss10_b2.model.enity.User;
import com.example.javawebservice_ss10_b2.model.enity.UserAccount;
import com.example.javawebservice_ss10_b2.repository.OrderRepository;
import com.example.javawebservice_ss10_b2.repository.UserAccountRepository;
import com.example.javawebservice_ss10_b2.repository.UserRepository;
import com.example.javawebservice_ss10_b2.service.PaymentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentServiceImpl implements PaymentService {

    private final UserRepository userRepository;

    private final UserAccountRepository accountRepository;

    private final OrderRepository orderRepository;

    @Override
    public void createAccount(AccountRequest request) {

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> {

                    log.warn(
                            "Khong tim thay user id={}",
                            request.getUserId()
                    );

                    return new RuntimeException("User not found");
                });

        UserAccount account = UserAccount.builder()
                .user(user)
                .balance(request.getBalance())
                .build();

        accountRepository.save(account);

        log.info(
                "Tao tai khoan thanh cong userId={}, balance={}",
                user.getId(),
                account.getBalance()
        );
    }

    @Override
    public void createOrder(OrderRequest request) {

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> {

                    log.warn(
                            "Khong tim thay user id={}",
                            request.getUserId()
                    );

                    return new RuntimeException("User not found");
                });

        Order order = Order.builder()
                .user(user)
                .totalAmount(request.getTotalAmount())
                .status("PENDING")
                .build();

        orderRepository.save(order);

        log.info(
                "Tao don hang thanh cong orderId={}, amount={}",
                order.getId(),
                order.getTotalAmount()
        );
    }

    @Override
    @Transactional
    public void pay(PaymentRequest request) {

        try {

            Order order = orderRepository.findById(request.getOrderId())
                    .orElseThrow(() -> {

                        log.warn(
                                "Khong tim thay order id={}",
                                request.getOrderId()
                        );

                        return new RuntimeException("Order not found");
                    });

            // check owner
            if (!order.getUser().getId().equals(request.getUserId())) {

                log.warn(
                        "User {} khong duoc thanh toan order {}",
                        request.getUserId(),
                        order.getId()
                );

                throw new RuntimeException("Access denied");
            }

            // check paid
            if (order.getStatus().equals("PAID")) {

                log.warn(
                        "Order {} da duoc thanh toan",
                        order.getId()
                );

                throw new RuntimeException("Order already paid");
            }

            UserAccount account =
                    accountRepository.findByUserId(request.getUserId())
                            .orElseThrow(() -> {

                                log.warn(
                                        "Khong tim thay account userId={}",
                                        request.getUserId()
                                );

                                return new RuntimeException("Account not found");
                            });

            // giả lập lỗi DB
            if (request.getAmount() == 9999) {

                throw new RuntimeException("Đứt kết nối DB");
            }

            // check balance
            if (account.getBalance() < request.getAmount()) {

                log.warn(
                        "Tai khoan khong du tien userId={}, balance={}",
                        request.getUserId(),
                        account.getBalance()
                );

                throw new RuntimeException("Not enough money");
            }

            // trừ tiền
            account.setBalance(
                    account.getBalance() - request.getAmount()
            );

            // update order
            order.setStatus("PAID");

            accountRepository.save(account);

            orderRepository.save(order);

            log.info(
                    "Thanh toan thanh cong orderId={}, userId={}, amount={}",
                    order.getId(),
                    request.getUserId(),
                    request.getAmount()
            );

        } catch (Exception e) {

            log.error(
                    "Loi he thong khi thanh toan orderId={}",
                    request.getOrderId(),
                    e
            );

            throw e;
        }
    }
}