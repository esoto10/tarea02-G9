package com.example.entidad;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Reserva {
    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final DateTimeFormatter FORMATO_HORA = DateTimeFormatter.ofPattern("HH:mm");

    private final String idReserva;
    private final LocalDate fecha;
    private final LocalTime horaInicio;
    private final LocalTime horaFin;
    private final String estado;
    private final Usuario usuario;
    private final Cancha cancha;

    public Reserva(String idReserva, LocalDate fecha, LocalTime horaInicio, LocalTime horaFin, String estado, Usuario usuario, Cancha cancha) {
        this.idReserva = idReserva;
        this.fecha = fecha;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
        this.estado = estado;
        this.usuario = usuario;
        this.cancha = cancha;
    }

    public String getIdReserva() {
        return idReserva;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public LocalTime getHoraInicio() {
        return horaInicio;
    }

    public LocalTime getHoraFin() {
        return horaFin;
    }

    public String getEstado() {
        return estado;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public Cancha getCancha() {
        return cancha;
    }

    public boolean seSuperponeCon(Reserva otraReserva) {
        if (!fecha.equals(otraReserva.fecha)) {
            return false;
        }
        return horaInicio.isBefore(otraReserva.horaFin) && horaFin.isAfter(otraReserva.horaInicio);
    }

    @Override
    public String toString() {
        return "Reserva{" +
                "idReserva='" + idReserva + '\'' +
                ", fecha=" + fecha.format(FORMATO_FECHA) +
                ", horaInicio=" + horaInicio.format(FORMATO_HORA) +
                ", horaFin=" + horaFin.format(FORMATO_HORA) +
                ", estado='" + estado + '\'' +
                ", usuario=" + usuario.getNombreCompleto() +
                ", cancha=" + cancha.getNombre() +
                '}';
    }
}