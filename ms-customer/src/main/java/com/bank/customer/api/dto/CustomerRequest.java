package com.bank.customer.api.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class CustomerRequest {
    @NotBlank @Size(max=150) private String nombre;
    @NotBlank @Size(max=20) private String genero;
    @Min(0) @Max(120) private int edad;
    @NotBlank @Size(max=20) private String identificacion;
    @NotBlank @Size(max=250) private String direccion;
    @NotBlank @Size(max=30) private String telefono;
    @NotBlank @Size(min=4, max=200) private String contrasena;
    @NotNull private Boolean estado;
}
