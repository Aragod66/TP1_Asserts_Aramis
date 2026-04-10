package restaurante.db;

import restaurante.modelo.Venta;
import restaurante.service.VentaRepository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VentaDAO implements VentaRepository {

    // INSERT (con ID generado)
    public void guardar(Venta venta) {
        String sql = "INSERT INTO Venta (monto, fecha) VALUES (?, ?)";

        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setDouble(1, venta.getMonto());
            stmt.setDate(2, Date.valueOf(venta.getFecha()));

            stmt.executeUpdate();

            // obtener ID generado por la BD
            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                venta.setIdVenta(rs.getInt(1));
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // SELECT por ID
    public Venta buscarPorId(int idVenta) {
        String sql = "SELECT * FROM Venta WHERE id_venta = ?";

        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idVenta);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new Venta(
                        rs.getInt("id_venta"),
                        rs.getDouble("monto"),
                        rs.getDate("fecha").toLocalDate()
                );
            }

            return null;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // SELECT todas
    public List<Venta> listarTodas() {
        String sql = "SELECT * FROM Venta";

        List<Venta> lista = new ArrayList<>();

        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                lista.add(new Venta(
                        rs.getInt("id_venta"),
                        rs.getDouble("monto"),
                        rs.getDate("fecha").toLocalDate()
                ));
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return lista;
    }

    // DELETE por ID
    public void eliminar(int idVenta) {
        String sql = "DELETE FROM Venta WHERE id_venta = ?";

        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idVenta);
            stmt.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // DELETE todas (para tests)
    public void eliminarTodas() {
        String sql = "DELETE FROM Venta";

        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}