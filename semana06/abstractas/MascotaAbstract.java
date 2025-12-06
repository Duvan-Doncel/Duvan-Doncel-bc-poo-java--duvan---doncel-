package semana06.abstractas;

public class MascotaAbstract {
    protected String nombre;
    protected int edad;

    public MascotaAbstract(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public void mostrarNombre() {
        System.out.println("Nombre: " + nombre);
    }

    public abstract void hacerSonido();  // Método abstracto
}
    
}
