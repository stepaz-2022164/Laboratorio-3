package view;

import controller.HospitalManager;
import model.CitaMedica;
import model.personal.TrabajadorMedico;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Scanner;

public class HospitalView {
    private HospitalManager manager;
    private Scanner scanner;

    public HospitalView(HospitalManager manager) {
        this.manager = manager;
        this.scanner = new Scanner(System.in);
    }

    public void mostrarMenu() {
        int opcion = 0;
        while (opcion != 6) {
            System.out.println("\n===== Sistema de Gestion Hospitalaria =====");
            System.out.println("1. Ver Reporte de Personal");
            System.out.println("2. Ver Reporte de Nomina por Departamento");
            System.out.println("3. Ver Detalles de una Cita");
            System.out.println("4. Reagendar una Cita");
            System.out.println("5. Ver todas las Citas");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opcion: ");

            try {
                opcion = Integer.parseInt(scanner.nextLine());
                switch (opcion) {
                    case 1:
                        System.out.println(manager.generarReportePersonal());
                        break;
                    case 2:
                        gestionarReporteNomina();
                        break;
                    case 3:
                        verDetallesCita();
                        break;
                    case 4:
                        reagendarCita();
                        break;
                    case 5:
                        verTodasLasCitas();
                        break;
                    case 6:
                        System.out.println("Saliendo del sistema...");
                        break;
                    default:
                        System.out.println("Opcion no valida. Intente de nuevo.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Por favor ingrese un numero valido.");
            }
        }
    }

    private void gestionarReporteNomina() {
        System.out.print("Ingrese el nombre del departamento (e.g., Cardiologia, Cirugia, Radiologia): ");
        String depto = scanner.nextLine();
        System.out.println(manager.generarReporteNominaPorDepartamento(depto));
    }

    private void verDetallesCita() {
        System.out.print("Ingrese el ID de la cita (e.g., CITA001): ");
        String idCita = scanner.nextLine();
        CitaMedica cita = manager.buscarCitaPorId(idCita);
        if (cita != null) {
            System.out.println(cita.toString());
        } else {
            System.out.println("Cita no encontrada.");
        }
    }

    private void reagendarCita() {
        System.out.print("Ingrese el ID de la cita a reagendar: ");
        String idCita = scanner.nextLine();
        CitaMedica cita = manager.buscarCitaPorId(idCita);

        if (cita == null) {
            System.out.println("Cita no encontrada.");
            return;
        }

        System.out.print("Ingrese la nueva fecha y hora (formato YYYY-MM-DD HH:MM): ");
        String nuevaFechaStr = scanner.nextLine();

        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
            LocalDateTime nuevaFecha = LocalDateTime.parse(nuevaFechaStr, formatter);

            if (manager.verificarDisponibilidad(cita.getTrabajadorAsignado(), nuevaFecha)) {
                cita.reagendar(nuevaFecha);
                System.out.println("¡Cita reagendada con exito!");
                System.out.println(cita.toString());
            } else {
                System.out.println("Error: El medico no tiene disponibilidad en esa fecha y hora. Hay un conflicto.");
            }
        } catch (DateTimeParseException e) {
            System.out.println("Error: Formato de fecha invalido. Use YYYY-MM-DD HH:MM.");
        }
    }

    private void verTodasLasCitas() {
        ArrayList<CitaMedica> citas = manager.getTodasLasCitas();
        if (citas.isEmpty()) {
            System.out.println("No hay citas registradas.");
        } else {
            System.out.println("\n--- Todas las Citas ---");
            for (CitaMedica cita : citas) {
                System.out.println(cita.toString());
            }
            System.out.println("--------------------");
        }
    }
}