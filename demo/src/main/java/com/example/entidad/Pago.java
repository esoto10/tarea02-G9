package com.example.entidad;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Pago {
    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private final String idPago;
    private final BigDecimal monto;
    private final LocalDateTime fechaPago;
    private final String metodoPago;
    private final String estadoPago;
    private final Reserva reserva;

    public Pago(String idPago, BigDecimal monto, LocalDateTime fechaPago, String metodoPago, String estadoPago, Reserva reserva) {
        this.idPago = idPago;
        this.monto = monto;
        this.fechaPago = fechaPago;
        this.metodoPago = metodoPago;
        this.estadoPago = estadoPago;
        this.reserva = reserva;
    }

    public String getIdPago() {
        return idPago;
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public LocalDateTime getFechaPago() {
        return fechaPago;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public String getEstadoPago() {
        return estadoPago;
    }

    public Reserva getReserva() {
        return reserva;
    }

    @Override
    public String toString() {
        return "Pago{" +
                "idPago='" + idPago + '\'' +
                ", monto=" + monto +
                ", fechaPago=" + fechaPago.format(FORMATO) +
                ", metodoPago='" + metodoPago + '\'' +
                ", estadoPago='" + estadoPago + '\'' +
                ", reserva=" + reserva.getIdReserva() +
                '}';
    }
}