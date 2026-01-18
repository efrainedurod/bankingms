package com.bank.account.api.dto;

import com.bank.account.domain.MuvementType;
import lombok.Builder;
import lombok.Value;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Value
@Builder
public class MuvementResponse {
    Long id;
    LocalDateTime fecha;
    MuvementType tipoMovimiento;
    BigDecimal valor;
    BigDecimal saldo;
    Long cuentaId;
}
