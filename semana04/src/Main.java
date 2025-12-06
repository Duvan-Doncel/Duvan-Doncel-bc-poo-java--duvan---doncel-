package semana04;

public class Main {
    public static void main(String[] args) {
        Persona[] personas = new Persona[3];

        personas[0] = new Dueño("Carlos López", "310555789", "Engativá, Bogotá", 2);
        personas[1] = new Veterinario("Dra. Ana Ramírez", "312444555", "Usaquén, Bogotá", "Cirugía");
        personas[2] = new Dueño("Luisa Martínez", "319888777", "Suba, Bogotá", 1);

        for (Persona p : personas) {
            p.mostrarInfo();
            System.out.println(p.saludar());
            System.out.println("---");
        }
    }
}

