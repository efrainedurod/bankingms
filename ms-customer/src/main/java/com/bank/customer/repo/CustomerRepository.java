package com.bank.customer.repo;

import com.bank.customer.domain.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface  CustomerRepository extends JpaRepository<Customer, Long> {
    Optional<Customer> findByIdentificacion(String identificacion);
    boolean existsByIdentificacion(String identificacion);
}
