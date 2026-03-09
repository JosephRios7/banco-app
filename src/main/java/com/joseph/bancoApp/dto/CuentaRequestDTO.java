package com.joseph.bancoApp.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CuentaRequestDTO {

    @NotBlank(message = "El titular no puede estar vacío")
    @Size(min = 3, max = 100, message = "El titular debe tener entre 3 y 100 caracteres")
    private String titular;

    @NotNull(message = "El saldo es obligatorio")
    @Min(value = 0, message = "El saldo no puede ser negativo")
    private Double saldo;
}
