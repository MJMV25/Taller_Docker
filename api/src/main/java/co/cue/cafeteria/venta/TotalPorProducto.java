package co.cue.cafeteria.venta;

/** Unidades y dinero vendidos de un producto. En JPQL, sum(...) de enteros es Long. */
public record TotalPorProducto(String producto, long unidades, long total) {
}
