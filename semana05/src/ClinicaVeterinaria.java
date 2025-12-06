package semana05;

import java.util.ArrayList;

public class ClinicaVeterinaria {
    private ArrayList<Mascota> mascotas;

    public ClinicaVeterinaria() {
        this.mascotas = new ArrayList<>();
    }

    public void agregarMascota(Mascota m) {
        mascotas.add(m);
        System.out.println("Mascota agregada: " + m.nombre + " (" + m.getClass().getSimpleName() + ")");
    }

    public void mostrarTodas() {
        for (Mascota m : mascotas) {
            m.mostrarInfo();
            System.out.println("Dosis base: " + m.calcularDosis(2.0));
            System.out.println("---");
        }
    }

    public Mascota buscarMascota(String nombre) {
        for (Mascota m : mascotas) {
            if (m.nombre.equalsIgnoreCase(nombre)) return m;
        }
        return null;
    }

    public ArrayList<Mascota> buscarMascotaPorTipo(String tipo) {
        ArrayList<Mascota> resultado = new ArrayList<>();
        for (Mascota m : mascotas) {
            if (m.tipo.equalsIgnoreCase(tipo)) resultado.add(m);
        }
        return resultado;
    }
}
