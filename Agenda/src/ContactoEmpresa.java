public class ContactoEmpresa extends Contacto{
    protected String paginaweb;

    public ContactoEmpresa(String nombre, int telefono, String paginaweb) {
        super(nombre, telefono);
        this.paginaweb = paginaweb;
    }

    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append("Nombre: ").append(this.nombre).append("\n");
        sb.append("Telefono: ").append(this.telefono).append("\n");
        sb.append("Pagina web: ").append(this.paginaweb).append("\n");
        return sb.toString();
    }
}
