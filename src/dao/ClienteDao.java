package dao;

import model.Cliente;
import model.Produto;
import util.ConexaoBanco;

import java.sql.*;
import java.util.ArrayList;
import java.util.Optional;

public class ClienteDao {
    public void salvarCliente(Cliente cliente) throws SQLException {
        try (Connection conn = ConexaoBanco.conectar();
             PreparedStatement stmt = conn.prepareStatement("INSERT INTO cliente (nome, cpf, email, telefone) VALUES (?,?,?,?)", Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, cliente.getNome());
            stmt.setString(2, cliente.getCpf());
            stmt.setString(3, cliente.getEmail());
            stmt.setString(4, cliente.getTelefone());
            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    cliente.setId(rs.getInt(1));
                }
            }
        }
    }

    public Optional<Cliente> buscarPorId(int id) throws SQLException {
        try (Connection conn = ConexaoBanco.conectar();
             PreparedStatement stmt = conn.prepareStatement("select * from cliente where id = ?")) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {

                    Cliente cliente = new Cliente(rs.getInt("id"),
                            rs.getString("nome"),
                            rs.getString("cpf"),
                            rs.getString("email"),
                            rs.getString("telefone"),
                            rs.getTimestamp("criado_em").toLocalDateTime());
                    return Optional.of(cliente);
                } else {
                    return Optional.empty();
                }
            }
        }
    }
    public ArrayList<Cliente> listarTodos() throws SQLException {
        ArrayList<Cliente> clientes = new ArrayList<Cliente>();
        try (Connection conn = ConexaoBanco.conectar();
             PreparedStatement stmt = conn.prepareStatement("select * from cliente")) {

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {

                    Cliente cliente = new Cliente(rs.getInt("id"),
                            rs.getString("nome"),
                            rs.getString("cpf"),
                            rs.getString("email"),
                            rs.getString("telefone"),
                            rs.getTimestamp("criado_em").toLocalDateTime());
                    clientes.add(cliente);


                }return clientes;
            }
        }
    }

    public boolean atualizarCliente(Cliente cliente) throws SQLException{
        try (Connection conn = ConexaoBanco.conectar();
             PreparedStatement stmt = conn.prepareStatement("UPDATE cliente SET nome = ?, cpf = ?, email= ?, telefone = ? WHERE id = ?")) {

            stmt.setString(1, cliente.getNome());
            stmt.setString(2, cliente.getCpf());
            stmt.setString(3, cliente.getEmail());
            stmt.setString(4, cliente.getTelefone());
            stmt.setInt(5,cliente.getId());
            int linhasAfetadas = stmt.executeUpdate();
            return linhasAfetadas > 0;

        }
    }

    public boolean deletarCliente(int id) throws SQLException {
        try (Connection conn = ConexaoBanco.conectar();
             PreparedStatement stmt = conn.prepareStatement("DELETE FROM cliente WHERE id = ?")) {

            stmt.setInt(1,id);
            int linhasAfetadas = stmt.executeUpdate();
            return linhasAfetadas > 0;

        }

    }

}
