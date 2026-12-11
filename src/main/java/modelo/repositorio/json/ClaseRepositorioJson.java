package modelo.repositorio.json;

import modelo.Clase;
import modelo.repositorio.ClaseRepositorio;

import java.util.List;

public class ClaseRepositorioJson implements ClaseRepositorio {
    /*
    Clase destinada al guardado en archivo JSON de las clases, este se debe reemplazar en la clase de aplicación
    (cambiar el atributo ClaseRepositorioMemoria a ClaseRepositorioJson y crear una nueva instancia de
    ClaseRepositorioJson).
     */

    @Override
    public List<Clase> listarClases() {
        // TODO
        return List.of();
    }

    @Override
    public void guardarClase(Clase clase) {
        // TODO
    }
}
