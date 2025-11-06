package dao;

import model.vehiculos;
import util.ConexionBD;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class vehiculosDAOImpl implements vehiculosDAO {

    @Override
    public void crear(vehiculos vehiculos) {
        String sql = "INSERT INTO vehiculos (vehiculoID, clienteID, marca, placa, color, tipo) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, vehiculos.getVehiculoID());
            stmt.setInt(2, vehiculos.getClienteID());
            stmt.setString(3, vehiculos.getMarca());
            stmt.setString(4, vehiculos.getPlaca());
            stmt.setString(5, vehiculos.getColor());
            stmt.setString(6, vehiculos.getTipo());
            stmt.executeUpdate();

            System.out.println("Vehículo agregado correctamente.");

        } catch (SQLException e) {
            System.out.println("Error al agregar el vehículo: " + e.getMessage());
        }
    }

    @Override
    public vehiculos leer(int vehiculoID) {
        vehiculos vehiculos = null;
        String sql = "SELECT * FROM vehiculos WHERE vehiculoID = ?";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, vehiculoID);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                vehiculos = new vehiculos(
                        rs.getInt("vehiculoID"),
                        rs.getInt("clienteID"),
                        rs.getString("marca"),
                        rs.getString("placa"),
                        rs.getString("color"),
                        rs.getString("tipo")
                );
            }

        } catch (SQLException e) {
            System.out.println("Error al leer el vehículo: " + e.getMessage());
        }
        return vehiculos;
    }

    @Override
    public void actualizar(vehiculos vehiculos) {
        String sql = "UPDATE vehiculos SET clienteID = ?, marca = ?, placa = ?, color = ?, tipo = ? WHERE vehiculoID = ?";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, vehiculos.getClienteID());
            stmt.setString(2, vehiculos.getMarca());
            stmt.setString(3, vehiculos.getPlaca());
            stmt.setString(4, vehiculos.getColor());
            stmt.setString(5, vehiculos.getTipo());
            stmt.setInt(6, vehiculos.getVehiculoID());
            stmt.executeUpdate();

            System.out.println("Vehículo actualizado correctamente.");

        } catch (SQLException e) {
            System.out.println("Error al actualizar el vehículo: " + e.getMessage());
        }
    }

    @Override
    public void eliminar(int vehiculoID) {
        String sql = "DELETE FROM vehiculos WHERE vehiculoID = ?";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, vehiculoID);
            stmt.executeUpdate();

            System.out.println("Vehículo eliminado correctamente.");

        } catch (SQLException e) {
            System.out.println("Error al eliminar el vehículo: " + e.getMessage());
        }
    }

    @Override
    public List<vehiculos> listar() {
        List<vehiculos> lista = new ArrayList<>();
        String sql = "SELECT * FROM vehiculos";

        try (Connection conn = ConexionBD.obtenerConexion();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                vehiculos vehiculos = new vehiculos(
                        rs.getInt("vehiculoID"),
                        rs.getInt("clienteID"),
                        rs.getString("marca"),
                        rs.getString("placa"),
                        rs.getString("color"),
                        rs.getString("tipo")
                );
                lista.add(vehiculos);
            }

        } catch (SQLException e) {
            System.out.println("Error al listar los vehículos: " + e.getMessage());
        }

        return lista;
    }
}
