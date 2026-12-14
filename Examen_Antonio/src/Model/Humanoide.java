package Model;

import java.time.LocalDate;

public abstract class Humanoide {
    private String nombre;
    private LocalDate fechanacimiento;
    private String DEI;
    private String plantetaorigen;
    private String NIdentificacion;

    public Humanoide(String nombre, LocalDate fechanacimiento, String DEI, String plantetaorigen, String NIdentificacion) {
        this.nombre = nombre;
        this.fechanacimiento = fechanacimiento;
        this.DEI = DEI;
        this.plantetaorigen = plantetaorigen;
        this.NIdentificacion = NIdentificacion;
    }

    public String getDEI() {
        return DEI;
    }
}
