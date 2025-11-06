package dao;

import model.registrosLavado;
import java.util.List;

public interface registrosLavadoDAO {


    void crear(registrosLavado registrosLavado);
    registrosLavado leer(int registroID);

    void actualizar(registrosLavado registrosLavado);

    void eliminar(int registroID);
    List<registrosLavado> listar();
}

