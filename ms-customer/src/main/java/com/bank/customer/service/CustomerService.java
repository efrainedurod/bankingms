package com.bank.customer.service;

import com.bank.customer.api.dto.CustomerRequest;
import com.bank.customer.api.dto.CustomerResponse;
import com.bank.customer.domain.Customer;
import com.bank.customer.error.ConflictException;
import com.bank.customer.error.NotFoundException;
import com.bank.customer.events.CustomerUpsertedEvent;
import com.bank.customer.events.KafkaCustomerEventPublisher;
import com.bank.customer.repo.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository repo;
    private final KafkaCustomerEventPublisher publisher;

    @Transactional
    public CustomerResponse create(CustomerRequest req) {
        if (repo.existsByIdentificacion(req.getIdentificacion())) {
            throw new ConflictException("Ya existe un cliente con identificación " + req.getIdentificacion());
        }
        Customer c = mapToEntity(new Customer(), req);
        Customer saved = repo.save(c);
        publish(saved);
        return mapToResponse(saved);
    }

    @Transactional(readOnly = true)
    public CustomerResponse get(Long id) {
        return mapToResponse(repo.findById(id)
                .orElseThrow(() -> new NotFoundException("Customer " + id + " no existe")));
    }

    @Transactional(readOnly = true)
    public List<CustomerResponse> list() {
        return repo.findAll().stream().map(this::mapToResponse).toList();
    }

    @Transactional
    public CustomerResponse update(Long id, CustomerRequest req) {
        Customer existing = repo.findById(id)
                .orElseThrow(() -> new NotFoundException("Customer " + id + " no existe"));

        if (!existing.getIdentificacion().equals(req.getIdentificacion())
                && repo.existsByIdentificacion(req.getIdentificacion())) {
            throw new ConflictException("Ya existe un cliente con identificación " + req.getIdentificacion());
        }

        Customer updated = mapToEntity(existing, req);
        Customer saved = repo.save(updated);
        publish(saved);
        return mapToResponse(saved);
    }

    @Transactional
    public void delete(Long id) {
        Customer existing = repo.findById(id)
                .orElseThrow(() -> new NotFoundException("Customer " + id + " no existe"));
        repo.delete(existing);
    }

    private void publish(Customer cliente) {
        publisher.publishUpsert(new CustomerUpsertedEvent(
                cliente.getId(),
                cliente.getNombre(),
                cliente.getIdentificacion(),
                cliente.getEstado()
        ));
    }



    private Customer mapToEntity(Customer c, CustomerRequest req) {
        c.setNombre(req.getNombre());
        c.setGenero(req.getGenero());
        c.setEdad(req.getEdad());
        c.setIdentificacion(req.getIdentificacion());
        c.setDireccion(req.getDireccion());
        c.setTelefono(req.getTelefono());
        c.setContrasena(req.getContrasena());
        c.setEstado(req.getEstado());
        return c;
    }

    private CustomerResponse mapToResponse(Customer c) {
        return CustomerResponse.builder()
                .id(c.getId())
                .nombre(c.getNombre())
                .genero(c.getGenero())
                .edad(c.getEdad())
                .identificacion(c.getIdentificacion())
                .direccion(c.getDireccion())
                .telefono(c.getTelefono())
                .estado(c.getEstado())
                .build();
    }
}
