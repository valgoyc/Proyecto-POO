package paquete.clases;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Reserva {
    private String id;
    private Huesped huesped;
    private Habitacion tipoHabitacion;
    private LocalDate fechaInicio,fechaFin;
    private boolean disponbilidad;
    private Estadia estadia;

    public Reserva(Huesped huesped, Habitacion tipoHabitacion, LocalDate fechaInicio, LocalDate fechaFin, boolean disponbilidad, Estadia estadia) {
        this.huesped = huesped;
        this.tipoHabitacion = tipoHabitacion;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.disponbilidad = disponbilidad;
        this.estadia = estadia;
    }

    public Huesped getHuesped() {
        return huesped;
    }

    public void setHuesped(Huesped huesped) {
        this.huesped = huesped;
    }

    public Habitacion getTipoHabitacion() {
        return tipoHabitacion;
    }

    public void setTipoHabitacion(Habitacion tipoHabitacion) {
        this.tipoHabitacion = tipoHabitacion;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public LocalDate getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(LocalDate fechaFin) {
        this.fechaFin = fechaFin;
    }

    public boolean isDisponbilidad() {
        return disponbilidad;
    }

    public void setDisponbilidad(boolean disponbilidad) {
        this.disponbilidad = disponbilidad;
    }

    public Estadia getEstadia() {
        return estadia;
    }

    public void setEstadia(Estadia estadia) {
        this.estadia = estadia;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
}
