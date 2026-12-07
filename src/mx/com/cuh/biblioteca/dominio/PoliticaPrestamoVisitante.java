package mx.com.cuh.biblioteca.dominio;

/**
 * Producto concreto para lectores con perfil de Visitante Externo.
 */
public class PoliticaPrestamoVisitante implements PoliticaPrestamo {
    private static final double TARIFA_DIARIA_RECARGO = 10.00;

    @Override
    public String getTipoLector() {
        return "VISITANTE";
    }

    @Override
    public int getDiasPrestamo() {
        return 3;
    }

    @Override
    public int getMaxRenovaciones() {
        return 0;
    }

    @Override
    public double calcularRecargoPorRetraso(int diasRetraso) {
        return Math.max(0, diasRetraso) * TARIFA_DIARIA_RECARGO;
    }
}
