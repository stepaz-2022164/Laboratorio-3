import controller.HospitalManager;
import model.CitaMedica;
import model.enums.Turno;
import model.personal.*;
import view.HospitalView;

import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        // 1. Crear instancia del controlador
        HospitalManager manager = new HospitalManager();

        // 2. Cargar datos de prueba (simulando contratacion masiva y agenda saturada)
        cargarDatosDePrueba(manager);

        // 3. Crear y mostrar la vista
        HospitalView view = new HospitalView(manager);
        view.mostrarMenu();
    }

    // Metodo para simular la contratacion de personal y la creacion de citas.
    private static void cargarDatosDePrueba(HospitalManager manager) {
        // Doctores
        DoctorGeneral doc1 = new DoctorGeneral("DOC001", "Dra. Ana Perez", "Cardiologia", 10, 5000, "Cardiologia Clinica", 50);
        doc1.registrarConsulta(); // Simular consultas
        doc1.registrarConsulta();
        DoctorGeneral doc2 = new DoctorGeneral("DOC002", "Dr. Luis Garcia", "Medicina General", 5, 4500, "Atencion Primaria", 45);

        // Cirujanos
        Cirujano cir1 = new Cirujano("CIR001", "Dr. Carlos Martinez", "Cirugia", 15, 8000, 1500, 250);
        cir1.agregarHorasCirugia(8); // Simular horas de cirugia

        // Enfermeros
        Enfermero enf1 = new Enfermero("ENF001", "Lic. Maria Rodriguez", "Cardiologia", 8, 3000, Turno.DIURNO, "Nivel 3", 500);
        Enfermero enf2 = new Enfermero("ENF002", "Lic. Juan Gomez", "Cirugia", 6, 3200, Turno.NOCTURNO, "Nivel 2", 600);

        // Radiologo
        Radiologo rad1 = new Radiologo("RAD001", "Tec. Sofia Lopez", "Radiologia", 7, 4000, 75);
        rad1.registrarEstudio(); // Simular estudios
        rad1.registrarEstudio();

        manager.contratarPersonal(doc1);
        manager.contratarPersonal(doc2);
        manager.contratarPersonal(cir1);
        manager.contratarPersonal(enf1);
        manager.contratarPersonal(enf2);
        manager.contratarPersonal(rad1);

        // Citas
        manager.programarCita(new CitaMedica("CITA001", "Paciente A", doc1, LocalDateTime.of(2025, 10, 20, 10, 0)));
        manager.programarCita(new CitaMedica("CITA002", "Paciente B", doc1, LocalDateTime.of(2025, 10, 20, 11, 0)));
        manager.programarCita(new CitaMedica("CITA003", "Paciente C", cir1, LocalDateTime.of(2025, 10, 21, 9, 0)));
    }
}