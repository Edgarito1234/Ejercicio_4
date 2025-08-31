
public class Empleado implements Trabajador {
    private String nombre;
    private double salarioBase;
    
    public Empleado() {
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public double getSalarioBase() {
        return salarioBase;
    }
    
    public void setSalarioBase(double salarioBase) {
        this.salarioBase = salarioBase;
    }
    
    @Override
    public double calcularSalario() {
        return salarioBase;
    }
    
    public void mostrarInfo() {
        System.out.println("Nombre: " + nombre + ", Salario: " + calcularSalario());
    }
}
