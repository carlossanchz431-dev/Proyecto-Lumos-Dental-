package lumosdental;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class Consultorio {

    public static final String[] HORARIOS_ATENCION = {
        "09:00 - 10:00", // 1er cupo
        "10:00 - 11:00", // 2do cupo
        "11:00 - 12:00", // 3er cupo
        "12:00 - 13:00", // 4to cupo
        "13:00 - 14:00", // 5to cupo (antes de comida: 14:00 - 15:00)
        "15:00 - 16:00", // 6to cupo
        "16:00 - 17:00", // 7mo cupo
        "17:00 - 18:00", // 8vo cupo
        "18:00 - 19:00", // 9no cupo
        "19:00 - 20:00"  // 10mo cupo
    };

    private static final int LIMITE_PACIENTES_POR_DIA = HORARIOS_ATENCION.length;
    private static final String ARCHIVO_PACIENTES = "pacientes.txt";
    private static final String ARCHIVO_CITAS = "citas.txt";

    private ArrayList<Paciente> pacientes;
    private ArrayList<Cita> citas;
    private ArrayList<Dentista> dentistas;
    private ArrayList<Servicio> servicios;

    public Consultorio() {
        pacientes = new ArrayList<>();
        citas = new ArrayList<>();
        dentistas = new ArrayList<>();
        servicios = new ArrayList<>();
        cargarMedicosPrueba();
        cargarServiciosDentales();
        cargarPacientes();
        cargarCitas();
    }

    private void cargarMedicosPrueba() {
        dentistas.add(new Dentista("Dra. Valeria Mendez", "Ortodoncia", "09:00 - 15:00"));
        dentistas.add(new Dentista("Dr. Diego Morales", "Endodoncia", "11:00 - 17:00"));
        dentistas.add(new Dentista("Dra. Camila Herrera", "Odontologia General y Estetica", "10:00 - 18:00"));
    }

    private void cargarServiciosDentales() {
        servicios.add(new Servicio("Revision y diagnostico", "Evaluacion bucal y revision general", 350.00));
        servicios.add(new Servicio("Limpieza dental", "Profilaxis, limpieza profunda y pulido", 650.00));
        servicios.add(new Servicio("Resina dental", "Restauracion por caries o fractura", 900.00));
        servicios.add(new Servicio("Extraccion dental", "Extraccion con anestesia local", 1100.00));
        servicios.add(new Servicio("Blanqueamiento dental", "Aclaramiento dental en consultorio", 2200.00));
    }

    private String limpiar(String texto) {
        if (texto == null) {
            return "";
        }
        return texto.replace("|", "/").replace("\n", " ").trim();
    }

    public void guardarPacientes() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ARCHIVO_PACIENTES))) {
            for (Paciente p : pacientes) {
                String linea = limpiar(p.getNombre()) + "|"
                        + p.getEdad() + "|"
                        + limpiar(p.getTelefono()) + "|"
                        + limpiar(p.getCorreo());
                bw.write(linea);
                bw.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error al guardar pacientes en TXT: " + e.getMessage());
        }
    }

    public void cargarPacientes() {
        File archivo = new File(ARCHIVO_PACIENTES);
        if (!archivo.exists()) {
            return;
        }

        pacientes.clear();
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) {
                    continue;
                }
                String[] partes = linea.split("\\|", -1);
                if (partes.length >= 4) {
                    String nombre = partes[0].trim();
                    int edad = Integer.parseInt(partes[1].trim());
                    String telefono = partes[2].trim();
                    String correo = partes[3].trim();
                    pacientes.add(new Paciente(nombre, edad, telefono, correo));
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.err.println("Error al cargar pacientes desde TXT: " + e.getMessage());
        }
    }

    public void guardarCitas() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ARCHIVO_CITAS))) {
            for (Cita c : citas) {
                Paciente p = c.getPaciente();
                Dentista d = c.getDentista();
                Servicio s = c.getServicio();

                String nombrePac = (p != null) ? limpiar(p.getNombre()) : "";
                int edadPac = (p != null) ? p.getEdad() : 0;
                String telPac = (p != null) ? limpiar(p.getTelefono()) : "";
                String correoPac = (p != null) ? limpiar(p.getCorreo()) : "";

                String nombreDent = (d != null) ? limpiar(d.getNombre()) : "";
                String espDent = (d != null) ? limpiar(d.getEspecialidad()) : "";
                String horDent = (d != null) ? limpiar(d.getHorario()) : "";

                String nombreServ = (s != null) ? limpiar(s.getNombre()) : "Sin servicio";
                String descServ = (s != null) ? limpiar(s.getDescripcion()) : "";
                double precioServ = (s != null) ? s.getPrecio() : 0.0;

                String linea = limpiar(c.getFecha()) + "|"
                        + limpiar(c.getHora()) + "|"
                        + limpiar(c.getMotivo()) + "|"
                        + limpiar(c.getEstado()) + "|"
                        + nombrePac + "|" + edadPac + "|" + telPac + "|" + correoPac + "|"
                        + nombreDent + "|" + espDent + "|" + horDent + "|"
                        + nombreServ + "|" + descServ + "|" + precioServ;

                bw.write(linea);
                bw.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error al guardar citas en TXT: " + e.getMessage());
        }
    }

    public void cargarCitas() {
        File archivo = new File(ARCHIVO_CITAS);
        if (!archivo.exists()) {
            return;
        }

        citas.clear();
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) {
                    continue;
                }
                String[] partes = linea.split("\\|", -1);
                if (partes.length >= 14) {
                    String fecha = partes[0].trim();
                    String hora = partes[1].trim();
                    String motivo = partes[2].trim();
                    String estado = partes[3].trim();

                    String nombrePac = partes[4].trim();
                    int edadPac = Integer.parseInt(partes[5].trim());
                    String telPac = partes[6].trim();
                    String correoPac = partes[7].trim();

                    Paciente paciente = buscarPaciente(nombrePac);
                    if (paciente == null && !nombrePac.isEmpty()) {
                        paciente = new Paciente(nombrePac, edadPac, telPac, correoPac);
                    }

                    String nombreDent = partes[8].trim();
                    String espDent = partes[9].trim();
                    String horDent = partes[10].trim();
                    Dentista dentista = buscarDentista(nombreDent);
                    if (dentista == null && !nombreDent.isEmpty()) {
                        dentista = new Dentista(nombreDent, espDent, horDent);
                    }

                    String nombreServ = partes[11].trim();
                    String descServ = partes[12].trim();
                    double precioServ = Double.parseDouble(partes[13].trim());
                    Servicio servicio = buscarServicio(nombreServ);
                    if (servicio == null && !nombreServ.isEmpty() && !"Sin servicio".equalsIgnoreCase(nombreServ)) {
                        servicio = new Servicio(nombreServ, descServ, precioServ);
                    }

                    Cita cita = new Cita(fecha, hora, motivo, paciente, dentista, servicio);
                    cita.setEstado(estado.isEmpty() ? "Confirmada" : estado);
                    citas.add(cita);
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.err.println("Error al cargar citas desde TXT: " + e.getMessage());
        }
    }

    public void guardarTodo() {
        guardarPacientes();
        guardarCitas();
    }

    private Dentista buscarDentista(String nombre) {
        for (Dentista d : dentistas) {
            if (d.getNombre().equalsIgnoreCase(nombre)) {
                return d;
            }
        }
        return null;
    }

    private Servicio buscarServicio(String nombre) {
        for (Servicio s : servicios) {
            if (s.getNombre().equalsIgnoreCase(nombre)) {
                return s;
            }
        }
        return null;
    }

    // Devuelve el motivo si ya existe el paciente, o null si es nuevo
    public String motivoPacienteDuplicado(String nombre, String correo, String telefono) {
        String nombreLimpio = nombre.trim();
        String correoLimpio = correo.trim();
        String telefonoLimpio = telefono.trim();

        for (Paciente p : pacientes) {
            if (p.getNombre().equalsIgnoreCase(nombreLimpio)) {
                return "Ya existe un paciente registrado con el nombre: " + p.getNombre();
            }
            if (p.getCorreo().equalsIgnoreCase(correoLimpio)) {
                return "Ya existe un paciente registrado con el correo: " + p.getCorreo();
            }
            if (p.getTelefono().trim().equals(telefonoLimpio)) {
                return "Ya existe un paciente registrado con el telefono: " + p.getTelefono();
            }
        }
        return null;
    }

    public boolean pacienteYaRegistrado(String nombre, String correo, String telefono) {
        return motivoPacienteDuplicado(nombre, correo, telefono) != null;
    }

    public void registrarPaciente(Paciente paciente) {
        pacientes.add(paciente);
        guardarPacientes();
    }

    public int getCantidadClientes() {
        return pacientes.size();
    }

    public int getLimitePacientesPorDia() {
        return LIMITE_PACIENTES_POR_DIA;
    }

    // Cuenta citas no canceladas en una fecha especifica
    public int contarCitasEnFecha(String fecha) {
        if (fecha == null) {
            return 0;
        }
        String fechaBuscada = fecha.trim();
        int total = 0;
        for (Cita c : citas) {
            boolean mismaFecha = c.getFecha() != null
                    && c.getFecha().trim().equalsIgnoreCase(fechaBuscada);
            boolean activa = !"Cancelada".equalsIgnoreCase(c.getEstado());
            if (mismaFecha && activa) {
                total++;
            }
        }
        return total;
    }

    public boolean agendaLlenaEnFecha(String fecha) {
        return contarCitasEnFecha(fecha) >= LIMITE_PACIENTES_POR_DIA;
    }

    public boolean horarioOcupadoEnFecha(String fecha, String horario) {
        if (fecha == null || horario == null) {
            return false;
        }
        String fechaBuscada = fecha.trim();
        String horarioBuscado = horario.trim();

        for (Cita c : citas) {
            boolean mismaFecha = c.getFecha() != null
                    && c.getFecha().trim().equalsIgnoreCase(fechaBuscada);
            boolean mismoHorario = c.getHora() != null
                    && c.getHora().trim().equalsIgnoreCase(horarioBuscado);
            boolean activa = !"Cancelada".equalsIgnoreCase(c.getEstado());

            if (mismaFecha && mismoHorario && activa) {
                return true;
            }
        }
        return false;
    }

    public String[] getHorariosDisponibles(String fecha) {
        ArrayList<String> disponibles = new ArrayList<>();
        for (String h : HORARIOS_ATENCION) {
            if (!horarioOcupadoEnFecha(fecha, h)) {
                disponibles.add(h);
            }
        }
        return disponibles.toArray(new String[0]);
    }

    public void registrarCita(Cita cita) {
        citas.add(cita);
        guardarCitas();
    }

    public ArrayList<Paciente> getPacientes() {
        return pacientes;
    }

    public ArrayList<Cita> getCitas() {
        return citas;
    }

    public ArrayList<Dentista> getDentistas() {
        return dentistas;
    }

    public ArrayList<Servicio> getServicios() {
        return servicios;
    }

    public Paciente buscarPaciente(String nombre) {
        for (Paciente paciente : pacientes) {
            if (paciente.getNombre().equalsIgnoreCase(nombre)) {
                return paciente;
            }
        }
        return null;
    }

    public Cita buscarCita(int numero) {
        if (numero >= 0 && numero < citas.size()) {
            return citas.get(numero);
        }
        return null;
    }

    public void modificarCita(int numero, String fecha, String hora, String motivo) {
        Cita cita = buscarCita(numero);
        if (cita != null) {
            cita.setFecha(fecha);
            cita.setHora(hora);
            cita.setMotivo(motivo);
            guardarCitas();
        }
    }

    public void cancelarCita(int numero) {
        Cita cita = buscarCita(numero);
        if (cita != null) {
            cita.setEstado("Cancelada");
            guardarCitas();
        }
    }
}
