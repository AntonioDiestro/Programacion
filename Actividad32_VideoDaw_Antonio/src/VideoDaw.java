import Model.Genero;
import Model.Pelicula;
import Model.Cliente;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.util.Arrays;
import java.util.Scanner;

public class VideoDaw {
    private String CIF;
    private String Direccion;
    private LocalDate FechaAlta;
    private Pelicula[] PeliculasRegistradas;
    private Cliente[] ClientesRegistrados;
    private int peliculasactuales;
    private int clientesactuales;

    public VideoDaw(String CIF, String Direccion) {
        this.CIF = CIF;
        this.Direccion = Direccion;
        this.FechaAlta = LocalDate.now();
        this.PeliculasRegistradas = new Pelicula[100];
        this.ClientesRegistrados = new Cliente[100];
        this.peliculasactuales = 0;
        this.clientesactuales = 0;
    }

    public String infoVideoClub(String CIF) {
        StringBuilder sb = new StringBuilder();
        sb.append("CIF: " + this.CIF + "\n");
        sb.append("Direccion: " + this.Direccion + "\n");
        sb.append("Fecha Alta: " + this.FechaAlta + "\n");
        sb.append("Peliculas: " + this.peliculasactuales + "\n");
        sb.append("Clientes: " + this.clientesactuales + "\n");
        return sb.toString();
    }



    public int getClientesactuales() {
        return clientesactuales;
    }

    public String getCIF() {
        return CIF;
    }




    /*--------------Peliculas------------------------*/
    public void VerPelis(){
        for (int i = 0; i < PeliculasRegistradas.length; i++) {
            IO.print(this.PeliculasRegistradas[i]);
        }
    }

    public void RegistrarPeli(String titulo, Genero genero) {
        int Id = this.peliculasactuales;
        this.PeliculasRegistradas[peliculasactuales] = new Pelicula (Id, titulo, genero, null);
        peliculasactuales++;
        IO.print("Pelicula añadida con exito");
    }

    public void AlquilarPeli(String titulo, String NumSocio) {
        for (int i = 0; i < PeliculasRegistradas.length; i++) {
            if (this.PeliculasRegistradas[i] != null) {
                if (this.PeliculasRegistradas[i].getTitulo().equalsIgnoreCase(titulo) && !this.PeliculasRegistradas[i].getIsIsAlquilada()) {
                    this.PeliculasRegistradas[i].setIsAlquilada(true);
                    IO.print("Pelicula Alquilada");
                    for (int e = 0; e < ClientesRegistrados.length; e++) {
                        if (this.ClientesRegistrados[e] != null && this.ClientesRegistrados[e].getNumSocio().equals(NumSocio) ){
                            int Id = this.PeliculasRegistradas[i].getId();
                            titulo = this.PeliculasRegistradas[i].getTitulo();
                            Genero genero = this.PeliculasRegistradas[i].getGenero();
                            LocalDateTime fechaalquiler = LocalDateTime.now();
                            this.ClientesRegistrados[e].Alquiler(Id ,titulo, genero, fechaalquiler);
                        }
                    }
                }else if (this.PeliculasRegistradas[i].getTitulo().equalsIgnoreCase(titulo) && this.PeliculasRegistradas[i].getIsIsAlquilada()){
                    IO.println("La pelicula ya esta alquilada");
                }else {
                    IO.println("La pelicula no existe");
                }
            }
        }
    }

    public void DevolverPeli(String titulo) {
        for (int i = 0; i < PeliculasRegistradas.length; i++) {
            if (this.PeliculasRegistradas[i].getTitulo().equalsIgnoreCase(titulo)&& this.PeliculasRegistradas[i].getIsIsAlquilada()){
                this.PeliculasRegistradas[i].setIsAlquilada(false);
                Duration TiempoAlquiler = Duration.between(this.PeliculasRegistradas[i].getFechaalquiler(), LocalDateTime.now());
                int horas = TiempoAlquiler.toHoursPart();
                if (horas < 48){
                    IO.println("Tiempo excedido");
                    IO.print("Pelicula devuelta");
                }else{
                    IO.print("Pelicula devuelta");
                }
            }else{
                IO.println("La pelicula no esta alquilada");
            }
        }
    }

    public void BajaPeli(String titulo) {
        for (int i = 0; i < this.PeliculasRegistradas.length; i++) {
            if (this.PeliculasRegistradas[i].getTitulo().equalsIgnoreCase(titulo) && this.PeliculasRegistradas[i] != null ){
                this.PeliculasRegistradas[i] = null;
                peliculasactuales--;
            }else{
                IO.print("No se encuentra la pelicula");
            }
        }
    }

    public String InfoPeli(String titulo) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < this.PeliculasRegistradas.length; i++) {
            if (this.PeliculasRegistradas[i].getTitulo().equalsIgnoreCase(titulo) && this.PeliculasRegistradas[i] != null) {
                sb.append(this.PeliculasRegistradas[i].infoPeli(titulo)).append("\n");
                return sb.toString();
            }
        }
        return sb.toString();
    }

    public String InfoCliente(String NumSocio) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < this.ClientesRegistrados.length; i++) {
            if (this.ClientesRegistrados[i] != null && this.ClientesRegistrados[i].getNumSocio().equalsIgnoreCase(NumSocio)) {
                sb.append(this.ClientesRegistrados[i].infoCliente(NumSocio)).append("\n");
                return sb.toString();
            }
        }
        return sb.toString();
    }

    /*-----------------------------------Clientes-------------------------------------*/

    public void VerClientes(){
        for (int i = 0; i < ClientesRegistrados.length; i++) {
            IO.print(this.ClientesRegistrados[i]);
        }
    }

    public void CrearCliente(String DNI, String Nombre, String Direccion, LocalDate FechaNacimiento) {
        for (int i = 0; i < ClientesRegistrados.length; i++) {
            if (this.ClientesRegistrados[i] != null && this.ClientesRegistrados[i].getDNI().equals(DNI)) {
                IO.println("El cliente ya esta registrado");
                return;
            }
            int edad = Period.between(FechaNacimiento, LocalDate.now()).getYears();
            if (edad < 18) {
                IO.print("Debe de ser mayor de edad para registrarse \n");
                return;
            }
            String NumSocio = "S" + this.clientesactuales;
            clientesactuales++;
            this.ClientesRegistrados[clientesactuales] = new Cliente(DNI, Nombre, NumSocio, Direccion, FechaNacimiento);
        }
    }

    public void BajaCliente(String NumSocio) {
        for (int i = 0; i < this.ClientesRegistrados.length; i++) {
            if (this.ClientesRegistrados[i] != null && this.ClientesRegistrados[i].getNumSocio().equals(NumSocio)){
                this.ClientesRegistrados[i] = null;
                this.clientesactuales--;
                IO.print("Cliente eliminado");
                return;
            }
        }
    }


}

