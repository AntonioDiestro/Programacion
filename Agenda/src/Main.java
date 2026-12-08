import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;
import java.time.LocalDate;


public class Main {
    static void main(String[] args) {

        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        Scanner sc = new Scanner(System.in);
        String nombre = ("Introduce el nombre de la agenda");
        Agenda A1 = new Agenda(nombre);

        int opcion = 0;

        do {

            IO.println(
                    "1.Crear varios contactos de tipo persona.\n" +
                    "2.Crear varios contactos de tipo empresa.\n" +
                    "3.Comprobar si existe un contacto determinado.\n" +
                    "4.Buscar un contacto por su nombre y mostrar su posición.\n" +
                    "5.Mostrar todos los contactos de la agenda.\n" +
                    "6.Eliminar un contacto por su nombre.\n");

            sc = new Scanner(System.in);

            opcion = sc.nextInt(); //Recibimos la eleccion de usuario

            switch (opcion) { //Creamos el switch de eleccion

                case 1:
                    sc = new Scanner(System.in);
                    IO.println("Introduce el Nombre");
                    nombre = sc.nextLine();
                    sc = new Scanner(System.in);
                    IO.println("Introduce el telefono");
                    int telefono = sc.nextInt();
                    sc = new Scanner(System.in);
                    IO.println("Introduce la fecha de nacimiento (AAAA-MM-DD)");
                    LocalDate fecha_cumple = LocalDate.parse(sc.nextLine());
                    A1.NuevoContactoPersona(nombre,telefono,fecha_cumple);
                    break;

                case 2:
                    sc = new Scanner(System.in);
                    IO.println("Introduce el Nombre");
                    nombre = sc.nextLine();
                    sc = new Scanner(System.in);
                    IO.println("Introduce el telefono");
                    telefono = sc.nextInt();
                    sc = new Scanner(System.in);
                    IO.println("Introduce la pagina web");
                    String paginaweb = sc.nextLine();
                    A1.NuevoContactoEmpresa(nombre,telefono,paginaweb);
                    break;

                case 3:
                    sc = new Scanner(System.in);
                    IO.println("Introduce el Nombre");
                    nombre = sc.nextLine();
                    A1.SiExiste(nombre);

                    break;

                case 4:
                    sc = new Scanner(System.in);
                    IO.println("Introduce el Nombre");
                    nombre = sc.nextLine();
                    A1.BuscarContacto(nombre);
                    break;

                case 5:
                    A1.MostrarAgenda();
                    break;

                case 6:
                    sc = new Scanner(System.in);
                    IO.println("Introduce el Nombre");
                    nombre = sc.nextLine();
                    A1.BorrarContacto(nombre);
                    break;

                case 7:
                    IO.println("Saliendo de la agenda");
                    break;
            }

        }while (opcion != 7) ;
    }




}
