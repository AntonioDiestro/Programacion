import java.time.LocalDate;

public abstract class Aves extends Animales{
    protected String pico;
    protected boolean vuela;

    public Aves(String nombre, int edad, String estado,LocalDate fecha_nacimiento,  String pico, boolean vuela) {
        super(nombre, edad, estado, fecha_nacimiento);
        this.pico = pico;
        this.vuela = vuela;
    }
}
