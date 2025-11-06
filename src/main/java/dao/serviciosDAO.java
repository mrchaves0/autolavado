package dao;

import model.servicios;
import java.util.List;

public interface serviciosDAO {
    void crear(servicios servicios);
    servicios leer(int servicioID);
    void actualizar(servicios servicios);
    void eliminar(int servicioID);
    List<servicios> listar();
}
