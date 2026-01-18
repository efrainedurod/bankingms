package com.bank.account.repo;

import com.bank.account.domain.Muvement;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface MuvementRepository extends JpaRepository<Muvement, Long> {
  List<Muvement> findByCuentaIdAndFechaBetweenOrderByFechaDesc(Long cuentaId, LocalDateTime inicio, LocalDateTime fin);
}
