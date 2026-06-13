package com.example.servicio;

import com.example.entidad.Reserva;

public class NotificadorConsola implements Notificador {
    @Override
    public void notificarReservaCreada(Reserva reserva) {
        System.out.println("Notificacion: la reserva " + reserva.getIdReserva() + " fue creada correctamente para " + reserva.getUsuario().getNombreCompleto());
    }
}