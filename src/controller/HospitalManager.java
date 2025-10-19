package controller;

import model.CitaMedica;
import model.personal.TrabajadorMedico;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.stream.Collectors;

public class HospitalManager {
    private ArrayList<TrabajadorMedico> personalMedico;
    private ArrayList<CitaMedica> citasProgramadas;

    public HospitalManager() {
        this.personalMedico = new ArrayList<>();
        this.citasProgramadas = new ArrayList<>();
    }

    public void contratarPersonal(TrabajadorMedico trabajador) {
        personalMedico.add(trabajador);
    }

    public void programarCita(CitaMedica cita) {
        citasProgramadas.add(cita);
    }

    public CitaMedica buscarCitaPorId(String idCita) {
        for (CitaMedica cita : citasProgramadas) {
            if (cita.getIdCita().equalsIgnoreCase(idCita)) {
                return cita;
            }
        }
        return null;
    }

    public boolean verificarDisponibilidad(TrabajadorMedico medico, LocalDateTime nuevaFechaHora) {
        for (CitaMedica citaExistente : citasProgramadas) {
            if (citaExistente.getTrabajadorAsignado().equals(medico)) {
                if (nuevaFechaHora.isBefore(citaExistente.getFechaHora().plusHours(1)) && nuevaFechaHora.plusHours(1).isAfter(citaExistente.getFechaHora())) {
                    return false; // Hay conflicto
                }
            }
        }
        return true; // No hay conflictos
    }

    public String generarReportePersonal() {
        if (personalMedico.isEmpty()) {
            return "No hay personal contratado.";
        }
        StringBuilder sb = new StringBuilder("--- Reporte de Personal Medico ---\n");
        for (TrabajadorMedico trabajador : personalMedico) {
            sb.append(trabajador.toString()).append("\n");
        }
        return sb.toString();
    }

    public String generarReporteNominaPorDepartamento(String departamento) {
        ArrayList<TrabajadorMedico> personalDepartamento = personalMedico.stream()
                .filter(t -> t.getDepartamento().equalsIgnoreCase(departamento))
                .collect(Collectors.toCollection(ArrayList::new));

        if(personalDepartamento.isEmpty()){
            return "No se encontro personal en el departamento: " + departamento;
        }

        double nominaTotal = 0;
        StringBuilder sb = new StringBuilder(String.format("--- Reporte de Nomina para el Departamento de %s ---\n", departamento));
        
        for (TrabajadorMedico trabajador : personalDepartamento) {
            double salario = trabajador.calcularSalario();
            nominaTotal += salario;
            sb.append(String.format(" - %s (ID: %s): $%.2f\n", trabajador.getNombreCompleto(), trabajador.getIdEmpleado(), salario));
        }
        sb.append("---------------------------------------------------\n");
        sb.append(String.format("TOTAL NOMINA DEPARTAMENTO: $%.2f\n", nominaTotal));
        return sb.toString();
    }

    public ArrayList<TrabajadorMedico> getPersonalMedico() {
        return personalMedico;
    }

    public ArrayList<CitaMedica> getCitasProgramadas() {
        return citasProgramadas;
    }

    public ArrayList<CitaMedica> getTodasLasCitas() {
        return citasProgramadas;
    }
}