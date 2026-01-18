package com.bank.customer.api.dto;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class CustomerResponse {
    Long id;
    String nombre;
    String genero;
    int edad;
    String identificacion;
    String direccion;
    String telefono;
    Boolean estado;
}
