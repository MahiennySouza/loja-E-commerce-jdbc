
package br.edu.ifto.web.dao;

import br.edu.ifto.web.model.ItemCarrinho;
import br.edu.ifto.web.model.Usuario;

import java.math.BigDecimal;
import java.sql.*;
import java.util.List;

public class PedidoDAO {

    public int salvarPedido(Usuario usuario, List<ItemCarrinho> itens) {

        String sqlPedido = "INSERT INTO pedido (usuario_id, total) VALUES (?, ?)";
        String sqlItem = "INSERT INTO pedido_item (pedido_id, produto_id, quantidade, preco_unitario) VALUES (?, ?, ?, ?)";

        try (Connection c = ConnectionFactory.getConnection()) {

            c.setAutoCommit(false);

            try {
                BigDecimal total = BigDecimal.ZERO;

                for (ItemCarrinho item : itens) {
                    total = total.add(BigDecimal.valueOf(item.getProduto().getPreco()).multiply(BigDecimal.valueOf(item.getQuantidade()))
                    );
                }

                int pedidoId;

                try (PreparedStatement ps = c.prepareStatement(sqlPedido, Statement.RETURN_GENERATED_KEYS)) {

                    ps.setInt(1, usuario.getId());
                    ps.setBigDecimal(2, total);
                    ps.executeUpdate();

                    ResultSet rs = ps.getGeneratedKeys();
                    rs.next();
                    pedidoId = rs.getInt(1);
                    rs.close();
                }

                try (PreparedStatement stmt = c.prepareStatement(sqlItem)) {

                    for (ItemCarrinho item : itens) {
                        stmt.setInt(1, pedidoId);
                        stmt.setInt(2, item.getProduto().getId());
                        stmt.setInt(3, item.getQuantidade());
                        stmt.setBigDecimal(4, BigDecimal.valueOf(item.getProduto().getPreco()));

                        stmt.executeUpdate();
                    }
                }

                c.commit();
                return pedidoId;

            } catch (Exception e) {
                c.rollback();
                throw new RuntimeException("Erro ao registrar pedido.", e);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
