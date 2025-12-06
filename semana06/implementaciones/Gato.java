package semana06.implementaciones;
import semana06.abstractas.MascotaAbstract;

public class Perro extends MascotaAbstract {
    public Perro(String nombre, int edad) {
        super(nombre, edad);
    }

    @Override
    public void hacerSonido() {
        System.out.println("Guau!");
    }
}

public class Gato extends MascotaAbstract {
    public Gato(String nombre, int edad) {
        super(nombre, edad);
    }

    @Override
    public void hacerSonido() {
        System.out.println("Miau!");
    }
}
