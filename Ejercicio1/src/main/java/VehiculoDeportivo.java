
public class VehiculoDeportivo {
    private String marca;
    private double velocidad;
    private boolean turbo;
    
    public VehiculoDeportivo(String marca, double velocidad, boolean turbo) {
        this.marca = marca;
        this.velocidad = velocidad;
        this.turbo = turbo;
    }
    
    public String getMarca() {
        return marca;
    }
    
    public double getVelocidad() {
        return velocidad;
    }
    
    public boolean isTurbo() {
        return turbo;
    }
    
    public void setMarca(String marca) {
        this.marca = marca;
    }
    
    public void setVelocidad(double velocidad) {
        this.velocidad = velocidad;
    }
    
    public void setTurbo(boolean turbo) {
        this.turbo = turbo;
    }
    
    public void mostrarInfo() {
        System.out.println("Marca: " + marca + ", Velocidad: " + velocidad + " km/h, Turbo: " + (turbo ? "Sí" : "No"));
    }
    
    public void mover() {
        System.out.println("El vehículo deportivo acelera con turbo");
    }
}
