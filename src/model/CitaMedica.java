package model;

import model.enums.EstadoCita;
import model.personal.TrabajadorMedico;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class CitaMedica {
    private String idCita;
    private String nombrePaciente;
    private TrabajadorMedico trabajadorAsignado;
    private LocalDateTime fechaHora;
    private EstadoCita estado;
    private ArrayList<HistorialCambio> historialCambios;

    public CitaMedica(String idCita, String nombrePaciente, TrabajadorMedico trabajadorAsignado, LocalDateTime fechaHora) {
        this.idCita = idCita;
        this.nombrePaciente = nombrePaciente;
        this.trabajadorAsignado = trabajadorAsignado;
        this.fechaHora = fechaHora;
        this.estado = EstadoCita.PROGRAMADA;
        this.historialCambios = new ArrayList<>();
        this.historialCambios.add(new HistorialCambio("Cita creada y programada."));
    }

    public String getIdCita() {
        return idCita;
    }

    public TrabajadorMedico getTrabajadorAsignado() {
        return trabajadorAsignado;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public void reagendar(LocalDateTime nuevaFechaHora) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        String descripcion = String.format("Reagendada de %s a %s", this.fechaHora.format(formatter), nuevaFechaHora.format(formatter));
        this.fechaHora = nuevaFechaHora;
        this.estado = EstadoCita.REAGENDADA;
        this.historialCambios.add(new HistorialCambio(descripcion));
    }

    public void cancelar() {
        this.estado = EstadoCita.CANCELADA;
        this.historialCambios.add(new HistorialCambio("Cita cancelada."));
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("ID Cita: %s | Estado: %s\n", idCita, estado));
        sb.append(String.format("  - Paciente: %s\n", nombrePaciente));
        sb.append(String.format("  - Medico Asignado: %s (ID: %s)\n", trabajadorAsignado.getNombreCompleto(), trabajadorAsignado.getIdEmpleado()));
        sb.append(String.format("  - Fecha y Hora: %s\n", fechaHora.format(formatter)));
        sb.append("  - Historial de Cambios:\n");
        for (HistorialCambio cambio : historialCambios) {
            sb.append(String.format("    * %s\n", cambio.toString()));
        }
        return sb.toString();
    }
}