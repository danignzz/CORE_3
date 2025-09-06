import clases.ComputadoraPortatil;
import clases.Televisor;
import clases.TiendaElectronica;

public class Aplicacion {
    public static void main(String[] args) {

        TiendaElectronica miTienda = new TiendaElectronica();

        
        Televisor tv1 = new Televisor("Samsung Smart TV", 450000, 5, 55, "4K");
        Televisor tv2 = new Televisor("KIOTO", 650000, 2, 65, "4K");
        ComputadoraPortatil pc1 = new ComputadoraPortatil("Lenovo Thinkpad", 950000, 3, "Lenovo", 16, 123456);
        ComputadoraPortatil pc2 = new ComputadoraPortatil("MacBook Air", 1200000, 1, "Apple", 8, 654321);

       
        miTienda.agregarProducto(tv1);
        miTienda.agregarProducto(tv2);
        miTienda.agregarProducto(pc1);
        miTienda.agregarProducto(pc2);
       
        System.out.println("\n=== Ventas ===");
        miTienda.realizarVenta("Samsung Smart TV");
        miTienda.realizarVenta("MacBook Air");
        miTienda.realizarVenta("MacBook Air");
        System.out.println("\n=== Inventario Después de Ventas ===");
        miTienda.mostrarProductos();
    }
}
