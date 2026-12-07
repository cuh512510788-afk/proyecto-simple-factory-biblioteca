package mx.com.cuh.biblioteca.fabrica;

import java.util.List;
import java.util.Locale;
import mx.com.cuh.biblioteca.dominio.PoliticaPrestamo;
import mx.com.cuh.biblioteca.dominio.PoliticaPrestamoDocente;
import mx.com.cuh.biblioteca.dominio.PoliticaPrestamoEstudiante;
import mx.com.cuh.biblioteca.dominio.PoliticaPrestamoInvestigador;
import mx.com.cuh.biblioteca.dominio.PoliticaPrestamoVisitante;

/**
 * Patrón Simple Factory (Fábrica Simple):
 * Centraliza la creación de las distintas implementaciones de PoliticaPrestamo
 * a partir de una opción recibida y devuelve siempre la interfaz común.
 */
public final class FabricaPoliticasPrestamo {
    public static final List<String> TIPOS_ADMITIDOS = List.of(
            "ESTUDIANTE",
            "DOCENTE",
            "INVESTIGADOR",
            "VISITANTE"
    );

    private FabricaPoliticasPrestamo() {
        // Evita instanciación innecesaria de la fábrica utilitaria
    }

    /**
     * Crea y devuelve la política de préstamo correspondiente a la opción recibida.
     *
     * @param opcionTipoLector código o nombre del perfil de lector
     * @return implementación concreta expuesta bajo la interfaz común PoliticaPrestamo
     * @throws TipoPoliticaInvalidoException si la opción es nula, vacía o desconocida
     */
    public static PoliticaPrestamo crearPolitica(String opcionTipoLector) {
        if (opcionTipoLector == null || opcionTipoLector.isBlank()) {
            throw new TipoPoliticaInvalidoException(opcionTipoLector, TIPOS_ADMITIDOS);
        }

        String claveNormalizada = opcionTipoLector.trim().toUpperCase(Locale.ROOT);
        return switch (claveNormalizada) {
            case "ESTUDIANTE" -> new PoliticaPrestamoEstudiante();
            case "DOCENTE" -> new PoliticaPrestamoDocente();
            case "INVESTIGADOR" -> new PoliticaPrestamoInvestigador();
            case "VISITANTE" -> new PoliticaPrestamoVisitante();
            default -> throw new TipoPoliticaInvalidoException(opcionTipoLector, TIPOS_ADMITIDOS);
        };
    }
}
