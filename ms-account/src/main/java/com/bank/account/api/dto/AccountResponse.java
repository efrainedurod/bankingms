package com.bank.account.api.dto;

import com.bank.account.domain.AccountType;
import lombok.Builder;
import lombok.Value;

import java.math.BigDecimal;

@Value
@Builder
public class AccountResponse {
    Long id;
    String numeroCuenta;
    AccountType tipoCuenta;
    BigDecimal saldoInicial;
    BigDecimal saldoActual;
    Boolean estado;
    Long clienteId;
}
