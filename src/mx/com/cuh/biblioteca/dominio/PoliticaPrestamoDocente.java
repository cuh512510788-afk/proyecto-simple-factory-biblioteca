package mx.com.cuh.biblioteca.dominio;

/**
 * Producto concreto para lectores con perfil de Docente.
 */
public class PoliticaPrestamoDocente implements PoliticaPrestamo {
    private static final double TARIFA_DIARIA_RECARGO = 3.00;

    @Override
    public String getTipoLector() {
        return "DOCENTE";
    }

    @Override
    public int getDiasPrestamo() {
        return 15;
    }

    @Override
    public int getMaxRenovaciones() {
        return 3;
    }

    @Override
    public double calcularRecargoPorRetraso(int diasRetraso) {
        return Math.max(0, diasRetraso) * TARIFA_DIARIA_RECARGO;
    }
}
