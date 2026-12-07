package lumosdental;

public class Cita {

    private String fecha;
    private String hora;
    private String motivo;
    private String estado;

    private Paciente paciente;
    private Dentista dentista;
    private Servicio servicio;

    public Cita(String fecha, String hora, String motivo,
                Paciente paciente, Dentista dentista) {

        this.fecha = fecha;
        this.hora = hora;
        this.motivo = motivo;
        this.paciente = paciente;
        this.dentista = dentista;
        this.estado = "Confirmada";
    }

    public Cita(String fecha, String hora, String motivo,
                Paciente paciente, Dentista dentista, Servicio servicio) {

        this.fecha = fecha;
        this.hora = hora;
        this.motivo = motivo;
        this.paciente = paciente;
        this.dentista = dentista;
        this.servicio = servicio;
        this.estado = "Confirmada";
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getHora() {
        return hora;
    }

    public void setHora(String hora) {
        this.hora = hora;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public Dentista getDentista() {
        return dentista;
    }

    public Servicio getServicio() {
        return servicio;
    }

    public void setServicio(Servicio servicio) {
        this.servicio = servicio;
    }

    public String formatoAgenda() {
        String nombreServicio = (servicio != null) ? servicio.getNombre() : motivo;
        String precioTexto = (servicio != null)
                ? "$" + String.format("%.2f", servicio.getPrecio())
                : "No asignado";

        return "Fecha: " + fecha + "  |  Hora: " + hora + "  |  Estado: " + estado
                + "\nPaciente: " + paciente.getNombre()
                + " (Edad: " + paciente.getEdad()
                + ", Tel: " + paciente.getTelefono()
                + ", Correo: " + paciente.getCorreo() + ")"
                + "\nServicio: " + nombreServicio
                + "\nPrecio: " + precioTexto
                + "\nMedico: " + dentista.getNombre() + " (" + dentista.getEspecialidad() + ")"
                + "\nMotivo/Notas: " + motivo;
    }

    @Override
    public String toString() {
        String infoServicio = (servicio != null)
                ? servicio.getNombre() + " ($" + String.format("%.2f", servicio.getPrecio()) + ")"
                : "No especificado";

        return "PACIENTE\n"
                + paciente.getNombre()
                + "\n\nFECHA: " + fecha
                + "\nHORA: " + hora
                + "\nSERVICIO: " + infoServicio
                + "\nMOTIVO: " + motivo
                + "\nESTADO: " + estado
                + "\n\n" + dentista.toString();
    }
}
