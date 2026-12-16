package modelo.repositorio.json;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import modelo.*;
import modelo.repositorio.UsuarioRepositorio;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.*;

public class UsuarioRepositorioJson implements UsuarioRepositorio {
    private final Path archivo;
    private final Gson gson;
    private final Map<Rut, Usuario> usuarios;

    public UsuarioRepositorioJson() {
        this(Path.of("datos", "usuarios.json"));
    }

    public UsuarioRepositorioJson(Path archivo) {
        this.archivo = archivo;
        this.gson = new GsonBuilder().setPrettyPrinting().create();
        this.usuarios = cargarDesdeArchivo();
    }

    @Override
    public void guardarUsuario(Usuario usuario) {
        if (usuarios.containsKey(usuario.getRut())) {
            throw new IllegalStateException("Ya existe un usuario con ese rut.");
        }
        usuarios.put(usuario.getRut(), usuario);
        persistir();
    }

    public void actualizar() {
        persistir();
    }

    @Override
    public Usuario buscarPorRut(Rut rut) {
        return usuarios.get(rut);
    }

    @Override
    public List<Estudiante> listarEstudiantes() {
        return usuarios.values().stream()
                .filter(u -> u instanceof Estudiante)
                .map(u -> (Estudiante) u)
                .toList();
    }

    @Override
    public List<Estudiante> buscarPorClase(Clase clase) {
        return listarEstudiantes().stream()
                .filter(e -> e.perteneceClase(clase))
                .toList();
    }

    private Map<Rut, Usuario> cargarDesdeArchivo() {
        Map<Rut, Usuario> mapa = new LinkedHashMap<>();
        if (!Files.exists(archivo)) {
            return mapa;
        }
        try (Reader reader = Files.newBufferedReader(archivo)) {
            Type tipoLista = new TypeToken<List<UsuarioDto>>() {}.getType();
            List<UsuarioDto> dtos = gson.fromJson(reader, tipoLista);
            if (dtos != null) {
                for (UsuarioDto dto : dtos) {
                    Usuario u = dto.aModelo();
                    mapa.put(u.getRut(), u);
                }
            }
            return mapa;
        } catch (IOException e) {
            throw new IllegalStateException("Error al leer usuarios desde JSON: " + e.getMessage(), e);
        }
    }

    private void persistir() {
        try {
            if (archivo.getParent() != null) {
                Files.createDirectories(archivo.getParent());
            }
            List<UsuarioDto> dtos = usuarios.values().stream()
                    .map(UsuarioDto::desdeModelo)
                    .toList();
            try (Writer writer = Files.newBufferedWriter(archivo)) {
                gson.toJson(dtos, writer);
            }
        } catch (IOException e) {
            throw new IllegalStateException("Error al guardar usuarios en JSON: " + e.getMessage(), e);
        }
    }

    private static class UsuarioDto {
        String tipo;
        String rut;
        String nombre;
        String password;
        Integer yearIngreso;
        List<Clase> clases;
        List<HorarioDto> horarioLectivo;
        List<DisponibilidadDto> disponibilidades;

        static UsuarioDto desdeModelo(Usuario u) {
            UsuarioDto dto = new UsuarioDto();
            dto.rut = u.getRut().formatear();
            dto.nombre = u.getNombre();
            dto.password = u.getPassword();

            if (u instanceof Estudiante est) {
                dto.tipo = "ESTUDIANTE";
                dto.yearIngreso = est.getYearIngreso();
                dto.clases = new ArrayList<>(est.clasesEstudiante());
                dto.horarioLectivo = new ArrayList<>();
                est.getHorarioLectivo().forEach((franja, clase) ->
                        dto.horarioLectivo.add(new HorarioDto(franja.dia(), franja.periodo(), clase)));
                dto.disponibilidades = new ArrayList<>();
                est.getDisponibilidades().forEach((franja, calif) ->
                        dto.disponibilidades.add(new DisponibilidadDto(franja.fecha().toString(), franja.periodo(), calif)));
            } else if (u instanceof Administrador) {
                dto.tipo = "ADMINISTRADOR";
            }
            return dto;
        }

        Usuario aModelo() {
            if ("ADMINISTRADOR".equals(tipo)) {
                return new Administrador(rut, nombre, password);
            }
            Estudiante est = new Estudiante(rut, nombre, password, yearIngreso);
            if (clases != null) {
                for (Clase c : clases) {
                    est.agregarClase(c);
                }
            }
            if (horarioLectivo != null) {
                for (HorarioDto h : horarioLectivo) {
                    est.agregarHorarioLectivo(new FranjaSemanal(h.dia, h.periodo), h.clase);
                }
            }
            if (disponibilidades != null) {
                for (DisponibilidadDto d : disponibilidades) {
                    est.cargarDisponibilidad(new Franja(LocalDate.parse(d.fecha), d.periodo), d.calificacion);
                }
            }
            return est;
        }
    }

    private static class HorarioDto {
        DiaSemana dia;
        Periodo periodo;
        Clase clase;

        HorarioDto(DiaSemana dia, Periodo periodo, Clase clase) {
            this.dia = dia;
            this.periodo = periodo;
            this.clase = clase;
        }
    }

    private static class DisponibilidadDto {
        String fecha;
        Periodo periodo;
        Calificacion calificacion;

        DisponibilidadDto(String fecha, Periodo periodo, Calificacion calificacion) {
            this.fecha = fecha;
            this.periodo = periodo;
            this.calificacion = calificacion;
        }
    }
}