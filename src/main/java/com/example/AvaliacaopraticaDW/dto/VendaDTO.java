package com.example.AvaliacaopraticaDW.dto;
import lombok.Data;

@Data
public class VendaDTO {
    private String clienteId;
    private String produtoId;
    private Integer quantidade;
}