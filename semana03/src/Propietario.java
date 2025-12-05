public class Propietario {
    private String nombre;
    private String telefono;
    private String email;
    private String direccion;

    // Constructor completo
    public Propietario(String nombre, String telefono, String email, String direccion) {
        setNombre(nombre);
        setTelefono(telefono);
        setEmail(email);
        setDireccion(direccion);
    }

    // Constructor básico
    public Propietario(String nombre, String telefono) {
        this(nombre, telefono, "sinemail@example.com", "Sin dirección");
    }

    // Getters y setters con validaciones
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) {
        if(nombre != null && !nombre.isEmpty()) this.nombre = nombre;
        else throw new IllegalArgumentException("Nombre inválido");
    }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) {
        if(telefono != null && telefono.matches("\\d{10}")) this.telefono = telefono;
        else throw new IllegalArgumentException("Teléfono inválido");
    }

    public String getEmail() { return email; }
    public void setEmail(String email) {
        if(email != null && email.contains("@")) this.email = email;
        else throw new IllegalArgumentException("Email inválido");
    }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) {
        if(direccion != null && !direccion.isEmpty()) this.direccion = direccion;
        else this.direccion = "Sin dirección";
    }
}

