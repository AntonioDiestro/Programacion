import Model.Cliente;
import Model.Pelicula;
import Model.Genero;
import java.util.Scanner;

void main() {

    int contadorvideoclubs = 0;
    VideoDaw[] VideoClubs = new VideoDaw[10];



    final String PatronCIF = "[A-Z]{1}[0-9]{8}";
    final String PatronNumSocio = "[S]{1}[0-9]{0,9999}";
    final String PatronDNI = "[0-9]{8}[A-Z]{1}";
    DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    int opcion = 0;
    Pelicula P1 = new Pelicula();

    Scanner sc = new Scanner(System.in);
    String CIF = MiUtils.ComprobarPatron(PatronCIF, "Introduce el CIF");
    sc = new Scanner(System.in);
    IO.println("Introduce la Direccion");
    String DireccionVideoClub = sc.nextLine();
    VideoDaw V1 = new VideoDaw(CIF, DireccionVideoClub);

    do {
        IO.println("1. Crear y registrar VideoClub en la franquicia.\n" +
                "2. Registrar película en videoclub.\n" +
                "3. Crear y registrar cliente en videoclub.\n" +
                "4. Alquilar película.\n" +
                "5. Devolver película.\n" +
                "6. Dar de baja cliente.\n" +
                "7. Dar de baja película.\n" +
                "8. Salir. Termina el programa.\n" +
                "9. Metodos");

        sc = new Scanner(System.in);

        opcion = sc.nextInt(); //Recibimos la eleccion de usuario

        switch (opcion) { //Creamos el switch de eleccion

            case 1:
                sc = new Scanner(System.in);
                CIF = MiUtils.ComprobarPatron(PatronCIF, "Introduce el CIF");
                sc = new Scanner(System.in);
                IO.println("Introduce la Direccion");
                DireccionVideoClub = sc.nextLine();
                VideoClubs[contadorvideoclubs] = new VideoDaw(CIF, DireccionVideoClub);
                break;

            case 2:
                sc = new Scanner(System.in);
                IO.println("Introduce el titulo");
                String titulo = sc.nextLine();
                titulo = titulo.toUpperCase();
                IO.println("Introduce el Genero (Terror, Aventura)");
                String generoTexto = sc.nextLine();
                Genero Genero = Model.Genero.valueOf(generoTexto.toUpperCase());
                V1.RegistrarPeli(titulo, Genero);
                break;

            case 3:
                sc = new Scanner(System.in);
                String DNI = MiUtils.ComprobarPatron(PatronDNI, "Introduce el DNI");
                sc = new Scanner(System.in);
                IO.println("Introduce el Nombre y apellidos");
                String Nombre = sc.nextLine();
                sc = new Scanner(System.in);
                String NumSocio = null;
                IO.println("Introduce la Direccion");
                String Direccion = sc.nextLine();
                sc = new Scanner(System.in);
                IO.println("Introduce la fecha de nacimiento (AAAA-MM-DD)");
                LocalDate FechaNacimiento = LocalDate.parse(sc.nextLine());
                V1.CrearCliente(DNI, Nombre, Direccion, FechaNacimiento);
                break;

            case 4:
                sc = new Scanner(System.in);
                NumSocio = MiUtils.ComprobarPatron(PatronNumSocio, "Introduce el numero de Socio");
                sc = new Scanner(System.in);
                IO.println("Introduce el titulo");
                titulo = sc.nextLine();
                titulo = titulo.toUpperCase();
                V1.AlquilarPeli(titulo, NumSocio);
                break;

            case 5:
                sc = new Scanner(System.in);
                IO.println("Introduce el titulo");
                titulo = sc.nextLine();
                titulo = titulo.toUpperCase();
                V1.DevolverPeli(titulo);
                break;

            case 6:
                sc = new Scanner(System.in);
                NumSocio = MiUtils.ComprobarPatron(PatronNumSocio, "Introduce el numero de Socio");
                V1.BajaCliente(NumSocio);
                break;

            case 7:
                sc = new Scanner(System.in);
                IO.println("Introduce el titulo");
                titulo = sc.nextLine();
                titulo = titulo.toUpperCase();
                V1.BajaPeli(titulo);
                break;

            case 8:
                IO.println("Saliendo de VideoDaw...");
                break;

            case 9:
                IO.println("1. Info Peli.\n" +
                        "2. Info Cliente.\n");
                int metodo = 0;
                metodo = sc.nextInt();
                switch (metodo) {
                    case 1:
                        sc = new Scanner(System.in);
                        IO.println("Introduce el titulo");
                        titulo = sc.nextLine();
                        titulo = titulo.toUpperCase();
                        IO.println(V1.InfoPeli(titulo));
                        break;

                    case 2:
                        sc = new Scanner(System.in);
                        NumSocio = MiUtils.ComprobarPatron(PatronNumSocio, "Introduce el numero de Socio");
                        IO.println(V1.InfoCliente(NumSocio));
                        break;
                }







        }


    }while (opcion != 8) ;
}

<<<<<<< HEAD:Actividad32_VideoDaw/src/Main.java
=======





>>>>>>> b45c7ec8835317a4a68f1ce22ba1611eef817808:Actividad32_VideoDaw_Antonio/src/Main.java




