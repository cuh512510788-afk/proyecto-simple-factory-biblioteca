package mx.com.cuh.biblioteca.dominio;

/**
 * Producto concreto para lectores con perfil de Investigador.
 */
public class PoliticaPrestamoInvestigador implements PoliticaPrestamo {
    private static final double TARIFA_DIARIA_RECARGO = 2.00;

    @Override
    public String getTipoLector() {
        return "INVESTIGADOR";
    }

    @Override
    public int getDiasPrestamo() {
        return 30;
    }

    @Override
    public int getMaxRenovaciones() {
        return 4;
    }

    @Override
    public double calcularRecargoPorRetraso(int diasRetraso) {
        return Math.max(0, diasRetraso) * TARIFA_DIARIA_RECARGO;
    }
}
