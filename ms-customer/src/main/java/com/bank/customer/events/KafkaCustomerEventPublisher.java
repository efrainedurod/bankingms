package com.bank.customer.events;

import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class KafkaCustomerEventPublisher {

    private static final String TOPIC = "clientes.events";

    private final KafkaTemplate<String, CustomerUpsertedEvent> kafkaTemplate;

    public void publishUpsert(CustomerUpsertedEvent event) {
        kafkaTemplate.send(
                TOPIC,
                event.getClienteId().toString(),
                event
        );
    }
}
