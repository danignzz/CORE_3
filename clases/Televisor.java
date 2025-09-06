package clases;

public class Televisor extends ProductoElectrodomestico{
    private int tamanoPantalla;
    private String resolucion;   

    public Televisor(String nombre, double precio, int cantidadDisponible, int tamanoPantalla, String resolucion){
        
        super(nombre, precio, cantidadDisponible);
        this.tamanoPantalla = tamanoPantalla;
        this.resolucion = resolucion;
    }

    public int getTamanoPantalla(){
        return tamanoPantalla;
    }

    public void setTamanoPantalla(int tamanoPantalla){
        this.tamanoPantalla = tamanoPantalla;
    }

    public String getResolucion(){
        return resolucion;
    }

    public void setResolucion(String resolucion){
        this.resolucion = resolucion;
    }

    @Override
    public void mostrarInformacion(){
        System.out.println("Televisor");
        System.out.println("Nombre: " + getNombre());
        System.out.println("Precio $" + getPrecio());
        System.out.println("Cantidad Disponible " + getCantidadDisponible());
        System.out.println("Tamaño Pantalla " + getTamanoPantalla());
        System.out.println("Resolucion " + getResolucion());

    }
}
