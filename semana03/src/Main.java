import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        // Crear propietarios
        Propietario p1 = new Propietario("Juan Pérez", "3123456789", "juan@mail.com", "Calle 123");
        Propietario p2 = new Propietario("Ana López", "3119876543");

        // Crear mascotas
        Mascota m1 = new Mascota("Firulais", "Perro", 3, 12.5, true);
        Mascota m2 = new Mascota("Michi", "Gato");

        // Crear citas
        Cita c1 = new Cita(m1, p1, LocalDate.of(2025, 12, 10), "Vacunación");
        Cita c2 = new Cita(m2, p2); // Usa constructor básico

        // Mostrar información básica
        System.out.println("Cita 1: " + c1.getMascota().getNombre() + " con " + c1.getPropietario().getNombre());
        System.out.println("Cita 2: " + c2.getMascota().getNombre() + " con " + c2.getPropietario().getNombre());
    }
}
