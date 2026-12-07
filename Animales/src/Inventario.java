public class Inventario {

    Animales[] Inventario = new Animales[10];
    private int numeromascotas;



    public Animales getMascotapornombre(String nombre) {
        if (numeromascotas > 0){
            for(int i = 0; i < Inventario.length; i++){
                if(Inventario[i].getNombre().equalsIgnoreCase(nombre)){
                    return this.Inventario[i];
                }
            }
        }
return null;
    }


}
