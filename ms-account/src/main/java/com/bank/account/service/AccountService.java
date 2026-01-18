package com.bank.account.service;

import com.bank.account.api.dto.AccountRequest;
import com.bank.account.api.dto.AccountResponse;
import com.bank.account.repo.AccountRepository;
import com.bank.account.repo.CustomerViewRepository;
import com.bank.account.api.dto.AccountRequest;
import com.bank.account.api.dto.AccountResponse;
import com.bank.account.domain.Account;
import com.bank.account.error.ConflictException;
import com.bank.account.error.NotFoundException;
import com.bank.account.repo.CustomerViewRepository;
import com.bank.account.repo.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AccountService {

  private final AccountRepository accountRepo;
  private final CustomerViewRepository customerRepo;

  @Transactional
  public AccountResponse create(AccountRequest req) {
    if (accountRepo.existsByNumeroCuenta(req.getNumeroCuenta())) {
      throw new ConflictException("Ya existe una cuenta con número " + req.getNumeroCuenta());
    }
    // Validación: cliente debe existir (vía snapshot)
    customerRepo.findById(req.getClienteId())
        .orElseThrow(() -> new NotFoundException("Cliente " + req.getClienteId() + " no existe (snapshot)"));

    Account c = Account.builder()
        .numeroCuenta(req.getNumeroCuenta())
        .tipoCuenta(req.getTipoCuenta())
        .saldoInicial(req.getSaldoInicial())
        .saldoActual(req.getSaldoInicial())
        .estado(req.getEstado())
        .clienteId(req.getClienteId())
        .build();

    Account saved = accountRepo.save(c);
    return map(saved);
  }

  @Transactional(readOnly = true)
  public AccountResponse get(Long id) {
    return map(accountRepo.findById(id)
        .orElseThrow(() -> new NotFoundException("Cuenta " + id + " no existe")));
  }

  @Transactional(readOnly = true)
  public List<AccountResponse> list() {
    return accountRepo.findAll().stream().map(this::map).toList();
  }

  @Transactional
  public AccountResponse update(Long id, AccountRequest req) {
    Account existing = accountRepo.findById(id)
        .orElseThrow(() -> new NotFoundException("Cuenta " + id + " no existe"));

    if (!existing.getNumeroCuenta().equals(req.getNumeroCuenta())
        && accountRepo.existsByNumeroCuenta(req.getNumeroCuenta())) {
      throw new ConflictException("Ya existe una cuenta con número " + req.getNumeroCuenta());
    }

    customerRepo.findById(req.getClienteId())
        .orElseThrow(() -> new NotFoundException("Cliente " + req.getClienteId() + " no existe (snapshot)"));

    existing.setNumeroCuenta(req.getNumeroCuenta());
    existing.setTipoCuenta(req.getTipoCuenta());
    existing.setEstado(req.getEstado());
    existing.setClienteId(req.getClienteId());

    // saldoInicial no se cambia en banking real; aquí lo dejamos inmutable para consistencia
    Account saved = accountRepo.save(existing);
    return map(saved);
  }

  @Transactional
  public void delete(Long id) {
    Account existing = accountRepo.findById(id)
        .orElseThrow(() -> new NotFoundException("Cuenta " + id + " no existe"));
    accountRepo.delete(existing);
  }

  private AccountResponse map(Account c) {
    return AccountResponse.builder()
        .id(c.getId())
        .numeroCuenta(c.getNumeroCuenta())
        .tipoCuenta(c.getTipoCuenta())
        .saldoInicial(c.getSaldoInicial())
        .saldoActual(c.getSaldoActual())
        .estado(c.getEstado())
        .clienteId(c.getClienteId())
        .build();
  }
}
