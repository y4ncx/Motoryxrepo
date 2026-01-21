package org.y4ncx.domain.ports.in;

import org.y4ncx.domain.model.Moto;

import java.util.List;

public interface MotoService {
    //Crear
    Moto crearMoto (Moto moto);
    //Editar
    Moto editarMoto (Long id, Moto motoEditada);
    //Eliminar
    void eliminarMoto (Long id);
    //Listar
    List<Moto> listarMotos();
    //Read by id
    Moto obtenerMotoPorId(Long id);
}
