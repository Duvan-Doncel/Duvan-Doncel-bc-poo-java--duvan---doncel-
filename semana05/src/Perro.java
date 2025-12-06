package semana05;

public class Perro extends Mascota {
    private boolean entrenado;

    public Perro(String nombre, int edad, double peso, boolean entrenado) {
        super(nombre, "Perro", edad, peso);
        this.entrenado = entrenado;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Perro: " + nombre + " | Edad: " + edad + " | Peso: " + peso + " | Entrenado: " + entrenado);
    }

    @Override
    public double calcularDosis(double factor) {
        double base = super.calcularDosis(factor);
        return entrenado ? base * 0.9 : base;
    }
}
