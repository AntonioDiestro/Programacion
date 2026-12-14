import java.time.LocalDate;

public abstract class Contacto {
    protected String nombre;
    protected int telefono;

    public Contacto(String nombre, int telefono) {
        this.nombre = nombre;
        this.telefono = telefono;
    }

    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append("Nombre: ").append(this.nombre).append("\n");
        sb.append("Telefono: ").append(this.telefono).append("\n");
        return sb.toString();
    }
    public String getNombre() {
        return nombre;
    }

    public int getTelefono() {
        return telefono;
    }






}


