package com.example.servicio;

import com.example.entidad.Cancha;
import com.example.entidad.Pago;
import com.example.entidad.Reserva;

import java.util.List;

public interface ConsultaReservas {
    // Interface Segregation Principle (ISP): esta interfaz expone solo operaciones de consulta para no obligar a usar metodos de escritura.
    List<Cancha> obtenerCanchas();

    // Interface Segregation Principle (ISP): esta interfaz expone solo las reservas que la vista necesita listar.
    List<Reserva> obtenerReservas();

    // Interface Segregation Principle (ISP): esta interfaz expone solo los pagos que la vista necesita listar.
    List<Pago> obtenerPagos();
}