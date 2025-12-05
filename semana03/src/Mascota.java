public class Mascota {
    private String nombre;
    private String especie;
    private int edad;
    private double peso;
    private boolean vacunada;

    // Constructor completo
    public Mascota(String nombre, String especie, int edad, double peso, boolean vacunada) {
        setNombre(nombre);
        setEspecie(especie);
        setEdad(edad);
        setPeso(peso);
        setVacunada(vacunada);
    }

    // Constructor básico
    public Mascota(String nombre, String especie) {
        this(nombre, especie, 0, 1.0, false);
    }

    // Getters y Setters con validación
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) {
        if(nombre != null && !nombre.isEmpty()) this.nombre = nombre;
        else throw new IllegalArgumentException("Nombre inválido");
    }

    public String getEspecie() { return especie; }
    public void setEspecie(String especie) {
        if(especie != null && !especie.isEmpty()) this.especie = especie;
        else throw new IllegalArgumentException("Especie inválida");
    }

    public int getEdad() { return edad; }
    public void setEdad(int edad) {
        if(edad >= 0) this.edad = edad;
        else throw new IllegalArgumentException("Edad no puede ser negativa");
    }

    public double getPeso() { return peso; }
    public void setPeso(double peso) {
        if(peso > 0) this.peso = peso;
        else throw new IllegalArgumentException("Peso debe ser positivo");
    }

    public boolean isVacunada() { return vacunada; }
    public void setVacunada(boolean vacunada) { this.vacunada = vacunada; }
}
