package com.bank.account.api.dto;

import lombok.Builder;
import lombok.Value;

import java.util.List;

@Value
@Builder
public class AccountStatusReportResponse {
    Long clienteId;
    String clienteNombre;
    String clienteIdentificacion;
    List<CuentaReporte> cuentas;

    @Value
    @Builder
    public static class CuentaReporte {
        Long cuentaId;
        String numeroCuenta;
        String tipoCuenta;
        String estado;
        String saldoActual;
        List<MovimientoItem> movimientos;
    }

    @Value
    @Builder
    public static class MovimientoItem {
        String fecha;
        String tipoMovimiento;
        String valor;
        String saldo;
    }
}
