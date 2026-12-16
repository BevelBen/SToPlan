package modelo.repositorio.json;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import modelo.Clase;
import modelo.repositorio.ClaseRepositorio;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class ClaseRepositorioJson implements ClaseRepositorio {
    private final Path archivo;
    private final Gson gson;
    private final List<Clase> clases;

    public ClaseRepositorioJson() {
        this(Path.of("datos", "clases.json"));
    }

    public ClaseRepositorioJson(Path archivo) {
        this.archivo = archivo;
        this.gson = new GsonBuilder().setPrettyPrinting().create();
        this.clases = cargarDesdeArchivo();
    }

    @Override
    public List<Clase> listarClases() {
        return List.copyOf(clases);
    }

    @Override
    public void guardarClase(Clase clase) {
        if (clases.contains(clase)) {
            throw new IllegalStateException("Ya existe una clase con dicho código.");
        }
        clases.add(clase);
        persistir();
    }

    private List<Clase> cargarDesdeArchivo() {
        if (!Files.exists(archivo)) {
            return new ArrayList<>();
        }
        try (Reader reader = Files.newBufferedReader(archivo)) {
            Type tipoLista = new TypeToken<List<Clase>>() {}.getType();
            List<Clase> cargadas = gson.fromJson(reader, tipoLista);
            return cargadas != null ? new ArrayList<>(cargadas) : new ArrayList<>();
        } catch (IOException e) {
            throw new IllegalStateException("Error al leer clases desde JSON: " + e.getMessage(), e);
        }
    }

    private void persistir() {
        try {
            if (archivo.getParent() != null) {
                Files.createDirectories(archivo.getParent());
            }
            try (Writer writer = Files.newBufferedWriter(archivo)) {
                gson.toJson(clases, writer);
            }
        } catch (IOException e) {
            throw new IllegalStateException("Error al guardar clases en JSON: " + e.getMessage(), e);
        }
    }
}