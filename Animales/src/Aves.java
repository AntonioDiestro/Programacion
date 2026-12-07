import java.time.LocalDate;

public abstract class Aves extends Animales{
    protected String pico;
    protected boolean vuela;

    public Aves(String nombre, int edad, String estado, String pico, boolean vuela) {
        super(nombre, edad, estado);
        this.pico = pico;
        this.vuela = vuela;
    }
}
