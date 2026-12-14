package Model;

import java.time.LocalDate;
import java.util.RandomAccess;

public class Escuadron {
    private String nombre_escuadron;
    private String codigo;
    private LocalDate fechacreaccion;
    private Comandante comandante;
    private int maximo_pilotos;
    private Piloto[] pilotos;
    private int contadorpilotos;

    public Escuadron(String nombre_escuadron, String codigo, Comandante comandante, int maximo_pilotos) {
        this.nombre_escuadron = nombre_escuadron;
        this.codigo = codigo;
        this.fechacreaccion = LocalDate.now();
        this.comandante = comandante;
        this.maximo_pilotos = maximo_pilotos;
        this.pilotos = new Piloto[100];
        this.contadorpilotos = 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Nombre:").append(this.nombre_escuadron).append("\n");
        sb.append("Codigo:").append(this.codigo).append("\n");
        sb.append("Fecha de craccion:").append(this.fechacreaccion).append("\n");
        sb.append("Comandante:").append(this.comandante).append("\n");
        sb.append("Maximo de pilotos:").append(this.maximo_pilotos).append("\n");
        sb.append("Comandante").append(this.comandante).append("\n");
        return sb.toString();
    }

    public String getCodigo() {
        return codigo;
    }

    public boolean registrarPiloto(Piloto piloto, Escuadron escuadron) {
        boolean registrado = false;
        if (piloto != null) {
            int index = buscarPilotoId(piloto);
            if (index == -1) {
                //Comprobar tamaño del array
                if (this.contadorpilotos == this.pilotos.length) {
                    return registrado;
                }//Registrar si hay espacio
                this.pilotos[this.contadorpilotos] = piloto;
                this.contadorpilotos++;
                registrado = true;
            }
        }
        return registrado;
    }

    private int buscarPilotoId(Piloto piloto) {
        int index = -1;
        if (this.contadorpilotos > 0) {
            for (int i = 0; i < this.contadorpilotos; i++) {
                if (this.pilotos[i].getIdPiloto() == (piloto.getIdPiloto())) {
                    index = i;
                    break;
                }
            }
        }
        return index;
    }

}



