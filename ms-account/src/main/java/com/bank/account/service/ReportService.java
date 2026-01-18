package com.bank.account.service;

import com.bank.account.api.dto.AccountStatusReportResponse;
import com.bank.account.domain.CustomerView;
import com.bank.account.domain.Account;
import com.bank.account.domain.Muvement;
import com.bank.account.error.NotFoundException;
import com.bank.account.repo.CustomerViewRepository;
import com.bank.account.repo.AccountRepository;
import com.bank.account.repo.MuvementRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReportService {

  private final CustomerViewRepository customerRepo;
  private final AccountRepository accountRepo;
  private final MuvementRepository movRepo;

  private static final DateTimeFormatter DT = DateTimeFormatter.ISO_LOCAL_DATE_TIME;

  @Transactional(readOnly = true)
  public AccountStatusReportResponse estadoCuenta(Long clienteId, LocalDate fechaInicio, LocalDate fechaFin) {

    CustomerView cliente = customerRepo.findById(clienteId)
        .orElseThrow(() -> new NotFoundException("Cliente " + clienteId + " no existe (snapshot)"));

    List<Account> cuentas = accountRepo.findByClienteId(clienteId);

    LocalDateTime ini = fechaInicio.atStartOfDay();
    LocalDateTime fin = fechaFin.plusDays(1).atStartOfDay().minusNanos(1);

    var cuentasReporte = cuentas.stream().map(c -> {
      List<Muvement> movs = movRepo.findByCuentaIdAndFechaBetweenOrderByFechaDesc(c.getId(), ini, fin);

      var movItems = movs.stream().map(m -> AccountStatusReportResponse.MovimientoItem.builder()
          .fecha(m.getFecha().format(DT))
          .tipoMovimiento(m.getTipoMovimiento().name())
          .valor(m.getValor().toPlainString())
          .saldo(m.getSaldo().toPlainString())
          .build()).toList();

      return AccountStatusReportResponse.CuentaReporte.builder()
          .cuentaId(c.getId())
          .numeroCuenta(c.getNumeroCuenta())
          .tipoCuenta(c.getTipoCuenta().name())
          .estado(Boolean.TRUE.equals(c.getEstado()) ? "True" : "False")
          .saldoActual(c.getSaldoActual().toPlainString())
          .movimientos(movItems)
          .build();
    }).toList();

    return AccountStatusReportResponse.builder()
        .clienteId(cliente.getClienteId())
        .clienteNombre(cliente.getNombre())
        .clienteIdentificacion(cliente.getIdentificacion())
        .cuentas(cuentasReporte)
        .build();
  }
}
