package com.example.entidad;

import java.time.DayOfWeek;
import java.time.LocalTime;

public class Horario {
    private final String idHorario;
    private final DayOfWeek diaSemana;
    private final LocalTime horaApertura;
    private final LocalTime horaCierre;
    private final Cancha cancha;

    public Horario(String idHorario, DayOfWeek diaSemana, LocalTime horaApertura, LocalTime horaCierre, Cancha cancha) {
        this.idHorario = idHorario;
        this.diaSemana = diaSemana;
        this.horaApertura = horaApertura;
        this.horaCierre = horaCierre;
        this.cancha = cancha;
    }

    public String getIdHorario() {
        return idHorario;
    }

    public DayOfWeek getDiaSemana() {
        return diaSemana;
    }

    public LocalTime getHoraApertura() {
        return horaApertura;
    }

    public LocalTime getHoraCierre() {
        return horaCierre;
    }

    public Cancha getCancha() {
        return cancha;
    }

    public boolean estaDentroDelHorario(LocalTime inicio, LocalTime fin) {
        return !inicio.isBefore(horaApertura) && !fin.isAfter(horaCierre);
    }

    @Override
    public String toString() {
        return "Horario{" +
                "idHorario='" + idHorario + '\'' +
                ", diaSemana=" + diaSemana +
                ", horaApertura=" + horaApertura +
                ", horaCierre=" + horaCierre +
                ", cancha=" + cancha.getNombre() +
                '}';
    }
}