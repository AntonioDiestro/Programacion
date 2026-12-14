package Model;

import java.time.LocalDate;

public class Flota {
    private String Nombre;
    private String Codigo;
    private LocalDate fecha_creaccion;
    private Comandante comandante;
    private int maximo_escuadrones;
    private Escuadron[] Escuadrones;
    private Piloto[] Reserva;
    int numeroescuadrones = 0;
    int numeropilotos = 1;

    public Flota(String nombre, String codigo, int maximo_escuadrones) {
        this.Nombre = nombre;
        this.Codigo = codigo;
        this.fecha_creaccion = LocalDate.now();
        this.comandante = comandante;
        this.maximo_escuadrones = maximo_escuadrones;
        this.Escuadrones = new Escuadron[100];
        this.Reserva = new Piloto[10];
        this.numeroescuadrones = 0;
        this.numeropilotos = 1; //Lo iniciamos en 1 ya que contamos al comandante

    }

    public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append("Nombre:").append(this.Nombre).append("\n");
        sb.append("Codigo:").append(this.Codigo).append("\n");
        sb.append("Fecha de craccion:").append(this.fecha_creaccion).append("\n");
        sb.append("Comandante:").append(this.comandante).append("\n");
        sb.append("Maximo de escuadrones:").append(this.maximo_escuadrones).append("\n");
        return sb.toString();
    }

    public String mostarInfoFlota(){
        return toString();
    }


    public boolean registrarEscuadron(Escuadron escuadron) {
        boolean registrado = false;
        if(escuadron != null) {
            int index = buscarEscuadronCodigo(escuadron);
            if(index == -1) {
                //Comprobar tamaña del array o aumentar dimension
                if(this.numeroescuadrones == this.Escuadrones.length) {
                    return registrado;
                }//Registrar si hay espacio
                this.Escuadrones[this.numeroescuadrones] = escuadron;
                this.numeroescuadrones++;
                registrado = true;
            }
        }
        return registrado;
    }

    private int buscarEscuadronCodigo(Escuadron escuadron) {
        int index = -1;
        if( this.numeroescuadrones > 0 ) {
            for (int i = 0; i < this.numeroescuadrones; i++) {
                if(this.Escuadrones[i].getCodigo().equalsIgnoreCase(escuadron.getCodigo())) {
                    index = i;
                    break;
                }
            }
        }
        return index;
    }

    public String mostrarInfoEscuadrones(){
        StringBuilder sb = new StringBuilder();
        if(this.numeroescuadrones > 0 ){
            for(int i = 0; i < numeroescuadrones; i++){
                sb.append(this.Escuadrones[i].toString());
            }
        }else{
            sb.append("NO HAY Escuadrones registrados");
        }
        return sb.toString();
    }

    public String InfoEscuadronCodigo(String codigo){
        StringBuilder sb = new StringBuilder();
        if(this.numeroescuadrones > 0 ){
            for(int i = 0; i < numeroescuadrones; i++) {
                if (Escuadrones[i].getCodigo().equals(codigo)) {
                    sb.append(this.Escuadrones[i].toString());
                }
            }
        }else{
            sb.append("No hay escuadrones registrados");
        }
        return sb.toString();
    }

    public int Personaltotal(){
        int personastotal = numeropilotos; //Inicia en 1 porque contamos al almirante
        return personastotal;
        }

    public void PromocionarPiloto(String DEI, Rango rango) {
        for (int i = 0; i < this.numeropilotos; i++) {
            if (Reserva[i].getDEI().equals(DEI)) {
                this.Reserva[i].setRango(rango);

            }
        }
    }


}

