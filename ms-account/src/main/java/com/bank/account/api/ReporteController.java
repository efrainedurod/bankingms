package com.bank.account.api;

import com.bank.account.api.dto.AccountStatusReportResponse;
import com.bank.account.service.ReportService;
import com.bank.account.api.dto.AccountStatusReportResponse;
import com.bank.account.service.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;

@RestController
@RequestMapping("/reportes")
@RequiredArgsConstructor
public class ReporteController {

  private final ReportService service;

  @GetMapping
  public AccountStatusReportResponse estadoCuenta(
      @RequestParam Long clienteId,
      @RequestParam LocalDate fechaInicio,
      @RequestParam LocalDate fechaFin
  ) {
    return service.estadoCuenta(clienteId, fechaInicio, fechaFin);
  }
}
