package crudBD;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import model.AvaliacaoFisica;
import util.ConnFactory;

public class AvaliacaoFisicaCrudBD {

    public AvaliacaoFisicaCrudBD() {
        // Construtor padrão
    }

    public int salvar(AvaliacaoFisica av) {
        String sql = "INSERT INTO avaliacoes (id_usuario, peso, altura, percentual_gordura, data_avaliacao) VALUES (?, ?, ?, ?, ?)";
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = ConnFactory.getConn();
            stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            stmt.setInt(1, av.getIdUsuario());
            stmt.setDouble(2, av.getPeso());
            stmt.setDouble(3, av.getAltura());
            stmt.setDouble(4, av.getPercentualGordura());
            stmt.setDate(5, Date.valueOf(av.getDataAvaliacao()));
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

    public List<AvaliacaoFisica> listarPorUsuario(int idUsuario) {
        List<AvaliacaoFisica> lista = new ArrayList<>();
        String sql = "SELECT * FROM avaliacoes WHERE id_usuario = ? ORDER BY data_avaliacao";
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = ConnFactory.getConn();
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, idUsuario);
            rs = stmt.executeQuery();

            while (rs.next()) {
                AvaliacaoFisica av = new AvaliacaoFisica(
                    rs.getInt("id"),
                    rs.getInt("id_usuario"),
                    rs.getDouble("peso"),
                    rs.getDouble("altura"),
                    rs.getDouble("percentual_gordura"),
                    rs.getDate("data_avaliacao").toLocalDate()
                );
                lista.add(av);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            ConnFactory.closeConn(conn, stmt, rs);
        }

        return lista;
    }
}
