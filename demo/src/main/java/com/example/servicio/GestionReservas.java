package com.example.servicio;

import com.example.entidad.Reserva;

import java.time.LocalDate;
import java.time.LocalTime;

public interface GestionReservas {
    // Interface Segregation Principle (ISP): esta interfaz expone solo las operaciones de escritura necesarias para crear una reserva.
    Reserva registrarReserva(String nombre, String apellido, String correo, String telefono, String contrasena, String rol, int canchaSeleccionada, LocalDate fecha, LocalTime horaInicio, LocalTime horaFin, String metodoPago);

    // Interface Segregation Principle (ISP): esta interfaz expone solo la limpieza que usa la consola al salir.
    void limpiarMemoria();
}