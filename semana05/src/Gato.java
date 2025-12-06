package semana05;

public class Gato extends Mascota {
    private boolean castrado;

    public Gato(String nombre, int edad, double peso, boolean castrado) {
        super(nombre, "Gato", edad, peso);
        this.castrado = castrado;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Gato: " + nombre + " | Edad: " + edad + " | Peso: " + peso + " | Castrado: " + castrado);
    }

    @Override
    public double calcularDosis(double factor) {
        double base = super.calcularDosis(factor);
        return castrado ? base * 0.95 : base;
    }
}
