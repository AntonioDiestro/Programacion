import Model.Cliente;
import Model.Genero;
import Model.Pelicula;

import java.time.LocalDate;
import java.util.Scanner;


public class VideoDaw {
    private String CIF;
    private String Direccion;
    private LocalDate FechaAlta;
    public static Pelicula[] PeliculasRegistradas;
    public static Cliente[] ClientesRegistrados;

    public VideoDaw(String CIF, String Direccion) {
        this.CIF = CIF;
        this.Direccion = Direccion;
        this.FechaAlta = LocalDate.now();
        this.PeliculasRegistradas = new Pelicula[100];
        this.ClientesRegistrados = new Cliente[100];
    }

    static int contadorpelis = 0;
    static int contadorclientes = 0;

    public static void RegistrarPeli() {
        Scanner sc = new Scanner(System.in);
        IO.println("Introduce el ID");
        int Id = sc.nextInt();
        sc = new Scanner(System.in);
        IO.println("Introduce el titulo");
        String titulo = sc.nextLine();
        titulo = titulo.toUpperCase();
        IO.println("Introduce el Genero (Terror, Aventura");
        String generoTexto = sc.nextLine();
        Genero Genero = Model.Genero.valueOf(generoTexto.toUpperCase());
        VideoDaw.PeliculasRegistradas[VideoDaw.contadorpelis] = new Pelicula(Id, titulo, Genero);
    }

    public static void CrearCliente() {
        Scanner sc = new Scanner(System.in);
        IO.println("Introduce el DNI");
        String DNI = sc.nextLine();
        sc = new Scanner(System.in);
        IO.println("Introduce el Nombre y apellidos");
        String Nombre = sc.nextLine();
        sc = new Scanner(System.in);
        IO.println("Introduce el Numero de socio");
        String NumSocio = sc.nextLine();
        sc = new Scanner(System.in);
        IO.println("Introduce la Direccion");
        String Direccion = sc.nextLine();
        sc = new Scanner(System.in);
        IO.println("Introduce la fecha de nacimiento");
        LocalDate FechaNacimiento = LocalDate.parse(sc.nextLine());
        VideoDaw.ClientesRegistrados[VideoDaw.contadorclientes] = new Cliente(DNI, Nombre, NumSocio, Direccion, FechaNacimiento);
    }

    public static void AlquilarPeli() {
        Scanner sc = new Scanner(System.in);
        IO.println("Introduce el Numero de socio");
        String NumSocio = sc.nextLine();
        IO.println("Introduce el ID de la pelicula");
        int IdPeli = sc.nextInt();
        for (int i = 0; i < VideoDaw.PeliculasRegistradas.length; i++) {
            if (VideoDaw.PeliculasRegistradas[i].getId() == IdPeli && VideoDaw.PeliculasRegistradas[i].getIsIsAlquilada() == false){
                VideoDaw.PeliculasRegistradas[i].setIsAlquilada(true);
                IO.print("Pelicula Alquilada");
            }
        }
    }

    public static void DevolverPeli() {
        Scanner sc = new Scanner(System.in);
        IO.println("Introduce el Numero de socio");
        String NumSocio = sc.nextLine();
        IO.println("Introduce el ID de la pelicula");
        int IdPeli = sc.nextInt();
        for (int i = 0; i < VideoDaw.PeliculasRegistradas.length; i++) {
            if (VideoDaw.PeliculasRegistradas[i].getId() == IdPeli && VideoDaw.PeliculasRegistradas[i].getIsIsAlquilada() == true){
                VideoDaw.PeliculasRegistradas[i].setIsAlquilada(false);
                IO.print("Pelicula devuelta");
            }
        }
    }

    public static void BajaCliente() {
        Scanner sc = new Scanner(System.in);
        IO.println("Introduce el Numero de socio");
        String NumSocio = sc.nextLine();
        for (int i = 0; i < VideoDaw.ClientesRegistrados.length; i++) {
            if (VideoDaw.ClientesRegistrados[i].equals(NumSocio)){
                VideoDaw.ClientesRegistrados[i] = null;
            }else{
                IO.print("El cliente no esta registrado");
            }
        }
    }

    public static void BajaPeli() {
        Scanner sc = new Scanner(System.in);
        IO.println("Introduce el Id de la pelicula");
        int Id = sc.nextInt();
        for (int i = 0; i < VideoDaw.PeliculasRegistradas.length; i++) {
            if (VideoDaw.PeliculasRegistradas[i].equals(Id)){
                VideoDaw.PeliculasRegistradas[i] = null;
                contadorpelis--;
            }else{
                IO.print("No se encuentra la pelicula");
            }
        }
    }
}

