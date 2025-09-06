package clases;

public class ComputadoraPortatil extends ProductoElectrodomestico{
    private String marca;
    private int memoriaRAM;
    private int numeroSerie;

    public ComputadoraPortatil(String nombre, double precio, int cantidadDisponible, String marca, int memoriaRAM, int numeroSerie){
        super(nombre, precio, cantidadDisponible);
        this.marca = marca;
        this.memoriaRAM = memoriaRAM;
        this.numeroSerie = numeroSerie;
    }
    
    public String getMarca(){
        return marca;
    }

    public void setMarca(String marca){
        this.marca = marca;
    }

    public int getMemoriaRAM(){
        return memoriaRAM;
    }

    public void setMemoriaRAM(int memoriaRAM){
        this.memoriaRAM = memoriaRAM;
    }

    public int getNumeroSerie(){
        return numeroSerie;
    }

    public void setNumeroSerie(int numeroSerie){
        this.numeroSerie = numeroSerie;
    }
    
    @Override
    public void mostrarInformacion(){
       System.out.println("Computadora Portatil"); 
       System.out.println("Nombre: " + getNombre());
       System.out.println("Precio: $" + getPrecio());
       System.out.println("Cantidad disponible: " + getCantidadDisponible());
       System.out.println("Marca: " + getMarca());
       System.out.println("Memoria RAM: " + getMemoriaRAM());
       System.out.println("Numero de Serie: " + getNumeroSerie());
    }
}
