package com.bank.system.payload.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class BillPaymentRequest {
    @NotBlank
    private String sourceAccountNumber;

    @NotBlank
    private String billerName;

    @NotNull
    @DecimalMin(value = "0.01")
    private BigDecimal amount;
}
