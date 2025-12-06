package semana05;

public class Mascota {
    protected String nombre;
    protected String tipo;
    protected int edad;
    protected double peso;

    public Mascota(String nombre, String tipo, int edad, double peso) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.edad = edad;
        this.peso = peso;
    }

    public void mostrarInfo() {
        System.out.println("Mascota: " + nombre + " | Tipo: " + tipo + " | Edad: " + edad + " | Peso: " + peso);
    }

    public double calcularDosis(double factor) {
        return peso * factor;
    }

    public double calcularDosis(double factor, double extra) {
        return (peso * factor) + extra;
    }
}
