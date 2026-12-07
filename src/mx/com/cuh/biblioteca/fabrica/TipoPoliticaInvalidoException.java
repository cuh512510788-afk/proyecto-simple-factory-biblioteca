package mx.com.cuh.biblioteca.fabrica;

import java.util.List;

/**
 * Excepción explícita lanzada por la Simple Factory cuando recibe una opción
 * no reconocida, nula o vacía.
 */
public class TipoPoliticaInvalidoException extends IllegalArgumentException {
    private final String opcionRecibida;
    private final List<String> opcionesAdmitidas;

    public TipoPoliticaInvalidoException(String opcionRecibida, List<String> opcionesAdmitidas) {
        super("Opción de tipo de lector inválida: '" + opcionRecibida
                + "'. Opciones admitidas por la fábrica: " + opcionesAdmitidas);
        this.opcionRecibida = opcionRecibida;
        this.opcionesAdmitidas = List.copyOf(opcionesAdmitidas);
    }

    public String getOpcionRecibida() {
        return opcionRecibida;
    }

    public List<String> getOpcionesAdmitidas() {
        return opcionesAdmitidas;
    }
}
