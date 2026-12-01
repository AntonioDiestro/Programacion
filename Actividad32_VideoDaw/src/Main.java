import Model.Cliente;
import Model.Genero;
import Model.Pelicula;


import java.util.Scanner;


void main() {

    int contadorvideoclubs = 0;
    VideoDaw[] VideoClubs = new VideoDaw[10];


    final String ComprobarCIF = "[A-Z]{1}[0-9]{8}";
    DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        int opcion = 0;
    Scanner sc = new Scanner(System.in);
    IO.println("Introduce el CIF");
    String CIF = sc.nextLine();
    sc = new Scanner(System.in);
    IO.println("Introduce la Direccion");
    String DireccionVideoClub = sc.nextLine();
    VideoDaw V1 = new VideoDaw(CIF, DireccionVideoClub);

    Pelicula p1 = new Pelicula(1,"Pelicula1", Genero.TERROR);

        do {

            IO.println("1. Crear y registrar VideoClub en la franquicia.\n" +
                    "2. Registrar película en videoclub.\n" +
                    "3. Crear y registrar cliente en videoclub.\n" +
                    "4. Alquilar película.\n" +
                    "5. Devolver película.\n" +
                    "6. Dar de baja cliente.\n" +
                    "7. Dar de baja película.\n" +
                    "8. Salir. Termina el programa." );

            sc = new Scanner(System.in);

            opcion = sc.nextInt(); //Recibimos la eleccion de usuario

            switch (opcion) { //Creamos el switch de eleccion

                case 1:
                    sc = new Scanner(System.in);
                    IO.println("Introduce el CIF");
                    CIF = sc.nextLine();
                    sc = new Scanner(System.in);
                    IO.println("Introduce la Direccion");
                    DireccionVideoClub = sc.nextLine();
                    VideoClubs[contadorvideoclubs] = new VideoDaw(CIF, DireccionVideoClub);
                    break;

                case 2:
                    sc = new Scanner(System.in);
                    IO.println("Introduce el ID");
                    int Id = sc.nextInt();
                    sc = new Scanner(System.in);
                    IO.println("Introduce el titulo");
                    String titulo = sc.nextLine();
                    titulo = titulo.toUpperCase();
                    IO.println("Introduce el Genero (Terror, Aventura)");
                    String generoTexto = sc.nextLine();
                    Genero Genero = Model.Genero.valueOf(generoTexto.toUpperCase());
                    V1.RegistrarPeli(Id, titulo, Genero);
                    break;

                case 3:
                    sc = new Scanner(System.in);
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
                    V1.CrearCliente(DNI, Nombre, NumSocio, Direccion, FechaNacimiento);
                    break;

                case 4:
                    sc = new Scanner(System.in);
                    IO.println("Introduce el Numero de socio");
                    NumSocio = sc.nextLine();
                    IO.println("Introduce el ID de la pelicula");
                    Id = sc.nextInt();
                    V1.AlquilarPeli(Id);
                    break;

                case 5:
                    sc = new Scanner(System.in);
                    IO.println("Introduce el Numero de socio");
                    NumSocio = sc.nextLine();
                    IO.println("Introduce el ID de la pelicula");
                    Id = sc.nextInt();
                    V1.DevolverPeli(Id);
                    break;

                case 6:
                    sc = new Scanner(System.in);
                    IO.println("Introduce el Numero de socio");
                    NumSocio = sc.nextLine();
                    V1.BajaCliente(NumSocio);
                    break;

                case 7:
                    sc = new Scanner(System.in);
                    IO.println("Introduce el Id de la pelicula");
                    Id = sc.nextInt();
                    V1.BajaPeli(Id);
                    break;

                case 8:
                    V1.VerPelis();
                    break;
            }

        }while (opcion != 9) ;
    }




