package semana05;

public class Main {
    public static void main(String[] args) {
        ClinicaVeterinaria clinica = new ClinicaVeterinaria();

        Perro p1 = new Perro("Firulais", 3, 12.5, true);
        Gato g1 = new Gato("Michi", 2, 5.0, false);

        clinica.agregarMascota(p1);
        clinica.agregarMascota(g1);

        clinica.mostrarTodas();

        System.out.println("\n=== Búsqueda por nombre ===");
        Mascota buscada = clinica.buscarMascota("Firulais");
        if (buscada != null) buscada.mostrarInfo();

        System.out.println("\n=== Búsqueda por tipo ===");
        for (Mascota m : clinica.buscarMascotaPorTipo("Gato")) {
            m.mostrarInfo();
        }
    }
}
