package com.bank.account.repo;

import com.bank.account.domain.CustomerView;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerViewRepository extends JpaRepository<CustomerView, Long> {
}
