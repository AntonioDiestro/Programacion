import java.time.LocalDate;

public class Canario extends Aves {
    protected String color;
    protected boolean canta;

    public Canario (String nombre, int edad, String estado, LocalDate fecha_nacimiento, String pico, boolean vuela, String origen, boolean habla) {
        super(nombre, edad, estado,fecha_nacimiento, pico, vuela);
        this.color = color;
        this.canta = canta;
    }

    public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append("Nombre: ").append(this.nombre).append("\n");
        sb.append("Edad: ").append(this.edad).append("\n");
        sb.append("Estado: ").append(this.estado).append("\n");
        sb.append("Fecha de nacimiento: ").append(this.fecha_nacimiento).append("\n");
        sb.append("Pico: ").append(this.pico).append("\n");
        sb.append("¿Vuela?: ").append(this.vuela).append("\n");
        sb.append("Color: ").append(this.color).append("\n");
        sb.append("¿Canta?: ").append(this.canta).append("\n");
        return sb.toString();
    }

    public String volar() {
        return this.vuela ? "SI" : "NO";
    }
}
