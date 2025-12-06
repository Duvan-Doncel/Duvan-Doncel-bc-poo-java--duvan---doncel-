package semana06;

import semana06.abstractas.MascotaAbstract;
import semana06.implementaciones.Perro;
import semana06.implementaciones.Gato;
import semana06.interfaces.Alimentable;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE VETERINARIA ===\n");

        MascotaAbstract[] mascotas = new MascotaAbstract[2];
        mascotas[0] = new Perro("Nala", 3);
        mascotas[1] = new Gato("Michi", 2);

        System.out.println("--- Sonidos de las mascotas ---");
        for (MascotaAbstract m : mascotas) {
            m.mostrarNombre();
            m.hacerSonido();
            System.out.println();
        }

        System.out.println("--- Alimentación ---");
        for (MascotaAbstract m : mascotas) {
            if (m instanceof Alimentable) {
                ((Alimentable) m).comer();
                ((Alimentable) m).beber();
            }
        }

        System.out.println("\n=== FIN DEL PROGRAMA ===");
    }
}
