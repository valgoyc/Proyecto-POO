package paquete.clases;

import javax.swing.JOptionPane;
import paquete.interfaz.Login;
import paquete.interfaz.Pantalla;


public class PruebaInterfaz 
{

    private static SistemaHotel SistemaHotel;
    
    public static void main(String[] args) {
          // 1. Crear el sistema antes de usarlo
        SistemaHotel sistema = new SistemaHotel();

        // 2. Inicializar habitaciones
        sistema.inicializarHabitacionesDefault();

        // 3. Registrar empleados y huéspedes de prueba
        Administrador admin = new Administrador("Administrador", "ab", "123", 555, "Pedro", "Gomez"); 
        Recepcionista recep = new Recepcionista("Recepcionista","bc","123",555,"Juan","Perez");
        sistema.registrarEmpleado(admin);
        sistema.registrarEmpleado(recep);

        sistema.registrarHuesped(
            new Huesped(12345678, "Juan", "Pérez", "999888777", "juan@email.com")
        );

        // 4. Ahora SÍ puedes abrir Pantalla enviándole el sistema
        Pantalla panta = new Pantalla(sistema);
        panta.setVisible(true);
        panta.pack();
        panta.setLocationRelativeTo(null);
    }
}
