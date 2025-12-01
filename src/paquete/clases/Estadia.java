package paquete.clases;

import paquete.interfaz.ReservaFrame;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Estadia {
    private String id;
    private Reserva reserva;
    private Map<Servicio, Integer> consumosServicios; // Servicio -> Cantidad consumida
    private int dias;
    private float costoHabitaciones, costoServicios, costoTotal;
    private boolean activa;

    public Estadia(Reserva reserva) {
        this.reserva = reserva;
        this.consumosServicios = new HashMap<>();
        this.activa = true;
        calcularDias();
    }

    // Método para agregar consumo de servicio
    public void agregarConsumo(Servicio servicio, int cantidad) {
        if (consumosServicios.containsKey(servicio)) {  
            int cantidadActual = consumosServicios.get(servicio);
            consumosServicios.put(servicio, cantidadActual + cantidad);
        } else {
            consumosServicios.put(servicio, cantidad);
        }
        calcularCostos();
    }

    // Calcular días de estadía
    public void calcularDias() {
        if (reserva != null) {
            this.dias = (int) ChronoUnit.DAYS.between(
                reserva.getFechaInicio(), 
                reserva.getFechaFin()
            );
        }
    }

    public float calcularCostoHabitacion() {
        if (reserva != null && reserva.getTipoHabitacion() != null) {
            this.costoHabitaciones = reserva.getTipoHabitacion().getPrecioXnoche() * dias;
            return this.costoHabitaciones;
        }
        return 0;
    }

    // Calcular costo de servicios
    public float calcularCostoServicios() {
        this.costoServicios = 0;
        for (Map.Entry<Servicio, Integer> entry : consumosServicios.entrySet()) {
            Servicio servicio = entry.getKey();
            int cantidad = entry.getValue();
            this.costoServicios += servicio.getPrecio() * cantidad;
        }
        return this.costoServicios;
    }

    // Calcular costo total
    public void calcularCostos() {
        calcularCostoHabitacion();
        calcularCostoServicios();
        this.costoTotal = this.costoHabitaciones + this.costoServicios;
    }

    // Getters y Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Reserva getReserva() {
        return reserva;
    }

    public void setReserva(Reserva reserva) {
        this.reserva = reserva;
    }

    public Map<Servicio, Integer> getConsumosServicios() {
        return consumosServicios;
    }

    public int getDias() {
        return dias;
    }

    public void setDias(int dias) {
        this.dias = dias;
    }

    public float getCostoHabitaciones() {
        return costoHabitaciones;
    }

    public float getCostoServicios() {
        return costoServicios;
    }

    public float getCostoTotal() {
        return costoTotal;
    }

    public boolean isActiva() {
        return activa;
    }

    public void setActiva(boolean activa) {
        this.activa = activa;
    }
    
    
}
