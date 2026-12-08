import java.time.LocalDate;

public class ContactoPersona extends Contacto {
    protected LocalDate fecha_cumple;

    public ContactoPersona(String nombre, int telefono, LocalDate fecha_cumple) {
        super(nombre, telefono);
        this.fecha_cumple = fecha_cumple;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Nombre: ").append(this.nombre).append("\n");
        sb.append("Telefono: ").append(this.telefono).append("\n");
        sb.append("Fecha de cumpleaños: ").append(this.fecha_cumple).append("\n");
        return sb.toString();
    }


}
