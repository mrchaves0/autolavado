package dao;

import model.servicios;
import util.ConexionBD;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class serviciosDAOImpl implements serviciosDAO {

    @Override
    public void crear(servicios servicios) {
        String sql = "INSERT INTO servicios (servicioID, nombre, precio) VALUES (?, ?, ?)";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, servicios.getServicioID());
            stmt.setString(2, servicios.getNombre());
            stmt.setDouble(3, servicios.getPrecio());
            stmt.executeUpdate();

            System.out.println("Servicio agregado correctamente.");

        } catch (SQLException e) {
            System.out.println("Error al agregar el servicio: " + e.getMessage());
        }
    }

    @Override
    public servicios leer(int servicioID) {
        servicios servicios = null;
        String sql = "SELECT * FROM servicios WHERE servicioID = ?";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, servicioID);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                servicios = new servicios(
                        rs.getInt("servicioID"),
                        rs.getString("nombre"),
                        rs.getDouble("precio")
                );
            }

        } catch (SQLException e) {
            System.out.println("Error al leer el servicio: " + e.getMessage());
        }
        return servicios;
    }

    @Override
    public void actualizar(servicios servicios) {
        String sql = "UPDATE servicios SET nombre = ?, precio = ? WHERE servicioID = ?";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, servicios.getNombre());
            stmt.setDouble(2, servicios.getPrecio());
            stmt.setInt(3, servicios.getServicioID());
            stmt.executeUpdate();

            System.out.println("Servicio actualizado correctamente.");

        } catch (SQLException e) {
            System.out.println("Error al actualizar el servicio: " + e.getMessage());
        }
    }

    @Override
    public void eliminar(int servicioID) {
        String sql = "DELETE FROM servicios WHERE servicioID = ?";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, servicioID);
            stmt.executeUpdate();

            System.out.println("Servicio eliminado correctamente.");

        } catch (SQLException e) {
            System.out.println("Error al eliminar el servicio: " + e.getMessage());
        }
    }

    @Override
    public List<servicios> listar() {
        List<servicios> lista = new ArrayList<>();
        String sql = "SELECT * FROM servicios";

        try (Connection conn = ConexionBD.obtenerConexion();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                servicios servicios = new servicios(
                        rs.getInt("servicioID"),
                        rs.getString("nombre"),
                        rs.getDouble("precio")
                );
                lista.add(servicios);
            }

        } catch (SQLException e) {
            System.out.println("Error al listar los servicios: " + e.getMessage());
        }

        return lista;
    }
}
