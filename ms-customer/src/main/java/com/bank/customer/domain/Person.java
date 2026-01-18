package com.bank.customer.domain;

import jakarta.persistence.MappedSuperclass;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@MappedSuperclass
public abstract class Person {

    @NotBlank
    @Size(max = 150)
    protected String nombre;

    @NotBlank
    @Size(max = 20)
    protected String genero;

    @Min(0)
    @Max(120)
    protected int edad;

    @NotBlank
    @Size(max = 20)
    protected String identificacion;

    @NotBlank
    @Size(max = 250)
    protected String direccion;

    @NotBlank
    @Size(max = 30)
    protected String telefono;
}
