package com.joseph.bancoApp.dto;

import lombok.Data;

@Data
public class CuentaResponseDTO {
    private Long id;
    private String titular;
    private Double saldo;
}
