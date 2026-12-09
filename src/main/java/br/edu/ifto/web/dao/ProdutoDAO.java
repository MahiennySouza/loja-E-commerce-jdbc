package br.edu.ifto.web.dao;

import br.edu.ifto.web.model.Produto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProdutoDAO {

    public List<Produto> listarProdutos() throws SQLException {

        List<Produto> produtos = new ArrayList<>();

        String sql = "SELECT id, nome, descricao, preco FROM produto WHERE ativo = TRUE ORDER BY id";

        try (Connection c = ConnectionFactory.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);

             ResultSet rs = ps.executeQuery()) {
              while (rs.next()) {
                produtos.add(mapear(rs));
            }
        }
        return produtos;
    }

    //--------------------------------------------------------------------------------------
    public Produto buscarProdutoPorId(int id) throws SQLException {

        String sql = "SELECT id, nome, descricao, preco FROM produto WHERE id = ? AND ativo = TRUE";

        try (Connection c = ConnectionFactory.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapear(rs);
                }
            }
        }
        return null;
    }

    //---------------------------------------------------------------------------
    public Produto mapear(ResultSet rs) throws SQLException {

        Produto p = new Produto();

        try {
            p.setId(rs.getInt("id"));
            p.setNome(rs.getString("nome"));
            p.setDescricao(rs.getString("descricao"));
            p.setPreco(rs.getDouble("preco"));

            return p;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
