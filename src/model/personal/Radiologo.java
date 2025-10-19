package model.personal;

public class Radiologo extends TrabajadorMedico {
    private double tarifaPorEstudio;
    private int estudiosRealizadosMes;

    public Radiologo(String idEmpleado, String nombreCompleto, String departamento, int aniosExperiencia, double salarioBase, double tarifaPorEstudio) {
        super(idEmpleado, nombreCompleto, departamento, aniosExperiencia, salarioBase);
        this.tarifaPorEstudio = tarifaPorEstudio;
        this.estudiosRealizadosMes = 0; // Inicializar siempre en 0
    }

    public void registrarEstudio() {
        this.estudiosRealizadosMes++;
    }

    /**
     * Calcula el salario base más las comisiones por cada estudio realizado.
     * @return El salario total del mes.
     */
    @Override
    public double calcularSalario() {
        return salarioBase + (estudiosRealizadosMes * tarifaPorEstudio);
    }

    /**
     * Devuelve una representación en String del objeto Radiologo, incluyendo
     * la información base y la específica de la especialización.
     * @return String con los detalles del radiólogo.
     */
    @Override
    public String toString() {
        return String.format("Radiologo | %s, Tarifa/Estudio: $%.2f, Salario Total: $%.2f",
                super.toString(), tarifaPorEstudio, this.calcularSalario());
    }
}