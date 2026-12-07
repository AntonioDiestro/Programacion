public class Satelites extends Astros {
    protected double distancia_al_planeta;
    protected double orbita_planetaria;
    protected String planeta_al_que_pertenece;

    public Satelites(double distancia_al_planeta, double orbita_planetaria, String planeta_al_que_pertenece,
                     double radio_ecuatorial, double rotacion, double masa, double temperatura_media, double gravedad) {
        super(radio_ecuatorial, rotacion, masa, temperatura_media, gravedad);
        this.distancia_al_planeta = distancia_al_planeta;
        this.orbita_planetaria = orbita_planetaria;
        this.planeta_al_que_pertenece = planeta_al_que_pertenece;
    }

    public double getDistancia_al_planeta() {
        return distancia_al_planeta;
    }

    public double getOrbita_planetaria() {
        return orbita_planetaria;
    }

    public String getPlaneta_al_que_pertenece() {
        return planeta_al_que_pertenece;
    }


    public String muestra() {
        return super.toString() + this.toString();
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("Distancia al planeta: ").append(this.distancia_al_planeta).append("\n");
        sb.append("Orbita planetaria: ").append(this.orbita_planetaria).append("\n");
        sb.append("Planeta al que pertenece: ").append(this.planeta_al_que_pertenece).append("\n");
        return sb.toString();

    }
}
