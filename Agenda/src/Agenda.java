import java.time.LocalDate;

public class Agenda {
    protected String nombre;
    protected int Contactosactuales;
    protected Contacto[] Agenda;

    public Agenda(String nombre) {
        this.nombre = nombre;
        this.Contactosactuales = 0;
        this.Agenda = new Contacto[100];

    }

    public void NuevoContactoPersona(String nombre, int telefono, LocalDate fecha_cumple){
        for (int i=0; i < Agenda.length; i++ ){
            if (Agenda[i] != null && Agenda[i].getNombre().equals(nombre)){
                IO.println("Nombre ya en uso");
                break;
            }
            if (Agenda[i] != null && Agenda[i].getTelefono() == telefono){
                IO.println("Nombre ya en uso");
                break;
            }
        }
        Agenda[Contactosactuales] = new ContactoPersona(nombre, telefono, fecha_cumple);
        Contactosactuales++;
    }

    public void NuevoContactoEmpresa(String nombre, int telefono, String paginaweb){
        for (int i=0; i < Agenda.length; i++ ){
            if (Agenda[i] != null && Agenda[i].getNombre().equals(nombre)){
                IO.println("Nombre ya en uso");
                break;
            }
            if (Agenda[i] != null && Agenda[i].getTelefono() == telefono){
                IO.println("Telefono ya en uso");
                break;
            }
        }
        Agenda[Contactosactuales] = new ContactoEmpresa(nombre, telefono, paginaweb);
        Contactosactuales++;
    }

    public void BuscarContacto(String nombre) {
        int posicion = 0;
        for (int i = 0; i < Agenda.length; i++) {
            if (Agenda[i] != null && Agenda[i].getNombre().equals(nombre)) {
                IO.println("El contacto esta en la posicion " + posicion);
                IO.println(Agenda[i].toString());
                break;
            }
            posicion++;
        }
    }

    public void SiExiste(String nombre) {
        for (int i = 0; i < Agenda.length; i++) {
            if (Agenda[i] != null && Agenda[i].getNombre().equals(nombre)) {
                IO.println("Si existe");
                return;
            }
        }
    IO.println("No existe");
    }

    public void BorrarContacto(String nombre) {
        for (int i = 0; i < Agenda.length; i++) {
            if (Agenda[i] != null && Agenda[i].getNombre().equals(nombre)) {
                Agenda[i] = null;
                IO.println("Contacto eliminado");
                return;
            }
        }
        IO.println("No existe");
    }

    public void MostrarAgenda() {
        for (int i = 0; i < Agenda.length; i++) {
            if (Agenda[i] != null) {
                IO.println(Agenda[i].toString());
            }
        }
    }


}
