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

        do {

            IO.println("1. Crear y registrar VideoClub en la franquicia.\n" +
                    "2. Registrar película en videoclub.\n" +
                    "3. Crear y registrar cliente en videoclub.\n" +
                    "4. Alquilar película.\n" +
                    "5. Devolver película.\n" +
                    "6. Dar de baja cliente.\n" +
                    "7. Dar de baja película.\n" +
                    "8. Salir. Termina el programa." );

            Scanner sc = new Scanner(System.in);

            opcion = sc.nextInt(); //Recibimos la eleccion de usuario

            switch (opcion) { //Creamos el switch de eleccion

                case 1:
                    sc = new Scanner(System.in);
                    IO.println("Introduce el CIF");
                    String CIF = sc.nextLine();
                    sc = new Scanner(System.in);
                    IO.println("Introduce la Direccion");
                    String DireccionVideoClub = sc.nextLine();
                    VideoClubs[contadorvideoclubs] = new VideoDaw(CIF, DireccionVideoClub);
                    break;

                case 2:
                    VideoDaw.RegistrarPeli();
                    break;

                case 3:
                    VideoDaw.CrearCliente();
                    break;

                case 4:
                    VideoDaw.AlquilarPeli();
                    break;

                case 5:
                    VideoDaw.DevolverPeli();
                    break;

                case 6:
                    VideoDaw.BajaCliente();
                    break;

                case 7:
                    VideoDaw.BajaPeli();
                    break;

                case 8:
                    IO.println("Cerrando programa...");

            }

        }while (opcion != 8) ;
    }




