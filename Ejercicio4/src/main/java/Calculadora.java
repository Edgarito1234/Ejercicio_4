public class Calculadora implements Operacion {
    private double numero1;
    private double numero2;
    
    public Calculadora(double numero1, double numero2) {
        this.numero1 = numero1;
        this.numero2 = numero2;
    }
    
    public double getNumero1() {
        return numero1;
    }
    
    public double getNumero2() {
        return numero2;
    }
    
    public void setNumero1(double numero1) {
        this.numero1 = numero1;
    }
    
    public void setNumero2(double numero2) {
        this.numero2 = numero2;
    }
    
    @Override
    public double sumar() {
        return numero1 + numero2;
    }
    
    @Override
    public double restar() {
        return numero1 - numero2;
    }
    
    @Override
    public double dividir() {
        if (numero2 == 0) {
            System.out.println("Error: División por cero");
            return 0;
        }
        return numero1 / numero2;
    }
}
