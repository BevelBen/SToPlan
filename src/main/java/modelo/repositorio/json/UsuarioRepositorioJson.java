package modelo.repositorio.json;

import modelo.Clase;
import modelo.Estudiante;
import modelo.Rut;
import modelo.Usuario;
import modelo.repositorio.UsuarioRepositorio;

import java.util.List;

public class UsuarioRepositorioJson implements UsuarioRepositorio {
    /*
    Clase destinada al guardado en archivo JSON de los usuarios, este se debe reemplazar en la clase de aplicación
    (cambiar el atributo UsuarioRepositorioMemoria a UsuarioRepositorioJson y crear una nueva instancia de
    UsuarioRepositorioJson).
     */

    @Override
    public void guardarUsuario(Usuario usuario) {
        // TODO
    }

    @Override
    public Usuario buscarPorRut(Rut rut) {
        // TODO
        return null;
    }

    @Override
    public List<Estudiante> listarEstudiantes() {
        // TODO
        return List.of();
    }

    @Override
    public List<Estudiante> buscarPorClase(Clase clase) {
        // TODO
        return List.of();
    }
}
