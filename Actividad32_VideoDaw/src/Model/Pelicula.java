package Model;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class Pelicula {
    private final int Id;
    private final String titulo;
    private final Genero genero;
    private final LocalDate fecha;
    private LocalDate fechabaja;
    private LocalDateTime fechaalquiler;
    private boolean IsAlquilada;

    public Pelicula(int Id, String titulo, Genero genero, LocalDateTime fechaalquiler) {
        this.Id = Id;
        this.titulo = titulo;
        this.genero = genero;
        this.fecha = LocalDate.now();
        this.fechabaja = null;
        this.fechaalquiler = null;
        IsAlquilada = false;

    }

    public String getTitulo() {
        return titulo;
    }

    public int getId() {
        return Id;
    }

    public LocalDateTime getFechaalquiler() {
        return fechaalquiler;
    }

    public Genero getGenero() {
        return genero;
    }

    public void setIsAlquilada(boolean isAlquilada) {
        IsAlquilada = isAlquilada;
    }

    public boolean getIsIsAlquilada() {
        return IsAlquilada;
    }

    public String infoPeli(String Titulo) {
        StringBuilder sb = new StringBuilder();
        sb.append("ID: " + this.Id + "\n");
        sb.append("Titulo: " + this.titulo + "\n");
        sb.append("Genero: " + this.genero + "\n");
        sb.append("Fecha: " + this.fecha + "\n");
        sb.append("¿Alquilada?: " + IsAlquilada + "\n");
        return sb.toString();
    }

}

/*

    }

}

/*+








 */

