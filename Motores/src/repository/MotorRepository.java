package motores.repositorios;

import motores.Modelo.Motor;
import motores.utils.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MotorRepository {

    public void save(Motor m) {
        String sql = "INSERT INTO motores (marca, modelo, potenciaHP, tipo, precio, stock) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, m.getMarca());
            stmt.setString(2, m.getModelo());
            stmt.setInt(3, m.getPotenciaHP());
            stmt.setString(4, m.getTipo());
            stmt.setDouble(5, m.getPrecio());
            stmt.setInt(6, m.getStock());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Motor> findAll() {
        List<Motor> motores = new ArrayList<>();
        String sql = "SELECT * FROM motores";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Motor m = new Motor(
                        rs.getInt("id"),
                        rs.getString("marca"),
                        rs.getString("Modelo"),
                        rs.getInt("potenciaHP"),
                        rs.getString("tipo"),
                        rs.getDouble("precio"),
                        rs.getInt("stock")
                );
                motores.add(m);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return motores;
    }


    public Motor findById(int id) {
        String sql = "SELECT * FROM motores WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Motor(
                        rs.getInt("id"),
                        rs.getString("marca"),
                        rs.getString("Modelo"),
                        rs.getInt("potenciaHP"),
                        rs.getString("tipo"),
                        rs.getDouble("precio"),
                        rs.getInt("stock")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }


    public void update(Motor m) {
        String sql = "UPDATE motores SET marca=?, modelo=?, potenciaHP=?, tipo=?, precio=?, stock=? WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, m.getMarca());
            stmt.setString(2, m.getModelo());
            stmt.setInt(3, m.getPotenciaHP());
            stmt.setString(4, m.getTipo());
            stmt.setDouble(5, m.getPrecio());
            stmt.setInt(6, m.getStock());
            stmt.setInt(7, m.getId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    public void delete(int id) {
        String sql = "DELETE FROM motores WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
