package concursos.db;

import concursos.service.InscripcionRepository;

import java.sql.*;
import java.time.LocalDate;

public class InscripcionDAO implements InscripcionRepository {

    public void inscribir(int idConcurso, int idParticipante, LocalDate fecha) {

        String sql = "INSERT INTO Inscripcion (id_concurso, id_participante, fecha_inscripcion) VALUES (?, ?, ?)";

        try (Connection conn = concursos.db.ConexionDB.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idConcurso);
            stmt.setInt(2, idParticipante);
            stmt.setDate(3, Date.valueOf(fecha));

            stmt.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public boolean existeInscripcion(int idConcurso, int idParticipante) {

        String sql = "SELECT 1 FROM Inscripcion WHERE id_concurso = ? AND id_participante = ?";

        try (Connection conn = concursos.db.ConexionDB.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idConcurso);
            stmt.setInt(2, idParticipante);

            ResultSet rs = stmt.executeQuery();

            return rs.next();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}