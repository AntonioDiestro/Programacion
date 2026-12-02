import Model.Genero;
import Model.Pelicula;
import Model.Cliente;

import java.time.LocalDate;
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

    public int getClientesactuales() {
        return clientesactuales;
    }

    /*--------------Peliculas------------------------*/
    public void VerPelis(){
        for (int i = 0; i < PeliculasRegistradas.length; i++) {
            IO.print(this.PeliculasRegistradas[i]);
        }
    }

    public void RegistrarPeli(String titulo, Genero genero) {
        int Id = this.peliculasactuales;
        this.PeliculasRegistradas[peliculasactuales] = new Pelicula(Id, titulo, genero);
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
                        if (this.ClientesRegistrados[e].getNumSocio().equals(NumSocio)){
                            int Id = this.PeliculasRegistradas[i].getId();
                            Genero genero = this.PeliculasRegistradas[i].getGenero();
                            this.ClientesRegistrados[e].Alquiler(Id ,titulo, genero);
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
                IO.print("Pelicula devuelta");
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

    /*-----------------------------------Clientes-------------------------------------*/

    public void CrearCliente(String DNI, String Nombre, String Direccion, LocalDate FechaNacimiento) {
        for (int i = 0; i < ClientesRegistrados.length; i++)
            if (this.ClientesRegistrados[i] != null && this.ClientesRegistrados[i].getDNI().equals(DNI)) {
                IO.println("El cliente ya esta registrado");
                return;
            }
        String NumSocio = "S"+this.clientesactuales;
        this.ClientesRegistrados[clientesactuales] = new Cliente(DNI, Nombre, NumSocio, Direccion, FechaNacimiento);
    }

    public void BajaCliente(String DNI) {
        for (int i = 0; i < this.ClientesRegistrados.length; i++) {
            if (this.ClientesRegistrados[i].getDNI().equals(DNI)){
                this.ClientesRegistrados[i] = null;
                this.clientesactuales--;
            }else{
                IO.print("El cliente no esta registrado");
            }
        }
    }


}

