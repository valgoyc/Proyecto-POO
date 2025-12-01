package paquete.clases;

import java.util.ArrayList;

public class SistemaHotel {
    private ArrayList<Empleado> empleados;
    private ArrayList<Huesped> huespedes;
    private ArrayList<Habitacion> habitaciones;
    private ArrayList<Servicio> servicios;
    private ArrayList<Reserva> reservaciones;
    private ArrayList<Estadia> estadias;

    public SistemaHotel() {
        empleados = new ArrayList<Empleado>();
        huespedes = new ArrayList<Huesped>();
        habitaciones = new ArrayList<Habitacion>();
        servicios = new ArrayList<Servicio>();
        reservaciones = new ArrayList<Reserva>();
        estadias = new ArrayList<Estadia>();
    }
    
    
    public void inicializarHabitacionesDefault() {
    // Simple
    registrarHabitacion(new Habitacion(101, 1, 80, "simple", "Limpia"));
    registrarHabitacion(new Habitacion(102, 1, 80, "simple", "Limpia"));
    registrarHabitacion(new Habitacion(103, 1, 80, "simple", "Limpia"));
    
    // Doble
    registrarHabitacion(new Habitacion(201, 2, 120, "doble", "Limpia"));
    registrarHabitacion(new Habitacion(202, 2, 120, "doble", "Limpia"));
    
    // Suite
    registrarHabitacion(new Habitacion(301, 4, 200, "suite", "Limpia"));
    }
    // MÉTODOS

    // Autenticar -----------------------------------------------------
    public Empleado autenticar(String usuario, String password) {
        for (Empleado emp : empleados) {
            if (emp.getUsuario().equals(usuario) && emp.getPassword().equals(password)) {
                System.out.println("Autenticación exitosa. Bienvenido " +  emp.getNombres());
                return emp;
            }
        }
        System.out.println("Credenciales incorrectas.");
        return null;
    }


    // AGREGAR A LOS ARRAYLIST -----------------------------------------------------
    public void registrarEmpleado(Empleado e) {
        empleados.add(e);
        System.out.println("Empleado registrado: " + e.getNombres());
    }

    public void registrarHuesped(Huesped h) {
        huespedes.add(h);
        System.out.println("Huésped registrado: " + h.getNombres());
    }

    public void registrarHabitacion(Habitacion hab) {
        habitaciones.add(hab);
        System.out.println("Habitación registrada: #" + hab.getNumHab());
    }

    public void registrarServicio(Servicio s) {
        servicios.add(s);
        System.out.println("Servicio registrado: " + s.getNombre());
    }

    public void registrarReserva(Reserva r) {
        reservaciones.add(r);
        System.out.println("Reservación registrada (ID: " + r.getId() + ")");
    }

    public void registrarEstadia(Estadia e) {
        estadias.add(e);
        System.out.println("Estadía registrada (ID: " + e.getId() + ")");
    }


    // BUSCAR -----------------------------------------------------
    public Empleado buscarEmpleadoPorId(String id) {
        if (id == null) return null;
        for (Empleado e : empleados) {
            if (e.getId() != null && e.getId().equals(id)) return e;
        }
        return null;
    }

    public Huesped buscarHuespedPorId(String id) {
        for (Huesped h : huespedes)
            if (h.getId().equals(id)) return h;
        return null;
    }

    public Huesped buscarHuespedPorDni(String id) {
        for (Huesped h : huespedes)
            if (h.getId().equals(id)) return h;
        return null;
    }

    public Habitacion buscarHabitacionPorId(String id) {
        for (Habitacion h : habitaciones)
            if (h.getId().equals(id)) return h;
        return null;
    }

    public Servicio buscarServicioPorId(String id) {
        for (Servicio s : servicios)
            if (s.getId().equals(id)) return s;
        return null;
    }

    public Reserva buscarReservaPorId(String id) {
        for (Reserva r : reservaciones)
            if (r.getId().equals(id)) return r;
        return null;
    }

    public Estadia buscarEstadiaPorId(String id) {
        for (Estadia e : estadias)
            if (e.getId().equals(id)) return e;
        return null;
    }

    // LOS METODOS DE INFORMACION GENERAL - REPORTES
    public void generarReporteOcupacion() {
        System.out.println("\n-------- REPORTE DE OCUPACIÓN --------");
        for (Habitacion h : habitaciones) {
            System.out.println("ID: " + h.getId() +
                    "\nNúmero: " + h.getNumHab() +
                    "\nTipo: " + h.getTipo() +
                    "\nEstado: " + h.getEstado());
        }
        System.out.println("---------------------------------------\n");
    }
    
    
    // ELIMINAR MÉTODOSSS
    public void eliminarEmpleado(String id) {
        Empleado e = buscarEmpleadoPorId(id);
        if (e != null) {
            empleados.remove(e);
            System.out.println("Empleado eliminado: " + e.getNombres());
        } else {
            System.out.println("Empleado con ID " + id + " no encontrado.");
        }
    }
    
    public boolean eliminarHuesped(String id) {
        Huesped h = buscarHuespedPorId(id);
        if (h != null) {
            huespedes.remove(h);
            return true;
        }
        return false;
    }
    
    public boolean eliminarHabitacion(String id) {
        Habitacion h = buscarHabitacionPorId(id);
        if (h != null) {
            habitaciones.remove(h);
            return true;
        }
        return false;
    }
    
    public boolean eliminarServicio(String id) {
        Servicio s = buscarServicioPorId(id);
        if (s != null) {
            servicios.remove(s);
            return true;
        }
        return false;
    }
    
    public void eliminarEstadia(String id) {
        Estadia e = buscarEstadiaPorId(id);
        if (e != null) {
            estadias.remove(e);
            System.out.println("Estadía eliminada: " + e.getId());
        }
    }
    
    public void eliminarReserva(String id) {
        Reserva r = buscarReservaPorId(id);
        if (r != null) {
            reservaciones.remove(r);
            System.out.println("Reserva eliminada: " + r.getId());
        }
    }
    
    // GETTERS Y SETTERS

    public ArrayList<Empleado> getEmpleados() {
        return empleados;
    }

    public void setEmpleados(ArrayList<Empleado> empleados) {
        this.empleados = empleados;
    }

    public ArrayList<Huesped> getHuespedes() {
        return huespedes;
    }

    public void setHuespedes(ArrayList<Huesped> huespedes) {
        this.huespedes = huespedes;
    }

    public ArrayList<Habitacion> getHabitaciones() {
        return habitaciones;
    }

    public void setHabitaciones(ArrayList<Habitacion> habitaciones) {
        this.habitaciones = habitaciones;
    }

    public ArrayList<Servicio> getServicios() {
        return servicios;
    }

    public void setServicios(ArrayList<Servicio> servicios) {
        this.servicios = servicios;
    }

    public ArrayList<Reserva> getReservaciones() {
        return reservaciones;
    }

    public void setReservaciones(ArrayList<Reserva> reservaciones) {
        this.reservaciones = reservaciones;
    }

    public ArrayList<Estadia> getEstadias() {
        return estadias;
    }

    public void setEstadias(ArrayList<Estadia> estadias) {
        this.estadias = estadias;
    }
    
    
    
    
    
    // METODOS DE GENERACION DE REPORTES

    public void generarReporteIngresos() {
        float totalHabitaciones = 0;
        float totalServicios = 0;

        for (Estadia e : estadias) {
            totalHabitaciones += e.calcularCostoHabitacion();
            totalServicios = totalServicios + e.calcularCostoServicios();
        }

        System.out.println("\n------ REPORTE DE INGRESOS ------");
        System.out.println("Ingresos por habitaciones: S/." + totalHabitaciones);
        System.out.println("Ingresos por servicios: S/." + totalServicios);
        System.out.println("TOTAL: S/." + (totalHabitaciones + totalServicios));
        System.out.println("------------------------------------\n");
    }

    public void generarReporteGeneral() {
        System.out.println("\n------------- REPORTE GENERAL DEL SISTEMA ACTUAL ------------- ");
        System.out.println("Empleados: " + empleados.size());
        System.out.println("Huéspedes: " + huespedes.size());
        System.out.println("Habitaciones: " + habitaciones.size());
        System.out.println("Servicios: " + servicios.size());
        System.out.println("Reservas: " + reservaciones.size());
        System.out.println("Estadías: " + estadias.size());
        System.out.println("----------------------------------------------------------------- \n");
    }
}