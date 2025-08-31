
public class Main {
    public static void main(String[] args) {
        Empleado empleado = new Empleado();
        empleado.setNombre("Juan Pérez");
        empleado.setSalarioBase(1800.0);
        
        Gerente gerente = new Gerente();
        gerente.setNombre("María García");
        gerente.setSalarioBase(2500.0);
        gerente.setBono(500.0);
        
        Supervisor supervisor = new Supervisor();
        supervisor.setNombre("Carlos López");
        supervisor.setSalarioBase(2200.0);
        supervisor.setDepartamento("Ventas");
        supervisor.setBonoAntiguedad(300.0);
        
        System.out.println("... INFORMACIÓN DE EMPLEADOS ...");
        empleado.mostrarInfo();
        gerente.mostrarInfo();
        supervisor.mostrarInfo();
        
        System.out.println("\n... VERIFICACIÓN DE SALARIOS ...");
        
        if (empleado.calcularSalario() > 2000) {
            System.out.println(empleado.getNombre() + " tiene un salario mayor a 2000");
        }
        
        if (gerente.calcularSalario() > 2000) {
            System.out.println(gerente.getNombre() + " tiene un salario mayor a 2000");
        }
        
        if (supervisor.calcularSalario() > 2000) {
            System.out.println(supervisor.getNombre() + " tiene un salario mayor a 2000");
        }
    }
}
