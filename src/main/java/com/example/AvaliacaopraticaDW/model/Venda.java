package com.example.AvaliacaopraticaDW.model;
import java.time.LocalDateTime;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "vendas")
public class Venda {

    @Id
    private String id;
    private String clienteId;
    private String produtoId;
    private Integer quantidade;
    private Double valorTotal;
    private LocalDateTime dataVenda;
}