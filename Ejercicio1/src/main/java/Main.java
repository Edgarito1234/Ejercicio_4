
public class Main {
    public static void main(String[] args) {
        System.out.println("... Pruebas de Vehiculo ...");
        
        Vehiculo vehiculo1 = new Vehiculo("Toyota", 120.5);
        
        vehiculo1.mostrarInfo();
        vehiculo1.mover();
        System.out.println("toString: " + vehiculo1.toString());
        
        System.out.println("\n... Pruebas de VehiculoDeportivo ...");
        
        VehiculoDeportivo deportivo1 = new VehiculoDeportivo("Ferrari", 300.0, true);
        
        deportivo1.mostrarInfo();
        deportivo1.mover();
        
        System.out.println("\n... Probando getters y setters ...");
        
        vehiculo1.setVelocidad(150.0);
        System.out.println("Nueva velocidad del vehículo: " + vehiculo1.getVelocidad() + " km/h");
        
        deportivo1.setTurbo(false);
        System.out.println("Turbo del vehículo deportivo: " + (deportivo1.isTurbo() ? "Activado" : "Desactivado"));
    }
}
