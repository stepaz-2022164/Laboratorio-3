package model.personal;

public class DoctorGeneral extends TrabajadorMedico {
    private String especializacion;
    private double tarifaConsulta;
    private int consultasDelMes;

    public DoctorGeneral(String idEmpleado, String nombreCompleto, String departamento, int aniosExperiencia, double salarioBase, String especializacion, double tarifaConsulta) {
        super(idEmpleado, nombreCompleto, departamento, aniosExperiencia, salarioBase);
        this.especializacion = especializacion;
        this.tarifaConsulta = tarifaConsulta;
        this.consultasDelMes = 0; // Se inicializa en 0
    }

    public void registrarConsulta() {
        this.consultasDelMes++;
    }

    @Override
    public double calcularSalario() {
        return salarioBase + (consultasDelMes * tarifaConsulta);
    }

    @Override
    public String toString() {
        return String.format("Doctor General | %s, Especialización: %s, Salario Total: $%.2f",
                super.toString(), especializacion, this.calcularSalario());
    }
}