package app;

import Model.*;
import Util.MiUtils;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {

    static void main(String[] args) {

        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        final String PatronCodigoEsc = "[ESC]{1}[0-9]{5}";
        final String PatronCodFlota = "[A-Z]{2}[-]{1}[0-9]{3}[A-Z]{1}";
        final String PatronDEI = "[1-9]{8}[A-Z]{1}";
        final String PatronIndicativo = "[a-z]{3,10}";
        //Comandante CO1 = new Comandante("A", (, "12345678H", "A", "A", TipoNave.CAZA,Rango.ALMIRANTE, 2, "sdfe", 0.5,0.3, 0.3, 0.3 );

        String opcion = "";

        int contadorflotas = 0;
        Flota[] FlotasRebeldes = new Flota[10];



        Scanner sc = new Scanner(System.in);
        IO.println("Introduce el nombre de la flota");
        String nombre = sc.nextLine();
        sc = new Scanner(System.in);
        String codigo = MiUtils.ComprobarPatron(PatronCodFlota, "Introduce el codigo");
        sc = new Scanner(System.in);
        IO.println("Introduce el maximo de escuadrones");
        int maximo = sc.nextInt();

        sc = new Scanner(System.in);
        IO.println("Introduce el nombre del Almirante");
        String NombreAlmirante = sc.nextLine();
        sc = new Scanner(System.in);
        IO.println("Introduce la fecha de nacimiento (AAAA-MM-DD)");
        LocalDate FechaNacimiento = LocalDate.parse(sc.nextLine());
        sc = new Scanner(System.in);
        String DEI = MiUtils.ComprobarPatron(PatronDEI, "Introduce el DEI");
        sc = new Scanner(System.in);
        IO.println("Introduce su planeta de origen");
        String PlanetaOrigen = sc.nextLine();
        sc = new Scanner(System.in);
        IO.println("Introduce su NºIdentificacion");
        String NIdentificacion = sc.nextLine();
        IO.println("Introduce su tipo de nave");
        String generoTexto = sc.nextLine();
        TipoNave TipoNave = Model.TipoNave.valueOf(generoTexto.toUpperCase());
        sc = new Scanner(System.in);
        IO.println("Introduce su Id de piloto");
        int idPiloto = sc.nextInt();
        sc = new Scanner(System.in);
        String Indicativo = MiUtils.ComprobarPatron(PatronIndicativo, "Introduce el Indicativo");
        sc = new Scanner(System.in);
        IO.println("Introduce su punteria");
        Double Punteria = sc.nextDouble();
        sc = new Scanner(System.in);
        IO.println("Introduce maniobra");
        Double Maniobra = sc.nextDouble();
        sc = new Scanner(System.in);
        IO.println("Introduce su estrategia");
        Double Estrategia = sc.nextDouble();
        sc = new Scanner(System.in);
        IO.println("Introduce su liderazdgo");
        Double Liderazgo = sc.nextDouble();

        Comandante C1 = new Comandante(nombre, FechaNacimiento,DEI,PlanetaOrigen,NIdentificacion,TipoNave, Rango.ALMIRANTE,idPiloto,Indicativo, Punteria, Maniobra, Estrategia, Liderazgo);
        Flota F1 = new Flota(nombre, DEI, maximo);

        do {

            IO.println("1. Crear escuadrón.\n" +
                    "2. Crear y Asignar piloto a un escuadrón.\n" +
                    "3. Mostrar el número total de personal de la flota.\n" +
                    "4. Mostrar información de un escuadrón (por código).\n" +
                    "5. Mostrar información de todos los escuadrones.\n" +
                    "6. Mostrar información de toda la flota.\n" +
                    "7. Mostrar estadísticas de la flota.\n" +
                    "8. Promocionar a un piloto (de entre todos los escuadrones y la reserva)\n" +
                    "9. Mover un piloto a la reserva.\n" +
                    "10. Salir de la aplicación.\n");

            sc = new Scanner(System.in);
            opcion = sc.nextLine(); //Recibimos la eleccion de usuario

            switch (opcion) { //Creamos el switch de eleccion

                case "1":

                    sc = new Scanner(System.in);
                    IO.println("Introduce el nombre del Escuadron");
                    String NombreEscuadron = sc.nextLine();
                    sc = new Scanner(System.in);
                    codigo = MiUtils.ComprobarPatron(PatronCodigoEsc, "Introduce el codigo del Escuadron");
                    sc = new Scanner(System.in);
                    IO.println("Introduce el Comandante del Escuadron");

                    //Introducir comandante
                    IO.println("Introduce el maximo de pilotos del Escuadron");
                    int Maximo = sc.nextInt();
                    String ComandanteEscuadron = sc.nextLine();
                    //Escuadron escuadron = new Escuadron(NombreEscuadron,codigo,ComandanteEscuadron,Maximo);
                    //Boolean E1 = F1.registrarEscuadron(escuadron);

                    break;

                case "2":
                    sc = new Scanner(System.in);
                    IO.println("Introduce el nombre del Piloto");
                    NombreAlmirante = sc.nextLine();
                    sc = new Scanner(System.in);
                    IO.println("Introduce la fecha de nacimiento (AAAA-MM-DD)");
                    FechaNacimiento = LocalDate.parse(sc.nextLine());
                    sc = new Scanner(System.in);
                    DEI = MiUtils.ComprobarPatron(PatronDEI, "Introduce el DEI");
                    sc = new Scanner(System.in);
                    IO.println("Introduce su planeta de origen");
                    PlanetaOrigen = sc.nextLine();
                    sc = new Scanner(System.in);
                    IO.println("Introduce su NºIdentificacion");
                    NIdentificacion = sc.nextLine();
                    sc = new Scanner(System.in);
                    IO.println("Introduce su tipo de nave");
                    generoTexto = sc.nextLine();
                    TipoNave = Model.TipoNave.valueOf(generoTexto.toUpperCase());
                    sc = new Scanner(System.in);
                    IO.println("Introduce su rango");
                    generoTexto = sc.nextLine();
                    Rango rango = Model.Rango.valueOf(generoTexto.toUpperCase());
                    sc = new Scanner(System.in);
                    IO.println("Introduce su Id de piloto");
                    idPiloto = sc.nextInt();
                    sc = new Scanner(System.in);
                    IO.println("Introduce su Indicativo");
                    Indicativo = sc.nextLine();
                    sc = new Scanner(System.in);
                    IO.println("Introduce su punteria");
                    Punteria = sc.nextDouble();
                    sc = new Scanner(System.in);
                    IO.println("Introduce maniobra");
                    Maniobra = sc.nextDouble();
                    sc = new Scanner(System.in);

                    Piloto P1 = new Piloto(nombre, FechaNacimiento,DEI,PlanetaOrigen,NIdentificacion,TipoNave,rango,idPiloto,Indicativo, Punteria, Maniobra);

                    sc = new Scanner(System.in);
                    codigo = MiUtils.ComprobarPatron(PatronCodigoEsc, "Introduce el codigo del Escuadron al que quieras asignarlo");


                    break;

                case "3":
                    int totalpersonas = F1.Personaltotal();
                    IO.println("Hay "+totalpersonas+ "en la flota");

                    break;

                case "4":
                    sc = new Scanner(System.in);
                    codigo = MiUtils.ComprobarPatron(PatronCodigoEsc, "Introduce el codigo del Escuadron");
                    String infoescuadronc = F1.InfoEscuadronCodigo(codigo);
                    IO.println(infoescuadronc);
                    break;

                case "5":

                    String infoescuadron = F1.mostrarInfoEscuadrones();
                    IO.println(infoescuadron);
                    break;

                case "6":
                    String infoflota = F1.mostarInfoFlota();
                    IO.println(infoflota);
                    break;

                case "7":
                    //Estadisticas de la flota
                    break;
                case "8":
                    sc = new Scanner(System.in);
                    DEI = MiUtils.ComprobarPatron(PatronDEI, "Introduce el DEI");
                    sc = new Scanner(System.in);
                    IO.println("Introduce su nuevo rango");
                    generoTexto = sc.nextLine();
                    rango = Model.Rango.valueOf(generoTexto.toUpperCase());
                    F1.PromocionarPiloto(DEI, rango);
                    break;
                case "9":
                    //Mover piloto reserva
                    break;

                case "10":
                    IO.println("Cerrando programa...");

            }

        } while (!opcion.equals("10"));
    }
}