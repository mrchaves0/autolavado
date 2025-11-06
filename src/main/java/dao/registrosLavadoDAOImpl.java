package dao;

import model.registrosLavado;
import util.ConexionBD;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class registrosLavadoDAOImpl implements registrosLavadoDAO {

    @Override
    public void crear(registrosLavado registrosLavado) {
        String sql = "INSERT INTO registrosLavado (registroID, vehiculoID, servicioID, fechaLavado, horaInicio, horaFin, precioTotal) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, registrosLavado.getRegistroID());
            stmt.setInt(2, registrosLavado.getVehiculoID());
            stmt.setInt(3, registrosLavado.getServicioID());
            stmt.setDate(4, registrosLavado.getFechaLavado());
            stmt.setTime(5, registrosLavado.getHoraInicio());
            stmt.setTime(6, registrosLavado.getHoraFin());
            stmt.setDouble(7, registrosLavado.getPrecioTotal());
            stmt.executeUpdate();

            System.out.println("Registro agregado correctamente.");

        } catch (SQLException e) {
            System.out.println("Error al agregar el registro: " + e.getMessage());
        }
    }

    @Override
    public registrosLavado leer(int registroID) {
        registrosLavado registrosLavado = null;
        String sql = "SELECT * FROM registrosLavado WHERE registroID = ?";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, registroID);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                registrosLavado = new registrosLavado(
                        rs.getInt("registroID"),
                        rs.getInt("vehiculoID"),
                        rs.getInt("servicioID"),
                        rs.getDate("fechaLavado"),
                        rs.getTime("horaInicio"),
                        rs.getTime("horaFin"),
                        rs.getDouble("precioTotal")
                );
            }

        } catch (SQLException e) {
            System.out.println("Error al leer el registro: " + e.getMessage());
        }
        return registrosLavado;
    }

    @Override
    public void actualizar(registrosLavado registrosLavado) {
        String sql = "UPDATE registrosLavado SET vehiculoID = ?, servicioID = ?, fechaLavado = ?, horaInicio = ?, horaFin = ?, precioTotal = ? WHERE registroID = ?";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, registrosLavado.getVehiculoID());
            stmt.setInt(2, registrosLavado.getServicioID());
            stmt.setDate(3, registrosLavado.getFechaLavado());
            stmt.setTime(4, registrosLavado.getHoraInicio());
            stmt.setTime(5, registrosLavado.getHoraFin());
            stmt.setDouble(6, registrosLavado.getPrecioTotal());
            stmt.setInt(7, registrosLavado.getRegistroID());
            stmt.executeUpdate();

            System.out.println("Registro actualizado correctamente.");

        } catch (SQLException e) {
            System.out.println("Error al actualizar el registro: " + e.getMessage());
        }
    }

    @Override
    public void eliminar(int registroID) {
        String sql = "DELETE FROM registrosLavado WHERE registroID = ?";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, registroID);
            stmt.executeUpdate();

            System.out.println("Registro eliminado correctamente.");

        } catch (SQLException e) {
            System.out.println("Error al eliminar el registro: " + e.getMessage());
        }
    }

    @Override
    public List<registrosLavado> listar() {
        List<registrosLavado> lista = new ArrayList<>();
        String sql = "SELECT * FROM registrosLavado";

        try (Connection conn = ConexionBD.obtenerConexion();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                registrosLavado registrosLavado = new registrosLavado(
                        rs.getInt("registroID"),
                        rs.getInt("vehiculoID"),
                        rs.getInt("servicioID"),
                        rs.getDate("fechaLavado"),
                        rs.getTime("horaInicio"),
                        rs.getTime("horaFin"),
                        rs.getDouble("precioTotal")
                );
                lista.add(registrosLavado);
            }

        } catch (SQLException e) {
            System.out.println("Error al listar los registros: " + e.getMessage());
        }

        return lista;
    }
}
