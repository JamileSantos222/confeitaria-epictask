package br.com.etecia.epictask.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Produto {
    private String nome;
    private String descricao;
    private double preco;
}
