package almacen;

import java.util.ArrayList;
import java.util.List;

public class Inventario {
    private List<Producto> productos;

    // Constructor
    public Inventario() {
        productos = new ArrayList<>();
    }

    // Agregar producto
    public void agregarProducto(Producto p) {
        productos.add(p);
    }

    // Quitar producto
    public void quitarProducto(String nombre) {
        productos.removeIf(p -> p.getNombre().equals(nombre));
    }

    // Obtener inventario completo
    public List<Producto> obtenerInventario() {
        return productos;
    }
}
