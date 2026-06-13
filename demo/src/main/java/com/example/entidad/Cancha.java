package com.example.entidad;

import java.math.BigDecimal;

public class Cancha {
    private final String idCancha;
    private final String nombre;
    private final String tipo;
    private final String ubicacion;
    private final BigDecimal precioPorHora;
    private final String estado;

    public Cancha(String idCancha, String nombre, String tipo, String ubicacion, BigDecimal precioPorHora, String estado) {
        this.idCancha = idCancha;
        this.nombre = nombre;
        this.tipo = tipo;
        this.ubicacion = ubicacion;
        this.precioPorHora = precioPorHora;
        this.estado = estado;
    }

    public String getIdCancha() {
        return idCancha;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public BigDecimal getPrecioPorHora() {
        return precioPorHora;
    }

    public String getEstado() {
        return estado;
    }

    @Override
    public String toString() {
        return "Cancha{" +
                "idCancha='" + idCancha + '\'' +
                ", nombre='" + nombre + '\'' +
                ", tipo='" + tipo + '\'' +
                ", ubicacion='" + ubicacion + '\'' +
                ", precioPorHora=" + precioPorHora +
                ", estado='" + estado + '\'' +
                '}';
    }
}