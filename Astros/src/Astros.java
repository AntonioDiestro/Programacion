public abstract class Astros{

    protected double radio_ecuatorial;
    protected double rotacion;
    protected double masa;
    protected double temperatura_media;
    protected double gravedad;

    public Astros(double radio_ecuatorial, double rotacion, double masa, double temperatura_media, double gravedad) {
        this.radio_ecuatorial = radio_ecuatorial;
        this.rotacion = rotacion;
        this.masa = masa;
        this.temperatura_media = temperatura_media;
        this.gravedad = gravedad;
    }

    public double getRadio_ecuatorial() {
        return radio_ecuatorial;
    }


    public double getRotacion() {
        return rotacion;
    }


    public double getMasa() {
        return masa;
    }


    public double getTemperatura_media() {
        return temperatura_media;
    }


    public double getGravedad() {
        return gravedad;
    }

    public abstract String muestra();

    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append("Radio ecuatorial: ").append(this.radio_ecuatorial).append("\n");
        sb.append("Rotacion: ").append(this.rotacion).append("\n");
        sb.append("Masa: ").append(this.masa).append("\n");
        sb.append("Temperatura media: ").append(this.temperatura_media).append("\n");
        sb.append("Gravedad: ").append(this.gravedad).append("\n");
        return sb.toString();
    }
}
