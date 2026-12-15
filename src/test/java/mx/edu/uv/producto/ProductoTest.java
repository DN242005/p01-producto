package mx.edu.uv.producto;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

class ProductoTest {

    @Test
    void creaProductoConDatosValidos() {
        Producto producto = new Producto(" P-01 ", " Teclado ", new BigDecimal("499.90"), 12);

        assertEquals("P-01", producto.getCodigo());
        assertEquals("Teclado", producto.getNombre());
        assertEquals(new BigDecimal("499.90"), producto.getPrecio());
        assertEquals(12, producto.getExistencia());
    }

    @Test
    void rechazaCodigoVacio() {
        assertThrows(IllegalArgumentException.class,
                () -> new Producto("  ", "Teclado", new BigDecimal("499.90"), 12));
    }

    @Test
    void rechazaNombreNulo() {
        assertThrows(IllegalArgumentException.class,
                () -> new Producto("P-01", null, new BigDecimal("499.90"), 12));
    }

    @Test
    void rechazaPrecioNulo() {
        assertThrows(NullPointerException.class,
                () -> new Producto("P-01", "Teclado", null, 12));
    }

    @Test
    void rechazaPrecioNegativo() {
        assertThrows(IllegalArgumentException.class,
                () -> new Producto("P-01", "Teclado", new BigDecimal("-0.01"), 12));
    }

    @Test
    void rechazaExistenciaNegativa() {
        assertThrows(IllegalArgumentException.class,
                () -> new Producto("P-01", "Teclado", new BigDecimal("499.90"), -1));
    }
}
