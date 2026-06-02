package crudBD;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import model.Treino;
import util.ConnFactory;

public class TreinoCrudBD {

    public TreinoCrudBD() {
        // Construtor padrão
    }

    public int salvar(Treino treino) {
        String sql = "INSERT INTO treinos (nome, tipo, observacoes, data_inicio, id_usuario) VALUES (?, ?, ?, ?, ?)";
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = ConnFactory.getConn();
            stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            stmt.setString(1, treino.getNome());
            stmt.setString(2, treino.getTipo());
            stmt.setString(3, treino.getObservacoes());
            stmt.setDate(4, Date.valueOf(treino.getDataInicio()));
            stmt.setInt(5, treino.getIdUsuario());
            stmt.executeUpdate();

            rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            ConnFactory.closeConn(conn, stmt, rs);
        }

        return -1;
    }

    public List<Treino> listarPorUsuario(int idUsuario) {
        List<Treino> lista = new ArrayList<>();
        String sql = "SELECT * FROM treinos WHERE id_usuario = ?";
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = ConnFactory.getConn();
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, idUsuario);
            rs = stmt.executeQuery();

            while (rs.next()) {
                Treino t = new Treino(
                    rs.getInt("id"),
                    rs.getString("nome"),
                    rs.getString("tipo"),
                    rs.getString("observacoes"),
                    rs.getDate("data_inicio").toLocalDate(),
                    rs.getInt("id_usuario")
                );
                lista.add(t);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            ConnFactory.closeConn(conn, stmt, rs);
        }

        return lista;
    }
}
