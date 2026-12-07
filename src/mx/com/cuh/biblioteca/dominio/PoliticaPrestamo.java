package mx.com.cuh.biblioteca.dominio;

/**
 * Interfaz común (Producto) devuelta por la Simple Factory.
 * Permite que los clientes operen de forma polimórfica sin conocer
 * las clases concretas de cada tipo de lector.
 */
public interface PoliticaPrestamo {
    String getTipoLector();

    int getDiasPrestamo();

    int getMaxRenovaciones();

    double calcularRecargoPorRetraso(int diasRetraso);

    default String resumirCondiciones() {
        return String.format(
                "Perfil: %-13s | Plazo: %2d días | Renovaciones máx: %d | Recargo (3 días atraso): $%.2f MXN",
                getTipoLector(),
                getDiasPrestamo(),
                getMaxRenovaciones(),
                calcularRecargoPorRetraso(3)
        );
    }
}
