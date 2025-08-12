package io.github.andresleao.promocoesemail.reader;

import io.github.andresleao.promocoesemail.domain.Cliente;
import io.github.andresleao.promocoesemail.domain.InteresseProdutoCliente;
import io.github.andresleao.promocoesemail.domain.Produto;
import org.springframework.batch.item.database.JdbcCursorItemReader;
import org.springframework.batch.item.database.builder.JdbcCursorItemReaderBuilder;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.RowMapper;

import javax.sql.DataSource;
import java.sql.ResultSet;
import java.sql.SQLException;

@Configuration
public class LerInteresseProdutoClienteReaderConfig {

    String query = """
        SELECT 
            c.id AS cliente_id,
            c.nome AS cliente_nome,
            c.email AS cliente_email,
            p.id AS produto_id,
            p.nome AS produto_nome,
            p.descricao AS produto_descricao,
            p.preco AS produto_preco
        FROM interesse_produto_cliente ipc
        JOIN cliente c ON c.id = ipc.cliente
        JOIN produto p ON p.id = ipc.produto
    """;

    @Bean("lerInteresseProdutoClienteReader")
    public JdbcCursorItemReader<InteresseProdutoCliente> lerInteresseProdutoClienteReader(
        @Qualifier("appDataSource")DataSource dataSource
    ) {
        return new JdbcCursorItemReaderBuilder<InteresseProdutoCliente>()
                .name("lerInteresseProdutoClienteReader")
                .dataSource(dataSource)
                .sql(query)
                .rowMapper(rowMapper())
                .build();
    }

    private RowMapper<InteresseProdutoCliente> rowMapper() {
        return new RowMapper<InteresseProdutoCliente>() {
            @Override
            public InteresseProdutoCliente mapRow(ResultSet rs, int rowNum) throws SQLException {
                Cliente cliente = new Cliente();
                cliente.setId(rs.getInt("cliente_id"));
                cliente.setNome(rs.getString("cliente_nome"));
                cliente.setEmail(rs.getString("cliente_email"));

                Produto produto = new Produto();
                produto.setId(rs.getInt("produto_id"));
                produto.setNome(rs.getString("produto_nome"));
                produto.setDescricao(rs.getString("produto_descricao"));
                produto.setPreco(rs.getDouble("produto_preco"));

                InteresseProdutoCliente interesseProdutoCliente = new InteresseProdutoCliente();
                interesseProdutoCliente.setCliente(cliente);
                interesseProdutoCliente.setProduto(produto);

                return interesseProdutoCliente;
            }
        };
    }
}
