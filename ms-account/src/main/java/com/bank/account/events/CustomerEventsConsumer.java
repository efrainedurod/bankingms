package com.bank.account.events;

import com.bank.account.domain.CustomerView;
import com.bank.account.repo.CustomerViewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CustomerEventsConsumer {

    private final CustomerViewRepository repo;

    @KafkaListener(topics = "${app.kafka.topic-clientes}", groupId = "ms-cuentas")
    public void onClienteUpserted(CustomerUpsertedEvent event) {
        // Upsert simple
        CustomerView snap = CustomerView.builder()
                .clienteId(event.getClienteId())
                .nombre(event.getNombre())
                .identificacion(event.getIdentificacion())
                .estado(event.getEstado())
                .build();
        repo.save(snap);
    }
}
