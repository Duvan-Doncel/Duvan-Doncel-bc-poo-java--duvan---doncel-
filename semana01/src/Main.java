public class Main {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA VETERINARIA - SEMANA 1 ===\n");

        // Crear dueños
        Dueño dueño1 = new Dueño("Carlos Pérez", "321654987", "Calle 123 #45-67");
        Dueño dueño2 = new Dueño("Ana Gómez", "312987654", "Carrera 45 #12-34");

        // Crear mascotas
        Mascota mascota1 = new Mascota("Firulais", "Perro", 3, 12.5, true, dueño1);
        Mascota mascota2 = new Mascota("Michi", "Gato", 2, 4.0, false, dueño2);
        Mascota mascota3 = new Mascota("Luna", "Perro", 5, 18.0, true, dueño1);

        // Mostrar información de dueños
        System.out.println("--- DUEÑOS ---");
        dueño1.mostrarInformación();
        System.out.println();
        dueño2.mostrarInformación();

        // Mostrar información de mascotas
        System.out.println("\n--- MASCOTAS ---");
        mascota1.mostrarInformacion();
        System.out.println("Dosis medicamento: " + mascota1.calcularDosisMedicamento() + " mg\n");

        mascota2.mostrarInformacion();
        System.out.println("Dosis medicamento: " + mascota2.calcularDosisMedicamento() + " mg\n");

        mascota3.mostrarInformacion();
        System.out.println("Dosis medicamento: " + mascota3.calcularDosisMedicamento() + " mg\n");

        // Verificar clientes frecuentes
        System.out.println("--- CLIENTES FRECUENTES ---");
        System.out.println(dueño1.getNombre() + " frecuente? " + (dueño1.esClienteFrecuente() ? "Sí" : "No"));
        System.out.println(dueño2.getNombre() + " frecuente? " + (dueño2.esClienteFrecuente() ? "Sí" : "No"));
    }
}
