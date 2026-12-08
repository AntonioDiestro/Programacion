import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public abstract class Animales{
    protected String nombre;
    protected int edad;
    protected String estado;
    protected LocalDate fecha_nacimiento;

    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    public Animales(String nombre, int edad, String estado, LocalDate fecha_nacimiento) {
        this.nombre = nombre;
        this.edad = edad;
        this.estado = estado;
        this.fecha_nacimiento = fecha_nacimiento;
    }

    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append("Nombre: ").append(this.nombre).append("\n");
        sb.append("Edad: ").append(this.edad).append("\n");
        sb.append("Estado: ").append(this.estado).append("\n");
        sb.append("Fecha de nacimiento: ").append(this.fecha_nacimiento).append("\n");
        return sb.toString();
    }

    public String getNombre() {
        return nombre;
    }

    public LocalDate getFecha_nacimiento() {
        return fecha_nacimiento;
    }


}
