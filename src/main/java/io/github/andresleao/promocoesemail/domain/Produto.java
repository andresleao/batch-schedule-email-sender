package io.github.andresleao.promocoesemail.domain;

import lombok.Data;

@Data
public class Produto {
    private Integer id;
    private String nome;
    private String descricao;
    private Double preco;
}
