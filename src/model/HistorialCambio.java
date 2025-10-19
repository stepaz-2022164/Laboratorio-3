package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class HistorialCambio {
    private LocalDateTime fechaCambio;
    private String descripcion;

    public HistorialCambio(String descripcion) {
        this.fechaCambio = LocalDateTime.now();
        this.descripcion = descripcion;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        return String.format("[%s] - %s", fechaCambio.format(formatter), descripcion);
    }
}