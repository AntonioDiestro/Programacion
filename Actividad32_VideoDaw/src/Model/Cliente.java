package Model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;

import static java.time.Period.between;

public class Cliente {
    private final String DNI;
    private final String Nombre;
    private String NumSocio;
    private String Direccion;
    private final LocalDate FechaNacimiento;
    private LocalDate FechaBaja;
    private Pelicula[] PeliculasAlquiladas;
    private int Contadorpelis;

    public Cliente(String DNI, String Nombre, String NumSocio, String Direccion, LocalDate FechaNacimiento) {
        this.DNI = DNI;
        this.Nombre = Nombre;
        this.NumSocio = NumSocio;
        this.Direccion = Direccion;
        this.FechaNacimiento = FechaNacimiento;
        this.FechaBaja = null;
        this.PeliculasAlquiladas = new Pelicula[100];
        this.Contadorpelis = 0;
    }

    public String getNumSocio() {
        return NumSocio;
    }

    public String getDNI() {
        return DNI;
    }



    public void Alquiler( int Id, String titulo, Genero genero, LocalDateTime fechaalquiler){
        fechaalquiler = LocalDateTime.now();
        this.PeliculasAlquiladas[Contadorpelis] = new Pelicula(Id, titulo, genero, fechaalquiler);
    }

}