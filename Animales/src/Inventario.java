import java.time.LocalDate;

public class Inventario {

    private Animales[] Inventario = new Animales[10];
    private int numeromascotas;

    private String nombre;



    public Inventario(String nombre) {
        this.nombre = nombre;
        this.numeromascotas = 0;
    }


    public Animales getMascotapornombre(String nombre) {
        if (this.numeromascotas > 0){
            for(int i = 0; i < Inventario.length; i++){
                if(Inventario[i].getNombre().equalsIgnoreCase(nombre)){
                    return this.Inventario[i];
                }
            }
        }
    return null;
    }

    public Animales eliminaranimales(String nombre) {
        if (this.numeromascotas > 0){
            for(int i = 0; i < Inventario.length; i++){
                if(Inventario[i].getNombre().equalsIgnoreCase(nombre)){
                    Inventario[i] = null;
                    return this.Inventario[i];
                }
            }
        }
        return null;
    }

    public Animales mostrardato(String nombre) {
        if (this.numeromascotas > 0) {
            for (int i = 0; i < Inventario.length; i++) {
                if (Inventario[i].getNombre().equalsIgnoreCase(nombre)) {
                    IO.println(Inventario[i].getNombre().toString());
                }
            }
        }
        return null;
    }



}
