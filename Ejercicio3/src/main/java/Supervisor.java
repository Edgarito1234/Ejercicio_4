
public class Supervisor extends Empleado {
    private String departamento;
    private double bonoAntiguedad;
    
    public String getDepartamento() {
        return departamento;
    }
    
    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }
    
    public double getBonoAntiguedad() {
        return bonoAntiguedad;
    }
    
    public void setBonoAntiguedad(double bonoAntiguedad) {
        this.bonoAntiguedad = bonoAntiguedad;
    }
    
    @Override
    public double calcularSalario() {
        return getSalarioBase() + bonoAntiguedad;
    }
    
    @Override
    public void mostrarInfo() {
        System.out.println("Nombre: " + getNombre() + ", Salario: " + calcularSalario() + 
                         ", Departamento: " + departamento + ", Bono Antigüedad: " + bonoAntiguedad);
    }
}
