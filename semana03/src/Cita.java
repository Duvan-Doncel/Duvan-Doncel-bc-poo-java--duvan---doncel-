import java.time.LocalDate;

public class Cita {
    private Mascota mascota;
    private Propietario propietario;
    private LocalDate fecha;
    private String motivo;

    // Constructor completo
    public Cita(Mascota mascota, Propietario propietario, LocalDate fecha, String motivo) {
        setMascota(mascota);
        setPropietario(propietario);
        setFecha(fecha);
        setMotivo(motivo);
    }

    // Constructor básico
    public Cita(Mascota mascota, Propietario propietario) {
        this(mascota, propietario, LocalDate.now(), "Consulta general");
    }

    // Getters y Setters
    public Mascota getMascota() { return mascota; }
    public void setMascota(Mascota mascota) {
        if(mascota != null) this.mascota = mascota;
        else throw new IllegalArgumentException("Mascota inválida");
    }

    public Propietario getPropietario() { return propietario; }
    public void setPropietario(Propietario propietario) {
        if(propietario != null) this.propietario = propietario;
        else throw new IllegalArgumentException("Propietario inválido");
    }

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) {
        if(fecha != null) this.fecha = fecha;
        else throw new IllegalArgumentException("Fecha inválida");
    }

    public String getMotivo() { return motivo; }
    public void setMotivo(String motivo) {
        if(motivo != null && !motivo.isEmpty()) this.motivo = motivo;
        else this.motivo = "Consulta general";
    }
}
