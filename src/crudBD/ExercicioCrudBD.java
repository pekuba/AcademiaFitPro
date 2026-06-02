package crudBD;
import java.sql.*;
import java.util.*;

import model.Exercicio;
import model.Treino;
import util.ConnFactory;

public class ExercicioCrudBD {

    public ExercicioCrudBD() {}

    public int salvar(Exercicio exercicio) {
        String sql = "INSERT INTO exercicios (nome, grupo_muscular, series, repeticoes, carga, id_treino) VALUES (?, ?, ?, ?, ?, ?)";
        try (
            Connection conn = ConnFactory.getConn();
            PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)
        ) {
            stmt.setString(1, exercicio.getNome());
            stmt.setString(2, exercicio.getGrupoMuscular());
            stmt.setInt(3, exercicio.getSeries());
            stmt.setInt(4, exercicio.getRepeticoes());
            stmt.setDouble(5, exercicio.getCarga());
            stmt.setInt(6, exercicio.getIdTreino());
            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) return rs.getInt(1);

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }

    public List<Exercicio> listarPorTreino(int idTreino) {
        List<Exercicio> lista = new ArrayList<>();
        String sql = "SELECT * FROM exercicios WHERE id_treino = ?";

        try (
            Connection conn = ConnFactory.getConn();
            PreparedStatement stmt = conn.prepareStatement(sql)
        ) {
            stmt.setInt(1, idTreino);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                lista.add(new Exercicio(
                    rs.getInt("id"),
                    rs.getString("nome"),
                    rs.getString("grupo_muscular"),
                    rs.getInt("series"),
                    rs.getInt("repeticoes"),
                    rs.getDouble("carga"),
                    rs.getInt("id_treino")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    public void atualizar(Exercicio exercicio) {
        String sql = "UPDATE exercicios SET nome = ?, grupo_muscular = ?, series = ?, repeticoes = ?, carga = ? WHERE id = ?";
        try (
            Connection conn = ConnFactory.getConn();
            PreparedStatement stmt = conn.prepareStatement(sql)
        ) {
            stmt.setString(1, exercicio.getNome());
            stmt.setString(2, exercicio.getGrupoMuscular());
            stmt.setInt(3, exercicio.getSeries());
            stmt.setInt(4, exercicio.getRepeticoes());
            stmt.setDouble(5, exercicio.getCarga());
            stmt.setInt(6, exercicio.getId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ✅ NOVO: evolução por nome de exercício
    public Map<String, List<Exercicio>> listarEvolucaoPorUsuario(int idUsuario) {
        TreinoCrudBD treinoDAO = new TreinoCrudBD();
        List<Treino> treinos = treinoDAO.listarPorUsuario(idUsuario);
        Map<String, List<Exercicio>> mapa = new HashMap<>();

        for (Treino treino : treinos) {
            List<Exercicio> exercicios = listarPorTreino(treino.getId());
            for (Exercicio e : exercicios) {
                String nome = e.getNome();
                if (!mapa.containsKey(nome)) {
                    mapa.put(nome, new ArrayList<>());
                }
                mapa.get(nome).add(new Exercicio(
                    e.getId(), e.getNome(), e.getGrupoMuscular(),
                    e.getSeries(), e.getRepeticoes(), e.getCarga(),
                    treino.getId() // mantém referência ao treino para consultar data
                ));
            }
        }

        return mapa;
    }
}
