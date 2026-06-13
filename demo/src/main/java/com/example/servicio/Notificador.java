package com.example.servicio;

import com.example.entidad.Reserva;

public interface Notificador {
    // DIP, OCP y LSP: cualquier implementacion debe aceptar una Reserva valida y poder reemplazar a otra sin romper el flujo de reservas.
    void notificarReservaCreada(Reserva reserva);
}