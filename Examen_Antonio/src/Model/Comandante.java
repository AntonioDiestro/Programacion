package Model;

import java.time.LocalDate;

public class Comandante extends Piloto {
    private String codComandante;
    private double Estrategia;
    private double Liderazgo;

    public Comandante(String nombre, LocalDate fechanacimiento, String DEI, String plantetaorigen, String NIdentificacion, TipoNave tipoNave, Rango rango, int idPiloto, String indicativo, double punteria, double maniobra, double estrategia, double liderazgo) {
        super(nombre, fechanacimiento, DEI, plantetaorigen, NIdentificacion, tipoNave, rango, idPiloto, indicativo, punteria, maniobra);
        this.codComandante = "CMD-1234";
        this.Estrategia = estrategia;
        this.Liderazgo = liderazgo;
    }

    public String getCodComandante() {
        return codComandante;
    }
}

