package com.example.servicio;

import com.example.entidad.Pago;
import com.example.entidad.Reserva;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class PagoService {
    private final SecuenciaId secuenciaId;

    public PagoService(SecuenciaId secuenciaId) {
        this.secuenciaId = secuenciaId;
    }

    // Single Responsibility Principle (SRP): este metodo solo crea el pago inicial asociado a una reserva.
    public Pago registrarPagoInicial(Reserva reserva, BigDecimal monto, String metodoPago) {
        return new Pago(secuenciaId.siguiente("PAG"), monto, LocalDateTime.now(), metodoPago, "PAGADO", reserva);
    }
}