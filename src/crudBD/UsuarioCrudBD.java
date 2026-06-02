package crudBD;
import java.sql.*;

import model.Usuario;
import util.ConnFactory;

public class UsuarioCrudBD {

    public UsuarioCrudBD() {
        // Construtor vazio padrão
    }

    public int salvar(Usuario usuario) {
        String sql = "INSERT INTO usuarios (nome, senha, peso, altura, dias_treino, meta) VALUES (?, ?, ?, ?, ?, ?)";
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = ConnFactory.getConn();
            stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            stmt.setString(1, usuario.getNome());
            stmt.setString(2, usuario.getSenha());
            stmt.setDouble(3, usuario.getPeso());
            stmt.setDouble(4, usuario.getAltura());
            stmt.setInt(5, usuario.getDiasTreino());
            stmt.setString(6, usuario.getMeta());

            stmt.executeUpdate();
            rs = stmt.getGeneratedKeys();

            if (rs.next()) {
                return rs.getInt(1); // ID gerado
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            ConnFactory.closeConn(conn, stmt, rs);
        }

        return -1;
    }

    public Usuario buscarPorNomeESenha(String nome, String senha) {
        String sql = "SELECT * FROM usuarios WHERE nome = ? AND senha = ?";
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = ConnFactory.getConn();
            stmt = conn.prepareStatement(sql);
            stmt.setString(1, nome);
            stmt.setString(2, senha);
            rs = stmt.executeQuery();

            if (rs.next()) {
                return new Usuario(
                    rs.getInt("id"),
                    rs.getString("nome"),
                    rs.getString("senha"),
                    rs.getDouble("peso"),
                    rs.getDouble("altura"),
                    rs.getInt("dias_treino"),
                    rs.getString("meta")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            ConnFactory.closeConn(conn, stmt, rs);
        }

        return null;
    }
}
