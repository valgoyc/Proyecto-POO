package paquete.clases;

import java.util.Random;

public class Administrador extends Empleado implements Gestion, Identificador{
    private Empleado[] empleados;
    private Habitacion[] habitaciones;
    private Servicio[] servicios;

    // Contadores
    private int contEmpleados;
    private int contHabitaciones;
    private int contServicios;

    private String tipoEntidad;

    public Administrador(String rol, String usuario, String password, int dni, String nombres, String apellidos) {
        super(rol, usuario, password, dni, nombres, apellidos);
        empleados = new Empleado[100];
        habitaciones = new Habitacion[200];
        servicios = new Servicio[10];
        asignarId();

        contEmpleados = 0;
        contHabitaciones = 0;
        contServicios = 0;
        this.tipoEntidad = "EMPLEADO";
    }

    public void setTipoEntidad(String tipo) {
        this.tipoEntidad = tipo;
    }
    public String getTipoEntidad() {
        return tipoEntidad;
    }

    @Override
    public void asignarId() {
        Random rand= new Random(); 
        int num;
        num= rand.nextInt(10000, 99999);
        this.id = "ADMIN-"+num;
    }

    public Empleado[] getEmpleados() {
        return empleados;
    }

    public void setEmpleados(Empleado[] empleados) {
        this.empleados = empleados;
    }

    public Habitacion[] getHabitaciones() {
        return habitaciones;
    }

    public void setHabitaciones(Habitacion[] habitaciones) {
        this.habitaciones = habitaciones;
    }

    public Servicio[] getServicios() {
        return servicios;
    }

    public void setServicios(Servicio[] servicios) {
        this.servicios = servicios;
    }

    public int getContEmpleados() {
        return contEmpleados;
    }

    public void setContEmpleados(int contEmpleados) {
        this.contEmpleados = contEmpleados;
    }

    public int getContHabitaciones() {
        return contHabitaciones;
    }

    public void setContHabitaciones(int contHabitaciones) {
        this.contHabitaciones = contHabitaciones;
    }

    public int getContServicios() {
        return contServicios;
    }

    public void setContServicios(int contServicios) {
        this.contServicios = contServicios;
    }
    
    
    
    
    

    // MÉTODOS

    // METODOS DE GESTION -----------------------------------------------------------------------------------------------
    // EMPLEADOS ***********************
    public void gestionarEmpleados() {
        this.tipoEntidad = "EMPLEADO";
        System.out.println("Modo gestión: EMPLEADOS");
    }

    private void crearEmpleado(Empleado nuevo) {
        if (contEmpleados < empleados.length) {
            Random rand = new Random();
            int num = rand.nextInt(10000, 99999);
            nuevo.setId("EMP-" + num);
            
            empleados[contEmpleados++] = nuevo;
            System.out.println("Empleado creado: " + nuevo.getId());
        } else {
            System.out.println("Límite de empleados alcanzado");
        }
    }

    private void modificarEmpleado(String id, Object nuevoDato) {
        for (int i = 0; i < contEmpleados; i++) {
            if (empleados[i].getId().equals(id)) {
                if (nuevoDato instanceof String[]) {
                    String[] data = (String[]) nuevoDato;
                    empleados[i].setUsuario(data[0]);
                    empleados[i].setPassword(data[1]);
                }
                System.out.println("Empleado modificado: " + id);
                return;
            }
        }
        System.out.println("Empleado no encontrado");
    }


    private void eliminarEmpleado(String id) {
        for (int i = 0; i < contEmpleados; i++) {

            // CORREGIDO: comparación con equals()
            if (empleados[i].getId().equals(id)) {

                for (int j = i; j < contEmpleados - 1; j++)
                    empleados[j] = empleados[j + 1];

                contEmpleados--;
                System.out.println("Empleado eliminado: " + id);
                return;
            }
        }
        System.out.println("Empleado no encontrado");
    }

    // HABITACIONES ***************************
    public void gestionarHabitaciones() {
        this.tipoEntidad = "HABITACION";
        System.out.println("Modo gestión: HABITACIONES");
    }

    private void crearHabitacion(Habitacion h) {
        if (contHabitaciones < habitaciones.length) {
            habitaciones[contHabitaciones++] = h;
            System.out.println("Habitación creada: " + h.getId());
        } else {
            System.out.println("Límite de habitaciones alcanzado");
        }
    }

    private void modificarHabitacion(String id, Object nuevoDato) {
        for (int i = 0; i < contHabitaciones; i++) {

            // CORREGIDO
            if (habitaciones[i].getId().equals(id)) {

                if (nuevoDato instanceof Float) {
                    habitaciones[i].setPrecioXnoche((Float) nuevoDato);
                }

                System.out.println("Habitación modificada: " + id);
                return;
            }
        }
        System.out.println("Habitación no encontrada");
    }

    private void eliminarHabitacion(String id) {
        for (int i = 0; i < contHabitaciones; i++) {

            if (habitaciones[i].getId().equals(id)) {

                for (int j = i; j < contHabitaciones - 1; j++)
                    habitaciones[j] = habitaciones[j + 1];

                contHabitaciones--;
                System.out.println("Habitación eliminada: " + id);
                return;
            }
        }
        System.out.println("Habitación no encontrada");
    }

    // SERVICIOS ******************************
    public void gestionarServicios() {
        this.tipoEntidad = "SERVICIO";
        System.out.println("Modo gestión: SERVICIOS");
    }

    private void crearServicio(Servicio s) {
        if (contServicios < servicios.length) {
            servicios[contServicios++] = s;
            System.out.println("Servicio creado: " + s.getId());
        } else {
            System.out.println("Límite de servicios alcanzado");
        }
    }

    private void modificarServicio(String id, Object nuevoDato) {
        for (int i = 0; i < contServicios; i++) {
            if (servicios[i].getId().equals(id)) {
                if (nuevoDato instanceof String[]) {
                    String[] data = (String[]) nuevoDato;
                    servicios[i].setNombre(data[0]);
                    servicios[i].setPrecio(Float.parseFloat(data[1]));
                }
                System.out.println("Servicio modificado: " + id);
                return;
            }
        }
        System.out.println("Servicio no encontrado");
    }

    private void eliminarServicio(String id) {
        for (int i = 0; i < contServicios; i++) {
            if (servicios[i].getId().equals(id)) {
                for (int j = i; j < contServicios - 1; j++)
                    servicios[j] = servicios[j + 1];

                contServicios--;
                System.out.println("Servicio eliminado: " + id);
                return;
            }
        }
        System.out.println("Servicio no encontrado");
    }

    // -----------------------------------------------------------------------------------------------

    // M. DE INTERFAZ GESTIÓN
    @Override
    public void crear(Object entidad) {
        switch (tipoEntidad) {
            case "EMPLEADO":
                if (entidad instanceof Empleado)
                    crearEmpleado((Empleado) entidad);
                break;

            case "HABITACION":
                if (entidad instanceof Habitacion)
                    crearHabitacion((Habitacion) entidad);
                break;

            case "SERVICIO":
                if (entidad instanceof Servicio)
                    crearServicio((Servicio) entidad);
                break;
        }
    }

    @Override
    public void modificar(String id, Object nuevoDato) {
        switch (tipoEntidad) {
            case "EMPLEADO":
                modificarEmpleado(id, nuevoDato);
                break;

            case "HABITACION":
                modificarHabitacion(id, nuevoDato);
                break;

            case "SERVICIO":
                modificarServicio(id, nuevoDato);
                break;
        }
    }

    @Override
    public void eliminar(String id) {
        switch (tipoEntidad) {
            case "EMPLEADO":
                eliminarEmpleado(id);
                break;

            case "HABITACION":
                eliminarHabitacion(id);
                break;

            case "SERVICIO":
                eliminarServicio(id);
                break;
        }
    }


    // M. DE REPORTES FINALES -> VER INFO // -----------------------------------------------------------------------------------------------
    public void generarReportes() {
        System.out.println("\n--------------- REPORTE GENERAL ---------------");
        System.out.println("Total empleados: " + contEmpleados);
        System.out.println("Total habitaciones: " + contHabitaciones);
        System.out.println("Total servicios: " + contServicios);
        System.out.println("-------------------------------------------------\n");
    }

    public void generarInformes() {
        System.out.println("\n--------------- INFORME DETALLADO ---------------");
        System.out.println("Capacidad empleados: " + empleados.length);
        System.out.println("Registrados: " + contEmpleados);
        System.out.println("Disponibles: " + (empleados.length - contEmpleados));

        System.out.println("\nCapacidad habitaciones: " + habitaciones.length);
        System.out.println("Registradas: " + contHabitaciones);
        System.out.println("Disponibles: " + (habitaciones.length - contHabitaciones));

        System.out.println("\nCapacidad servicios: " + servicios.length);
        System.out.println("Registrados: " + contServicios);
        System.out.println("Disponibles: " + (servicios.length - contServicios));

        System.out.println("---------------------------------------------------\n");
    }
}