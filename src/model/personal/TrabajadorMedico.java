package model.personal;

// Clase base abstracta para todos los trabajadores medicos.
public abstract class TrabajadorMedico {
    protected String idEmpleado;
    protected String nombreCompleto;
    protected String departamento;
    protected int aniosExperiencia;
    protected double salarioBase;

    public TrabajadorMedico(String idEmpleado, String nombreCompleto, String departamento, int aniosExperiencia, double salarioBase) {
        this.idEmpleado = idEmpleado;
        this.nombreCompleto = nombreCompleto;
        this.departamento = departamento;
        this.aniosExperiencia = aniosExperiencia;
        this.salarioBase = salarioBase;
    }

    public String getIdEmpleado() {
        return idEmpleado;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public String getDepartamento() {
        return departamento;
    }

    // Metodo abstracto que sera implementado por cada subclase.
    public abstract double calcularSalario();

    // Override de toString para mostrar informacion basica.
    @Override
    public String toString() {
        return String.format("ID: %s, Nombre: %s, Departamento: %s, Experiencia: %d años, Salario Base: $%.2f",
                idEmpleado, nombreCompleto, departamento, aniosExperiencia, salarioBase);
    }
}