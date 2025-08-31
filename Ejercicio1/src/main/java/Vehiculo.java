
public class Vehiculo {
    private String marca;
    private double velocidad;
    
    public Vehiculo(String marca, double velocidad) {
        this.marca = marca;
        this.velocidad = velocidad;
    }
    
    public String getMarca() {
        return marca;
    }
    
    public double getVelocidad() {
        return velocidad;
    }
    
    public void setMarca(String marca) {
        this.marca = marca;
    }
    
    public void setVelocidad(double velocidad) {
        this.velocidad = velocidad;
    }
    
    public void mostrarInfo() {
        System.out.println("Marca: " + marca + ", Velocidad: " + velocidad + " km/h");
    }
    
    @Override
    public String toString() {
        return "Vehiculo{marca='" + marca + "', velocidad=" + velocidad + " km/h}";
    }
    
    public void mover() {
        System.out.println("El vehículo se está moviendo");
    }
}
