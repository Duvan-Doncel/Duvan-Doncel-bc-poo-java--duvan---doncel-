package semana04;

public class Dueño extends Persona {
    private int numeroMascotas;

    public Dueño(String nombre, String telefono, String direccion, int numeroMascotas) {
        super(nombre, telefono, direccion);
        this.numeroMascotas = numeroMascotas;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Número de mascotas: " + numeroMascotas);
    }

    public void agregarMascota() {
        numeroMascotas++;
    }
}
