package fundamentosPoo;

public class Dueno {

    private String nombre;
    private String telefono;

    public Dueno(String nombre, String telefono) {
        this.nombre = nombre;
        this.telefono = telefono;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void mostrarInfo() {
        System.out.println("Dueño: " + nombre);
        System.out.println("Teléfono: " + telefono);
    }
}
