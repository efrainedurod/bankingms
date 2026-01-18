package com.bank.customer.events;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CustomerUpsertedEvent {
    private Long clienteId;
    private String nombre;
    private String identificacion;
    private Boolean estado;
}
