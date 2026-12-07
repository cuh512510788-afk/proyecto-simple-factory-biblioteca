package mx.com.cuh.biblioteca.servicio;

import mx.com.cuh.biblioteca.dominio.PoliticaPrestamo;
import mx.com.cuh.biblioteca.fabrica.FabricaPoliticasPrestamo;

/**
 * Cliente del patrón Simple Factory:
 * Solicita políticas de préstamo únicamente a través de FabricaPoliticasPrestamo
 * y opera exclusivamente contra la interfaz común PoliticaPrestamo,
 * sin instanciar ni depender directamente de clases concretas.
 */
public class ServicioPrestamosBiblioteca {

    public PoliticaPrestamo procesarSolicitudPrestamo(String nombreLector, String tituloLibro, String opcionPerfil) {
        PoliticaPrestamo politica = FabricaPoliticasPrestamo.crearPolitica(opcionPerfil);
        System.out.println("[Préstamo Registrado] Lector: " + nombreLector
                + " | Libro: '" + tituloLibro + "'"
                + " | Clase creada: " + politica.getClass().getSimpleName());
        System.out.println("   -> " + politica.resumirCondiciones());
        return politica;
    }
}
