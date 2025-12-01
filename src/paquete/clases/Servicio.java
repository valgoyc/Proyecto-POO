package paquete.clases;

public class Servicio {
    private static int contador = 1;
    private String Nombre;
    private float Precio;
    private String id;

    public Servicio(String nombre, float precio) {
        Nombre = nombre;
        Precio = precio;
        this.id = "SER-" + contador++;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String nombre) {
        Nombre = nombre;
    }

    public float getPrecio() {
        return Precio;
    }

    public void setPrecio(float precio) {
        Precio = precio;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    // MÉTODO
    public void calcularCosto()
    {
    }
}
