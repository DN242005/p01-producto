package mx.edu.uv.producto;

import java.math.BigDecimal;
import java.util.Objects;

public final class Producto {
    private final String codigo;
    private final String nombre;
    private final BigDecimal precio;
    private final int existencia;

    public Producto(String codigo, String nombre, BigDecimal precio, int existencia) {
        this.codigo = validarTexto(codigo, "El código");
        this.nombre = validarTexto(nombre, "El nombre");
        this.precio = Objects.requireNonNull(precio, "El precio no puede ser nulo");
        if (precio.signum() < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        if (existencia < 0) {
            throw new IllegalArgumentException("La existencia no puede ser negativa");
        }
        this.existencia = existencia;
    }

    private static String validarTexto(String valor, String campo) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException(campo + " no puede estar vacío");
        }
        return valor.trim();
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public int getExistencia() {
        return existencia;
    }
}
