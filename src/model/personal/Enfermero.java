package model.personal;

import model.enums.Turno;

public class Enfermero extends TrabajadorMedico {
    private Turno tipoTurno;
    private String nivelCertificacion;
    private double bonificacionNocturna;

    public Enfermero(String idEmpleado, String nombreCompleto, String departamento, int aniosExperiencia, double salarioBase, Turno tipoTurno, String nivelCertificacion, double bonificacionNocturna) {
        super(idEmpleado, nombreCompleto, departamento, aniosExperiencia, salarioBase);
        this.tipoTurno = tipoTurno;
        this.nivelCertificacion = nivelCertificacion;
        this.bonificacionNocturna = bonificacionNocturna;
    }

    @Override
    public double calcularSalario() {
        double salarioFinal = salarioBase;
        if (tipoTurno == Turno.NOCTURNO) {
            salarioFinal += bonificacionNocturna;
        }
        return salarioFinal;
    }

    @Override
    public String toString() {
        return String.format("Enfermero/a | %s, Turno: %s, Salario Total: $%.2f",
                super.toString(), tipoTurno.toString(), this.calcularSalario());
    }
}