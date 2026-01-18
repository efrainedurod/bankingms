package com.bank.account.service;

import com.bank.account.api.dto.MuvementRequest;
import com.bank.account.api.dto.MuvementResponse;
import com.bank.account.domain.Account;
import com.bank.account.repo.AccountRepository;
import com.bank.account.repo.MuvementRepository;
import com.bank.account.api.dto.MuvementRequest;
import com.bank.account.api.dto.MuvementResponse;
import com.bank.account.domain.Account;
import com.bank.account.domain.Muvement;
import com.bank.account.domain.MuvementType;
import com.bank.account.error.NotFoundException;
import com.bank.account.error.BalanceNotAvailableException;
import com.bank.account.repo.AccountRepository;
import com.bank.account.repo.MuvementRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class MuvementService {

  private final AccountRepository accountRepo;
  private final MuvementRepository movRepo;

  @Transactional
  public MuvementResponse registrar(MuvementRequest req) {
    Account cuenta = accountRepo.findById(req.getCuentaId())
        .orElseThrow(() -> new NotFoundException("Cuenta " + req.getCuentaId() + " no existe"));

    BigDecimal valorAbs = req.getValor();
    BigDecimal valorSigned = signed(req.getTipoMovimiento(), valorAbs);

    // F3: saldo no disponible
    if (req.getTipoMovimiento() == MuvementType.RETIRO) {
      if (cuenta.getSaldoActual().compareTo(valorAbs) < 0) {
        throw new BalanceNotAvailableException();
      }
    }

    // actualiza saldo
    cuenta.aplicarMovimiento(valorSigned);

    Muvement mov = Muvement.builder()
        .cuenta(cuenta)
        .fecha(req.getFecha())
        .tipoMovimiento(req.getTipoMovimiento())
        .valor(valorSigned) // guardamos signo para facilitar reportes
        .saldo(cuenta.getSaldoActual())
        .build();

    // persistencia: cuenta y movimiento
    accountRepo.save(cuenta);
    Muvement saved = movRepo.save(mov);

    return MuvementResponse.builder()
        .id(saved.getId())
        .cuentaId(cuenta.getId())
        .fecha(saved.getFecha())
        .tipoMovimiento(saved.getTipoMovimiento())
        .valor(saved.getValor())
        .saldo(saved.getSaldo())
        .build();
  }

  private BigDecimal signed(MuvementType tipo, BigDecimal valor) {
    if (valor == null) return BigDecimal.ZERO;
    return tipo == MuvementType.RETIRO ? valor.negate() : valor;
  }
}
