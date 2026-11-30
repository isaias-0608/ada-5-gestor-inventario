import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GestorInventarioTest {

    private final GestorInventario gestor = new GestorInventario();

    @Test
    void calculaPrecioConDescuentoNormal() {
        // Arrange
        double precioBase = 200.0;

        // Act
        double precioFinal = gestor.calcularPrecioFinal(precioBase, 10.0, false);

        // Assert
        assertEquals(180.0, precioFinal, 0.0001);
    }

    @Test
    void aceptaDescuentoDeCeroPorCiento() {
        // Arrange
        double precioBase = 125.0;

        // Act
        double precioFinal = gestor.calcularPrecioFinal(precioBase, 0.0, false);

        // Assert
        assertEquals(125.0, precioFinal, 0.0001);
    }

    @Test
    void aceptaDescuentoDeCienPorCiento() {
        // Arrange
        double precioBase = 125.0;

        // Act
        double precioFinal = gestor.calcularPrecioFinal(precioBase, 100.0, false);

        // Assert
        assertEquals(0.0, precioFinal, 0.0001);
    }

    @Test
    void rechazaDescuentoNegativo() {
        // Arrange
        double descuentoInvalido = -1.0;

        // Act y Assert
        assertThrows(IllegalArgumentException.class,
                () -> gestor.calcularPrecioFinal(100.0, descuentoInvalido, false));
    }

    @Test
    void rechazaDescuentoMayorAlCienPorCiento() {
        // Arrange
        double descuentoInvalido = 100.01;

        // Act y Assert
        assertThrows(IllegalArgumentException.class,
                () -> gestor.calcularPrecioFinal(100.0, descuentoInvalido, false));
    }

    @Test
    void aplicaDescuentoAdicionalAClienteFrecuente() {
        // Arrange
        double precioBase = 200.0;

        // Act
        double precioFinal = gestor.calcularPrecioFinal(precioBase, 10.0, true);

        // Assert
        assertEquals(171.0, precioFinal, 0.0001);
    }

    @Test
    void rechazaPrecioBaseNegativo() {
        // Arrange
        double precioInvalido = -0.01;

        // Act y Assert
        assertThrows(IllegalArgumentException.class,
                () -> gestor.calcularPrecioFinal(precioInvalido, 0.0, false));
    }

    @Test
    void rechazaPrecioBaseNoFinito() {
        // Arrange
        double precioInvalido = Double.NaN;

        // Act y Assert
        assertThrows(IllegalArgumentException.class,
                () -> gestor.calcularPrecioFinal(precioInvalido, 0.0, false));
    }

    @Test
    void consideraSuficienteElStockExactoSolicitado() {
        // Arrange
        int stockActual = 8;
        int cantidadSolicitada = 8;

        // Act
        boolean hayStock = gestor.hayStockSuficiente(stockActual, cantidadSolicitada);

        // Assert
        assertTrue(hayStock);
    }

    @Test
    void consideraSuficienteElStockMayorAlSolicitado() {
        // Arrange
        int stockActual = 9;
        int cantidadSolicitada = 8;

        // Act
        boolean hayStock = gestor.hayStockSuficiente(stockActual, cantidadSolicitada);

        // Assert
        assertTrue(hayStock);
    }

    @Test
    void consideraInsuficienteElStockMenorAlSolicitado() {
        // Arrange
        int stockActual = 7;
        int cantidadSolicitada = 8;

        // Act
        boolean hayStock = gestor.hayStockSuficiente(stockActual, cantidadSolicitada);

        // Assert
        assertFalse(hayStock);
    }

    @Test
    void rechazaConteosDeStockInvalidos() {
        // Arrange
        int stockActual = -1;
        int cantidadSolicitada = 0;

        // Act
        boolean hayStock = gestor.hayStockSuficiente(stockActual, cantidadSolicitada);

        // Assert
        assertFalse(hayStock);
    }

    @Test
    void generaCodigoNormalizadoParaCategoriaValida() {
        // Arrange
        String categoria = "  electronica ";

        // Act
        String codigo = gestor.generarCodigoLote(categoria, 12);

        // Assert
        assertEquals("ELECTRONICA-12", codigo);
    }

    @Test
    void devuelveNuloParaCategoriaNulaOVacia() {
        // Arrange
        String categoriaNula = null;
        String categoriaVacia = "   ";

        // Act
        String codigoNulo = gestor.generarCodigoLote(categoriaNula, 1);
        String codigoVacio = gestor.generarCodigoLote(categoriaVacia, 1);

        // Assert
        assertNull(codigoNulo);
        assertNull(codigoVacio);
    }

    @Test
    void rechazaNumeroDeLoteCero() {
        // Arrange
        int numeroInvalido = 0;

        // Act y Assert
        assertThrows(IllegalArgumentException.class,
                () -> gestor.generarCodigoLote("electronica", numeroInvalido));
    }

    @Test
    void rechazaNumeroDeLoteNegativo() {
        // Arrange
        int numeroInvalido = -1;

        // Act y Assert
        assertThrows(IllegalArgumentException.class,
                () -> gestor.generarCodigoLote("electronica", numeroInvalido));
    }
}
