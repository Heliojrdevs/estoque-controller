package dao;

import model.Produto;
import util.ConexaoBanco;

import java.sql.*;
import java.util.ArrayList;
import java.util.Optional;

public class ProdutoDao {
    public void salvarProduto(Produto produto) throws SQLException {
        try (Connection conn = ConexaoBanco.conectar();
             PreparedStatement stmt = conn.prepareStatement("INSERT INTO produto (nome, descricao, preco, quantidade_estoque) VALUES (?,?,?,?)", Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, produto.getNome());
            stmt.setString(2, produto.getDescricao());
            stmt.setBigDecimal(3, produto.getPreco());
            stmt.setInt(4, produto.getQuantidadeEstoque());
            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    produto.setId(rs.getInt(1));
                }
            }
        }

    }

    public Optional<Produto> buscarPorId(int id) throws SQLException {
        try (Connection conn = ConexaoBanco.conectar();
             PreparedStatement stmt = conn.prepareStatement("select * from produto where id = ?")) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {

                    Produto produto = new Produto(rs.getInt("id"),
                            rs.getString("nome"),
                            rs.getString("descricao"),
                            rs.getBigDecimal("preco"),
                            rs.getInt("quantidade_estoque"),
                            rs.getTimestamp("criado_em").toLocalDateTime());
                    return Optional.of(produto);
                } else {
                    return Optional.empty();
                }
            }
        }
    }

    public ArrayList<Produto> listarTodos() throws SQLException {
        ArrayList<Produto> produtos = new ArrayList<Produto>();
        try (Connection conn = ConexaoBanco.conectar();
             PreparedStatement stmt = conn.prepareStatement("select * from produto")) {

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {

                    Produto produto = new Produto(rs.getInt("id"),
                            rs.getString("nome"),
                            rs.getString("descricao"),
                            rs.getBigDecimal("preco"),
                            rs.getInt("quantidade_estoque"),
                            rs.getTimestamp("criado_em").toLocalDateTime());
                    produtos.add(produto);


                }return produtos;
            }
        }
    }

    public boolean atualizarProduto(Produto produto) throws SQLException{
        try (Connection conn = ConexaoBanco.conectar();
             PreparedStatement stmt = conn.prepareStatement("UPDATE produto SET nome = ?, descricao = ?, preco = ?, quantidade_estoque = ? WHERE id = ?")) {

            stmt.setString(1, produto.getNome());
            stmt.setString(2, produto.getDescricao());
            stmt.setBigDecimal(3, produto.getPreco());
            stmt.setInt(4, produto.getQuantidadeEstoque());
            stmt.setInt(5,produto.getId());
            int linhasAfetadas = stmt.executeUpdate();
            return linhasAfetadas > 0;

        }
    }

    public boolean deletarProduto(int id) throws SQLException {
        try (Connection conn = ConexaoBanco.conectar();
             PreparedStatement stmt = conn.prepareStatement("DELETE FROM produto WHERE id = ?")) {

            stmt.setInt(1,id);
            int linhasAfetadas = stmt.executeUpdate();
            return linhasAfetadas > 0;

        }

    }
}
