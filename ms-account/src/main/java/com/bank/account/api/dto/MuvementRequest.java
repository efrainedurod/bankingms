package com.bank.account.api.dto;

import com.bank.account.domain.MuvementType;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class MuvementRequest {
    @NotNull private Long cuentaId;
    @NotNull private LocalDateTime fecha;
    @NotNull private MuvementType tipoMovimiento;
    @NotNull private BigDecimal valor;
}
