import java.time.LocalDate;

public class Loro extends Aves{
    protected String origen;
    protected boolean habla;

    public Loro(String nombre, int edad, String estado, LocalDate fecha_nacimiento, String pico, boolean vuela, String origen, boolean habla) {
        super(nombre, edad, estado,fecha_nacimiento, pico, vuela);
        this.origen = origen;
        this.habla = habla;
    }

    public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append("Nombre: ").append(this.nombre).append("\n");
        sb.append("Edad: ").append(this.edad).append("\n");
        sb.append("Estado: ").append(this.estado).append("\n");
        sb.append("Fecha de nacimiento: ").append(this.fecha_nacimiento).append("\n");
        sb.append("Pico: ").append(this.pico).append("\n");
        sb.append("¿Vuela?: ").append(this.vuela).append("\n");
        sb.append("Origen: ").append(this.origen).append("\n");
        sb.append("¿Habla?: ").append(this.habla).append("\n");
        return sb.toString();
    }
}
