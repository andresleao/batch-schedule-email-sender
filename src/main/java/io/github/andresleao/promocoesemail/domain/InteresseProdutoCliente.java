package io.github.andresleao.promocoesemail.domain;

import lombok.Data;

@Data
public class InteresseProdutoCliente {
    private Cliente cliente;
    private Produto produto;
}
