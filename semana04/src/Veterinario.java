package semana04;

public class Veterinario extends Persona {
    private String especialidad;

    public Veterinario(String nombre, String telefono, String direccion, String especialidad) {
        super(nombre, telefono, direccion);
        this.especialidad = especialidad;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Especialidad: " + especialidad);
    }

    public void atenderMascota() {
        System.out.println(nombre + " está atendiendo a una mascota.");
    }
}

