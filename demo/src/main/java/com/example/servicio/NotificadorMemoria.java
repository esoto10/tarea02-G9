package com.example.servicio;

import com.example.entidad.Reserva;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class NotificadorMemoria implements Notificador {
    private final List<String> notificaciones = new ArrayList<>();

    @Override
    public void notificarReservaCreada(Reserva reserva) {
        String mensaje = "Reserva " + reserva.getIdReserva() + " creada para " + reserva.getUsuario().getNombreCompleto();
        notificaciones.add(mensaje);
    }

    public List<String> obtenerNotificaciones() {
        return Collections.unmodifiableList(notificaciones);
    }
}