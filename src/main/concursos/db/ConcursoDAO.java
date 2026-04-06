package concursos.db;

import concursos.modelo.Concurso;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ConcursoDAO {

    // INSERT
    public void guardar(Concurso concurso) {
        String sql = "INSERT INTO Concurso (fecha_apertura, fecha_clausura) VALUES (?, ?)";

        try (Connection conn = concursos.db.ConexionDB.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setDate(1, Date.valueOf(concurso.getFechaApertura()));
            stmt.setDate(2, Date.valueOf(concurso.getFechaClausura()));

            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                concurso.setIdConcurso(rs.getInt(1));
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // SELECT por ID
    public Concurso buscarPorId(int id) {
        String sql = "SELECT * FROM Concurso WHERE id_concurso = ?";

        try (Connection conn = concursos.db.ConexionDB.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new Concurso(
                        rs.getInt("id_concurso"),
                        rs.getDate("fecha_apertura").toLocalDate(),
                        rs.getDate("fecha_clausura").toLocalDate()
                );
            }

            return null;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // SELECT todos
    public List<Concurso> listarTodos() {
        String sql = "SELECT * FROM Concurso";
        List<Concurso> lista = new ArrayList<>();

        try (Connection conn = concursos.db.ConexionDB.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                lista.add(new Concurso(
                        rs.getInt("id_concurso"),
                        rs.getDate("fecha_apertura").toLocalDate(),
                        rs.getDate("fecha_clausura").toLocalDate()
                ));
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return lista;
    }

    // DELETE
    public void eliminar(int id) {
        String sql = "DELETE FROM Concurso WHERE id_concurso = ?";

        try (Connection conn = concursos.db.ConexionDB.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}