package com.bank.account.api;

import com.bank.account.api.dto.MuvementRequest;
import com.bank.account.api.dto.MuvementResponse;
import com.bank.account.service.MuvementService;
import com.bank.account.api.dto.MuvementRequest;
import com.bank.account.api.dto.MuvementResponse;
import com.bank.account.service.MuvementService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/movimientos")
@RequiredArgsConstructor
public class MuvementController {

  private final MuvementService service;

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public MuvementResponse registrar(@Valid @RequestBody MuvementRequest req) {
    return service.registrar(req);
  }
}
