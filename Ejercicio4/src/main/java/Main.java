public class Main {
    public static void main(String[] args) {
        Calculadora calc1 = new Calculadora(10.0, 5.0);
        Calculadora calc2 = new Calculadora(15.0, 3.0);
        Calculadora calc3 = new Calculadora(8.0, 0.0);
        
        Calculadora[] calculadoras = {calc1, calc2, calc3};
        
        for (int i = 0; i < calculadoras.length; i++) {
            Calculadora calc = calculadoras[i];
            
            System.out.println("\n... Calculadora " + (i + 1) + " ...");
            System.out.println("Números: " + calc.getNumero1() + " y " + calc.getNumero2());
            
            double suma = calc.sumar();
            double resta = calc.restar();
            double division = calc.dividir();
            
            System.out.println("Suma: " + suma);
            System.out.println("Resta: " + resta);
            System.out.println("División: " + division);
            
            if (division < 1 && calc.getNumero2() != 0) {
                System.out.println("División menor que 1");
            }
        }
    }
}
