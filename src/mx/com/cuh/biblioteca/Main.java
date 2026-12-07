package mx.com.cuh.biblioteca;

import mx.com.cuh.biblioteca.dominio.PoliticaPrestamo;
import mx.com.cuh.biblioteca.fabrica.FabricaPoliticasPrestamo;
import mx.com.cuh.biblioteca.fabrica.TipoPoliticaInvalidoException;
import mx.com.cuh.biblioteca.servicio.ServicioPrestamosBiblioteca;

/**
 * Demostración ejecutiva del patrón Simple Factory:
 * 1. Crea y muestra cada uno de los tipos admitidos a través de la fábrica centralizada.
 * 2. Demuestra el comportamiento explícito ante opciones inválidas o vacías.
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=========================================================================");
        System.out.println(" DEMOSTRACIÓN DE SIMPLE FACTORY: POLÍTICAS DE PRÉSTAMO EN BIBLIOTECA");
        System.out.println("=========================================================================\n");

        ServicioPrestamosBiblioteca servicio = new ServicioPrestamosBiblioteca();

        // 1. Demostración de todos los tipos admitidos
        System.out.println("[Fase 1] Creando políticas para todos los tipos admitidos: "
                + FabricaPoliticasPrestamo.TIPOS_ADMITIDOS + "\n");

        String[][] solicitudesValidas = {
                {"Ana Martínez", "Clean Architecture", "ESTUDIANTE"},
                {"Dr. Luis Gómez", "Design Patterns (GoF)", "docente"},
                {"Dra. Sofía Navarro", "Designing Data-Intensive Applications", "  Investigador  "},
                {"Jorge Pérez", "Introducción a Algoritmos", "VISITANTE"}
        };

        for (String[] solicitud : solicitudesValidas) {
            PoliticaPrestamo politica = servicio.procesarSolicitudPrestamo(
                    solicitud[0],
                    solicitud[1],
                    solicitud[2]
            );
            System.out.println("   -> Recargo por 5 días de atraso: $"
                    + String.format("%.2f", politica.calcularRecargoPorRetraso(5)) + " MXN\n");
        }

        // 2. Demostración de comportamiento explícito ante opciones inválidas
        System.out.println("[Fase 2] Probando comportamiento explícito ante opciones inválidas...\n");
        String[] opcionesInvalidas = {"ALUMNO_OYENTE", "", null};

        for (String opcionInvalida : opcionesInvalidas) {
            try {
                System.out.println("Solicitando opción: " + (opcionInvalida == null ? "null" : "'" + opcionInvalida + "'"));
                servicio.procesarSolicitudPrestamo("Usuario Prueba", "Libro Genérico", opcionInvalida);
            } catch (TipoPoliticaInvalidoException ex) {
                System.out.println("   [Excepción Controlada] " + ex.getMessage() + "\n");
            }
        }
    }
}
