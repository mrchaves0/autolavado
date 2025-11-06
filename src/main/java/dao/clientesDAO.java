package dao;

import java.util.List;
import model.clientes;

public interface clientesDAO {
    void crear(clientes clientes);

    clientes leer(int clienteId);

    void actualizar(clientes clientes);

    void eliminar(int clienteId);

    List<clientes> listar();

}