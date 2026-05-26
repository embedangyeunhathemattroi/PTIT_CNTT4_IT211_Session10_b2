package com.example.javawebservice_ss10_b2.model.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateAccountRequest {
    @NotNull(message = "userId không được null")
    private Long userId;

    @NotNull(message = "balance không được null")
    @Min(value = 0, message = "Số dư phải >= 0")
    private Double balance;
}