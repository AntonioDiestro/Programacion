import java.time.LocalDate;

public class Perro extends Animales {
    protected String raza;
    protected boolean pulgas;

    public Perro(String nombre, int edad, String estado, LocalDate fecha_nacimiento, String raza, boolean pulgas) {
        super(nombre, edad, estado,fecha_nacimiento);
        this.raza = raza;
        this.pulgas = pulgas;
    }

    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append("Nombre: ").append(this.nombre).append("\n");
        sb.append("Edad: ").append(this.edad).append("\n");
        sb.append("Estado: ").append(this.estado).append("\n");
        sb.append("Fecha de nacimiento: ").append(this.fecha_nacimiento).append("\n");
        sb.append("Raza: ").append(this.raza).append("\n");
        sb.append("¿Pulgas?: ").append(this.pulgas).append("\n");
        return sb.toString();
    }


}
