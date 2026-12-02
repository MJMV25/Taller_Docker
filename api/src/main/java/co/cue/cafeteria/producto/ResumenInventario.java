package co.cue.cafeteria.producto;

import java.util.List;

/** Lo que responde GET /api/productos/resumen. valorInventario es long para no desbordarse. */
public record ResumenInventario(int productos, int unidades, long valorInventario, int agotados) {

    public static ResumenInventario de(List<Producto> lista) {
        int unidades = 0;
        long valor = 0;
        int agotados = 0;
        for (Producto p : lista) {
            unidades += p.getStock();
            // Se convierte a long ANTES de multiplicar; si no, la multiplicación se hace en int y se desborda.
            valor += (long) p.getPrecio() * p.getStock();
            if (!p.isDisponible()) {
                agotados++;
            }
        }
        return new ResumenInventario(lista.size(), unidades, valor, agotados);
    }
}
