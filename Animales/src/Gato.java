import java.time.LocalDate;

public class Gato extends Animales {
    protected String color;
    protected boolean pelolargo;

    public Gato(String nombre, int edad, String estado, LocalDate fecha_nacimiento, String color, boolean pelolargo) {
        super(nombre, edad, estado, fecha_nacimiento);
        this.color = color;
        this.pelolargo = pelolargo;
    }

    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append("Nombre: ").append(this.nombre).append("\n");
        sb.append("Edad: ").append(this.edad).append("\n");
        sb.append("Estado: ").append(this.estado).append("\n");
        sb.append("Fecha de nacimiento: ").append(this.fecha_nacimiento).append("\n");
        sb.append("Color: ").append(this.color).append("\n");
        sb.append("¿Pelo largo?: ").append(this.pelolargo).append("\n");
        return sb.toString();
    }
}
