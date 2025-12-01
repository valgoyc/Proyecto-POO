package paquete.clases;

import java.time.LocalDate;
import java.util.Random;

public class Recepcionista extends Empleado implements Identificador
{
    private int contEmpleados;
    private Empleado[] empleados;
    private Huesped[] Huesped;
    private Servicio[] servicios;
    private int contHabitaciones;
    private int contServicios;

    private String tipoEntidad;
    
    public Recepcionista(String rol, String usuario, String password, int dni, String nombres, String apellidos) {
        super(rol, usuario, password, dni, nombres, apellidos);
        empleados = new Empleado[100];
        Huesped = new Huesped[20];
        servicios = new Servicio[10];
        asignarId();

        contEmpleados = 0;
        contHabitaciones = 0;
        contServicios = 0;
        this.tipoEntidad = "EMPLEADO";
    }

    @Override
    public void asignarId() 
    {
        Random rand= new Random(); 
        int num;
        num= rand.nextInt(10000, 99999);
        this.id = "RECEP-"+num;
    }
    //Datos del huesped 
    
    public Huesped buscarHuesped(SistemaHotel sistema, String idHuesped) {
        Huesped h = sistema.buscarHuespedPorId(idHuesped);
        if (h != null) {
            System.out.println("Huésped encontrado: " + h.getNombres() + " " + h.getApellidos());
        } else {
            System.out.println("Huésped no encontrado con ID: " + idHuesped);
        }
        return h;
    }
    
    public void registrarHuesped(SistemaHotel sistema, Huesped huesped) {
        sistema.registrarHuesped(huesped);
        System.out.println("Huésped registrado por el recepcionista: " + this.getNombres());
    }
    
    
    public void modificarHuesped(Huesped huesped, String nuevoTelefono, String nuevoEmail) {
        huesped.setTelefono(nuevoTelefono);
        huesped.setEmail(nuevoEmail);
        System.out.println("Datos del huésped actualizados por: " + this.getNombres());
        System.out.println("Nuevo teléfono: " + nuevoTelefono);
        System.out.println("Nuevo email: " + nuevoEmail);
    }

    //Check in y check out de un huesped; por coregir 
    
    public void realizarCheckIn(SistemaHotel sistema, Reserva reserva, Habitacion habitacion) {
        
                
        System.out.println("CHECK-IN REALIZADO por: " + this.getNombres());
        System.out.println("Huésped: " + reserva.getHuesped().getNombres() + " " + reserva.getHuesped().getApellidos());
        System.out.println("Habitación asignada: #" + habitacion.getNumHab());
        System.out.println("ID Estadía: ");
        System.out.println("Estado habitación: " + habitacion.getEstado());
    }
    
    public void realizarCheckOut(Estadia estadia) {
        System.out.println("CHECK-OUT REALIZADO por: " + this.getNombres());
        System.out.println("Costo total: S/. " + estadia.getCostoTotal());
    }
    
      
   
    
}
