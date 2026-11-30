import java.util.Locale;

/**
 * Aplica reglas de precio, disponibilidad y codificación de lotes para inventario.
 * Los descuentos deben expresarse como porcentaje entre 0 y 100; clientes frecuentes
 * reciben un descuento adicional del 5 por ciento después del descuento indicado.
 *
 * @author isaias-0608
 * @version 1.0.0
 */
public class GestorInventario {

    /**
     * Crea un gestor con las reglas predeterminadas para precios, stock y lotes.
     */
    public GestorInventario() {
    }

    /**
     * Calcula el importe final después del descuento de la operación y del beneficio
     * adicional para clientes frecuentes.
     *
     * @param precioBase importe original; debe ser finito y no negativo
     * @param porcentajeDescuento descuento principal, en el intervalo de 0 a 100
     * @param esClienteFrecuente indica si se aplica el descuento adicional del 5 por ciento
     * @return importe a pagar después de aplicar los descuentos en orden
     * @throws IllegalArgumentException si el precio o el porcentaje no es válido
     */
    public double calcularPrecioFinal(double precioBase, double porcentajeDescuento, boolean esClienteFrecuente) {
        if (!Double.isFinite(precioBase) || precioBase < 0) {
            throw new IllegalArgumentException("El precio debe ser finito y no negativo");
        }
        if (!Double.isFinite(porcentajeDescuento)
                || porcentajeDescuento < 0
                || porcentajeDescuento > 100) {
            throw new IllegalArgumentException("El descuento debe estar entre 0 y 100 por ciento");
        }

        double descuento = precioBase * (porcentajeDescuento / 100);
        double total = precioBase - descuento;
        if (esClienteFrecuente) {
            total = total - (total * 0.05);
        }
        return total;
    }

    /**
     * Determina si el inventario puede atender una solicitud completa. Un stock igual
     * a la cantidad solicitada es suficiente; conteos negativos o solicitudes no
     * positivas se consideran inválidos y producen {@code false}.
     *
     * @param stockActual unidades disponibles en inventario
     * @param cantidadSolicitada unidades requeridas por la operación
     * @return {@code true} si el stock cubre la solicitud; {@code false} en otro caso
     */
    public boolean hayStockSuficiente(int stockActual, int cantidadSolicitada) {
        if (stockActual < 0 || cantidadSolicitada <= 0) {
            return false;
        }
        return stockActual >= cantidadSolicitada;
    }

    /**
     * Construye el identificador de un lote con la categoría normalizada en mayúsculas
     * y el número positivo del lote.
     *
     * @param categoria nombre de la categoría; se recortan espacios y se convierte a mayúsculas
     * @param numero consecutivo positivo del lote
     * @return código con formato {@code CATEGORIA-numero}, o {@code null} si la categoría
     *         es nula o está vacía después de quitar espacios
     * @throws IllegalArgumentException si el número del lote es cero o negativo
     */
    public String generarCodigoLote(String categoria, int numero) {
        if (numero <= 0) {
            throw new IllegalArgumentException("El número de lote debe ser mayor que cero");
        }
        if (categoria == null || categoria.isBlank()) {
            return null;
        }
        return categoria.trim().toUpperCase(Locale.ROOT) + "-" + numero;
    }
}
