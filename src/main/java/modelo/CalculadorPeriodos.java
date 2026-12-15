package modelo;

import java.time.LocalDate;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Calcula los mejores periodos dado un grupo de estudiantes y una semana en concreto.
 */
public class CalculadorPeriodos {

    /**
     * Calcula los mejores periodos en una semana dada una lista de estudiantes.
     */
    public String calcularPeriodos(List<Estudiante> estudianteList, LocalDate inicioSemana) {

        Map<String, Map<Periodo, Integer>> clasificacionPorDia =
                new HashMap<>();

        String[] dias = {"LU", "MA", "MI", "JU", "VI", "SA"};

        for (String dia : dias) {

            Map<Periodo, Integer> periodos = new EnumMap<>(Periodo.class);

            for (Periodo periodo : Periodo.values()) {
                periodos.put(periodo, 0);
            }

            clasificacionPorDia.put(dia, periodos);
        }

        estudianteList.forEach(estudiante -> {

            Map<Franja, Calificacion> disponibilidades = estudiante.getDisponibilidades();

            disponibilidades.forEach((franja, calificacion) -> {

                String dia = franja.semanal().dia().getAbreviatura();
                Periodo periodo = franja.periodo();

                clasificacionPorDia.get(dia).merge(
                        periodo,
                        calificacion.getValor(),
                        Integer::sum
                );

            });
        });

        clasificacionPorDia.forEach((dia, periodos) -> {

            IO.println("Día: " + dia);

            periodos.forEach((periodo, total) -> {
                IO.println(periodo + ": " + total);
            });
        });
    return "";
    }
}
