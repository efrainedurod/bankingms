package com.bank.account.api.dto;

import com.bank.account.domain.AccountType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class AccountRequest {
    @NotBlank private String numeroCuenta;
    @NotNull private AccountType tipoCuenta;
    @NotNull private BigDecimal saldoInicial;
    @NotNull private Boolean estado;
    @NotNull private Long clienteId;
}
