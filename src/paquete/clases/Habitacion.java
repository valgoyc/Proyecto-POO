package paquete.clases;

public class Habitacion{
    private static int contador = 100;
    private int numHab,capaciMax;
    private float precioXnoche;
    private String tipo,estado;
    private String id;

    public Habitacion(int numHab, int capaciMax, float precioXnoche, String tipo, String estado) {
        contador++;
        this.numHab = numHab;
        this.capaciMax = capaciMax;
        this.precioXnoche = precioXnoche;
        this.tipo = tipo;
        this.id = "HAB-" + numHab;
        this.estado = estado;
    }
    public Habitacion(float precioXnoche) {
        this.numHab = contador++;
        this.capaciMax = 2; // valor por defecto
        this.precioXnoche = precioXnoche;
        this.tipo = "simple"; // tipo por defecto
        this.estado = "Limpia"; // estado por defecto
        this.id = "HAB-" + numHab;
    }

    public int getNumHab() {
        return numHab;
    }

    public void setNumHab(int numHab) {
        this.numHab = numHab;
    }

    public int getCapaciMax() {
        return capaciMax;
    }

    public void setCapaciMax(int capaciMax) {
        this.capaciMax = capaciMax;
    }

    public float getPrecioXnoche() {
        return precioXnoche;
    }

    public void setPrecioXnoche(float precioXnoche) {
        this.precioXnoche = precioXnoche;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    //  MÉTODOS
    public void asignarPrecioHabi() {
        switch (tipo.toLowerCase()) {
            case "simple":
                precioXnoche = 80;
                break;
            case "doble":
                precioXnoche = 120;
                break;
            case "suite":
                precioXnoche = 200;
                break;
            default:
                System.out.println("Tipo de habitación no válido");
                return;
        }
        System.out.println("Precio asignado a habitación " + id + ": S/ " + precioXnoche);
    }

    public void obtenerPrecio() {
        System.out.println("Precio de la habitación " + id + ": S/ " + precioXnoche);
    }

    public void cambiarEstado(String nuevoEstado) {
        if (nuevoEstado.equalsIgnoreCase("Limpia") ||
                nuevoEstado.equalsIgnoreCase("Sucia") ||
                nuevoEstado.equalsIgnoreCase("En Limpieza")) {

            this.estado = nuevoEstado;
            System.out.println("Estado actualizado: " + id + " → " + nuevoEstado);
        } else {
            System.out.println("Estado inválido. Estados válidos: Limpia, Sucia, En Limpieza.");
        }
    }

    @Override
    public String toString() {
        return "Habitacion " + id + ":" +
                "\nTipo: " + tipo +
                "\nCapacidad: " + capaciMax +
                "\nPrecio: S/" + precioXnoche +
                "\nEstado: " + estado;
    }
}
