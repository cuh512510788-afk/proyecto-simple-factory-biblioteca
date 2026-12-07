package mx.com.cuh.biblioteca.dominio;

/**
 * Producto concreto para lectores con perfil de Estudiante.
 */
public class PoliticaPrestamoEstudiante implements PoliticaPrestamo {
    private static final double TARIFA_DIARIA_RECARGO = 5.00;

    @Override
    public String getTipoLector() {
        return "ESTUDIANTE";
    }

    @Override
    public int getDiasPrestamo() {
        return 7;
    }

    @Override
    public int getMaxRenovaciones() {
        return 2;
    }

    @Override
    public double calcularRecargoPorRetraso(int diasRetraso) {
        return Math.max(0, diasRetraso) * TARIFA_DIARIA_RECARGO;
    }
}
