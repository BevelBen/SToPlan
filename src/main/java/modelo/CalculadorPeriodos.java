package modelo;

import java.time.LocalDate;
import java.util.*;

/**
 * Calcula los mejores periodos dado un grupo de estudiantes y una semana en concreto.
 */
public class CalculadorPeriodos {
    private final Map<LocalDate, Map<String, Map<Periodo, Integer>>> clasificacionesPorSemana = new HashMap<>();
    /**
     * Calcula los mejores periodos en una semana dada una lista de estudiantes.
     */

    public Map<LocalDate, Map<String, Map<Periodo, Integer>>> calcularPeriodos(List<Estudiante> estudianteList, LocalDate inicioSemana) {

        Map<String, Map<Periodo, Integer>> clasificacionPorDia = crearSemana();

        estudianteList.forEach(estudiante -> {
            Map<Franja, Calificacion> disponibilidades = estudiante.getDisponibilidades();

            disponibilidades.forEach((franja, calificacion) -> {

                LocalDate fecha = franja.fecha();

                if (fecha.isBefore(inicioSemana) || !fecha.isBefore(inicioSemana.plusDays(6))) {
                    return;
                }

                if (calificacion.getValor() != 1) {

                    String dia = franja.semanal().dia().getAbreviatura();
                    Periodo periodo = franja.periodo();

                    clasificacionPorDia.get(dia).merge(periodo, calificacion.getValor(), Integer::sum);
                }
            });
        });

        clasificacionesPorSemana.put(inicioSemana, clasificacionPorDia);

        return clasificacionesPorSemana;
    }

    private Map<String, Map<Periodo, Integer>> crearSemana() {
        Map<String, Map<Periodo, Integer>> diasSemana = new HashMap<>();

        String[] dias = {DiaSemana.LUNES.getAbreviatura(),
                        DiaSemana.MARTES.getAbreviatura(),
                        DiaSemana.MIERCOLES.getAbreviatura(),
                        DiaSemana.JUEVES.getAbreviatura(),
                        DiaSemana.VIERNES.getAbreviatura(),
                        DiaSemana.SABADO.getAbreviatura()};

        for (String dia : dias) {

            Map<Periodo, Integer> periodos = new EnumMap<>(Periodo.class);

            for (Periodo periodo : Periodo.values()) {
                periodos.put(periodo, 0);
            }

            diasSemana.put(dia, periodos);
        }

        return diasSemana;
    }
}
