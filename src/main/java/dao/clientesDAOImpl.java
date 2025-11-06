package dao;

import model.clientes;
import util.ConexionBD;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class clientesDAOImpl implements clientesDAO {

    @Override
    public void crear(clientes clientes) {
        String sql = "INSERT INTO clientes (clienteID, nombre, apellido, telefono, email, direccion) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, clientes.getClienteID());
            ps.setString(2, clientes.getNombre());
            ps.setString(3, clientes.getApellido());
            ps.setString(4, clientes.getTelefono());
            ps.setString(5, clientes.getEmail());
            ps.setString(6, clientes.getDireccion());
            ps.executeUpdate();

            System.out.println("cliente agregado correctamente.");

        } catch (SQLException e) {
            System.out.println("error al insertar cliente: " + e.getMessage());
        }
    }

    @Override
    public clientes leer(int clienteId) {
        String sql = "SELECT * FROM clientes WHERE clienteID = ?";
        clientes clientes = null;

        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, clienteId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                clientes = new clientes(
                        rs.getInt("clienteID"),
                        rs.getString("nombre"),
                        rs.getString("apellido"),
                        rs.getString("telefono"),
                        rs.getString("email"),
                        rs.getString("direccion")
                );
            }

        } catch (SQLException e) {
            System.out.println("error al leer cliente: " + e.getMessage());
        }

        return clientes;
    }

    @Override
    public void actualizar(clientes clientes) {
        String sql = "UPDATE clientes SET nombre = ?, apellido = ?, telefono = ?, email = ?, direccion = ? WHERE clienteID = ?";

        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, clientes.getNombre());
            ps.setString(2, clientes.getApellido());
            ps.setString(3, clientes.getTelefono());
            ps.setString(4, clientes.getEmail());
            ps.setString(5, clientes.getDireccion());
            ps.setInt(6, clientes.getClienteID());
            ps.executeUpdate();

            System.out.println("cliente actualizado correctamente.");

        } catch (SQLException e) {
            System.out.println("error al actualizar cliente: " + e.getMessage());
        }
    }

    @Override
    public void eliminar(int clienteId) {
        String sql = "DELETE FROM clientes WHERE clienteID = ?";

        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, clienteId);
            ps.executeUpdate();

            System.out.println("cliente eliminado correctamente.");

        } catch (SQLException e) {
            System.out.println("error al eliminar cliente: " + e.getMessage());
        }
    }

    @Override
    public List<clientes> listar() {
        List<clientes> lista = new ArrayList<>();
        String sql = "SELECT * FROM clientes";

        try (Connection con = ConexionBD.obtenerConexion();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                clientes clientes = new clientes(
                        rs.getInt("clienteID"),
                        rs.getString("nombre"),
                        rs.getString("apellido"),
                        rs.getString("telefono"),
                        rs.getString("email"),
                        rs.getString("direccion")
                );
                lista.add(clientes);
            }

        } catch (SQLException e) {
            System.out.println("error al listar clientes: " + e.getMessage());
        }

        return lista;
    }
}
