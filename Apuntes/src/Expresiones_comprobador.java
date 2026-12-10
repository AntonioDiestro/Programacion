/*
 public class Expresiones_comprobador {
    ------------------------------------Comprobador-------------------------------------------------------------
public class MiUtils {
    public static String leerTextoPantalla(String mensaje) {
        Scanner sc = new Scanner(System.in);
        IO.println(mensaje);
        return sc.nextLine();
    }

    public static boolean comprobarPatron(String patron, String texto) {
        boolean isOk = false;
        isOk = texto.matches(patron);
        return isOk;
    }

    public static String ComprobarPatron(String patron, String mensaje) {
        boolean isOk = false;
        String texto = "";

        do {
            texto = MiUtils.leerTextoPantalla(mensaje);
            isOk = MiUtils.comprobarPatron(patron, texto);
            if (!isOk) {
                IO.println("El formato es incorrecto, vuelva a intentarlo");
            }
        } while (!isOk);

        return texto;
    }

}
--------------------------------------Expresiones utiles------------------------------------------------------------
final String PatronCIF = "[A-Z]{1}[0-9]{8}";
final String PatronNumSocio = "[S]{1}[1-9]{1,}";
final String PatronDNI = "[0-9]{8}[A-Z]{1}";
DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd-MM-yyyy");

sc = new Scanner(System.in);
String DNI = MiUtils.ComprobarPatron(PatronDNI, "Introduce el DNI");
}
*/