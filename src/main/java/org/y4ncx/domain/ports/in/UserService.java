package org.y4ncx.domain.ports.in;

import org.y4ncx.domain.model.Usuario;

import java.util.List;

public interface UserService {
    //Crear
    Usuario crearUsuario (Usuario usuario);
    //Editar
    Usuario editarUsuario (Long id, Usuario usuarioEditado);
    //Eliminar
    void eliminarUsuario(Long id);
    //Listar
    List<Usuario> listarUsuarios();
    //Read by id
    Usuario obtenerUsuarioPorId(Long id);

}
