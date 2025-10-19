package model.personal;

import java.util.ArrayList;

public class Cirujano extends TrabajadorMedico {
    private ArrayList<String> tiposOperaciones;
    private double bonoPorRiesgo;
    private double tarifaPorHora;
    private int horasCirugiaMes;

    public Cirujano(String idEmpleado, String nombreCompleto, String departamento, int aniosExperiencia, double salarioBase, double bonoPorRiesgo, double tarifaPorHora) {
        super(idEmpleado, nombreCompleto, departamento, aniosExperiencia, salarioBase);
        this.bonoPorRiesgo = bonoPorRiesgo;
        this.tarifaPorHora = tarifaPorHora;
        this.tiposOperaciones = new ArrayList<>();
        this.horasCirugiaMes = 0;
    }

    public void agregarHorasCirugia(int horas) {
        this.horasCirugiaMes += horas;
    }

    @Override
    public double calcularSalario() {
        return salarioBase + (horasCirugiaMes * tarifaPorHora) + bonoPorRiesgo;
    }

    @Override
    public String toString() {
        return String.format("Cirujano | %s, Bono Riesgo: $%.2f, Salario Total: $%.2f",
                super.toString(), bonoPorRiesgo, this.calcularSalario());
    }
}