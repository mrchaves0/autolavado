package dao;

import model.vehiculos;
import java.util.List;

public interface vehiculosDAO {


    void crear(vehiculos vehiculos);

    vehiculos leer(int vehiculoID);
    void actualizar(vehiculos vehiculos);
    void eliminar(int vehiculoID);

    List<vehiculos> listar();
}

