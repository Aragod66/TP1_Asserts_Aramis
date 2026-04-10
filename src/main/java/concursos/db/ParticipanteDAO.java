package concursos.db;

import concursos.modelo.Participante;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ParticipanteDAO {

    // INSERT
    public void guardar(Participante participante) {
        String sql = "INSERT INTO Participante (nombre, puntos, mail) VALUES (?, ?, ?)";

        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, participante.getNombre());
            stmt.setInt(2, participante.consultarPuntos());
            stmt.setString(3, participante.getMail()); // 👈 mail

            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                participante.setIdParticipante(rs.getInt(1));
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // UPDATE puntos
    public void actualizarPuntos(Participante participante) {
        String sql = "UPDATE Participante SET puntos = ? WHERE id_participante = ?";

        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, participante.consultarPuntos());
            stmt.setInt(2, participante.getIdParticipante());

            stmt.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // SELECT por ID
    public Participante buscarPorId(int id) {
        String sql = "SELECT * FROM Participante WHERE id_participante = ?";

        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new Participante(
                        rs.getInt("id_participante"),
                        rs.getString("nombre"),
                        rs.getInt("puntos"),
                        rs.getString("mail") // 👈 mail
                );
            }

            return null;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // SELECT todos
    public List<Participante> listarTodos() {
        String sql = "SELECT * FROM Participante";
        List<Participante> lista = new ArrayList<>();

        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                lista.add(new Participante(
                        rs.getInt("id_participante"),
                        rs.getString("nombre"),
                        rs.getInt("puntos"),
                        rs.getString("mail") // 👈 mail
                ));
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return lista;
    }
}