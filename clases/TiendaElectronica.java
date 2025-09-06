package clases;

import java.util.ArrayList;

public class TiendaElectronica {

    private ArrayList<ProductoElectrodomestico> listaDeProductos;

    public TiendaElectronica() {
        this.listaDeProductos = new ArrayList<>();
    }

    public void agregarProducto(ProductoElectrodomestico producto) {
        listaDeProductos.add(producto);
        System.out.println("Producto agregado: " + producto.getNombre());
    }

    public void mostrarProductos() {
        System.out.println("=== Inventario de la tienda ===");
        for (ProductoElectrodomestico producto : listaDeProductos) {
            producto.mostrarInformacion();
        }
    }

    public ProductoElectrodomestico buscarProducto(String nombre) {
        for (ProductoElectrodomestico producto : listaDeProductos) {
            if (producto.getNombre().equalsIgnoreCase(nombre)) {
                return producto;
            }
        }
        return null;
    }

    public void realizarVenta(String nombre) {
        ProductoElectrodomestico producto = buscarProducto(nombre);
        if (producto != null) {
            if (producto.getCantidadDisponible() > 0) {
                // Reducir cantidad disponible en 1
                producto.setCantidadDisponible(producto.getCantidadDisponible() - 1);
                System.out.println("Venta realizada: " + producto.getNombre());
                System.out.println("Stock restante: " + producto.getCantidadDisponible());
            } else {
                // Producto agotado
                System.out.println("Producto agotado: " + producto.getNombre());
            }
        } else {
            System.out.println("Producto no encontrado en el inventario.");
        }
    }
}
