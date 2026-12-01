package Model;

import java.time.LocalDate;

public class Cliente {
    private final String DNI;
    private final String Nombre;
    private String NumSocio;
    private String Direccion;
    private final LocalDate FechaNacimiento;
    private LocalDate FechaBaja;
    private Pelicula[] PeliculasAlquiladas;

    public Cliente(String DNI, String Nombre, String NumSocio, String Direccion, LocalDate FechaNacimiento) {
    this.DNI = DNI;
    this.Nombre = Nombre;
    this.NumSocio = NumSocio;
    this.Direccion = Direccion;
    this.FechaNacimiento = FechaNacimiento;
    this.FechaBaja = null;
    this.PeliculasAlquiladas = new Pelicula[100];
    }

    public String getNumSocio() {
        return NumSocio;
    }

    public String getDNI() {
        return DNI;
    }
}

