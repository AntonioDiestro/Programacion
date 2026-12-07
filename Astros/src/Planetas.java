public class Planetas extends Astros {
    protected double distancia_al_sol;
    protected double orbita_al_sol;
    protected boolean tiene_satelites;

    public Planetas(double distancia_al_sol, double orbita_al_sol, boolean tiene_satelites,
    double radio_ecuatorial, double rotacion, double masa, double temperatura_media, double gravedad) {
        super(radio_ecuatorial, rotacion, masa, temperatura_media, gravedad);
        this.distancia_al_sol = distancia_al_sol;
        this.orbita_al_sol = orbita_al_sol;
        this.tiene_satelites = tiene_satelites;
    }

    public String muestra() {
        return super.toString() + this.toString();
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("Distancia al sol: ").append(this.distancia_al_sol).append("\n");
        sb.append("Orbita al sol: ").append(this.orbita_al_sol).append("\n");
        sb.append("¿Tiene Satelites?: ").append(this.tiene_satelites).append("\n");
        return sb.toString();

    }

}
