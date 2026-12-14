package Model;

import java.time.LocalDate;

public class Piloto extends Humanoide{
    private TipoNave tipoNave;
    private Rango rango;
    private int IdPiloto;
    private String Indicativo;
    private LocalDate fechaAlta;
    private int HorasVuelo;
    private double punteria;
    private double maniobra;

    public Piloto(String nombre, LocalDate fechanacimiento, String DEI, String plantetaorigen, String NIdentificacion, TipoNave tipoNave, Rango rango, int idPiloto, String indicativo, double punteria, double maniobra) {
        super(nombre, fechanacimiento, DEI, plantetaorigen, NIdentificacion);
        this.tipoNave = tipoNave;
        this.rango = rango;
        this.IdPiloto = idPiloto;
        this.Indicativo = indicativo;
        this.fechaAlta = LocalDate.now();
        this.HorasVuelo = 0;
        this.punteria = punteria;
        this.maniobra = maniobra;
    }

    public int getIdPiloto() {
        return IdPiloto;
    }

    public Rango getRango() {
        return rango;
    }

    public void setRango(Rango rango) {
        this.rango = rango;
    }
}
