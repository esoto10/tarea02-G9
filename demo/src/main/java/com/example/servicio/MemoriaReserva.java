package com.example.servicio;

import com.example.entidad.Cancha;
import com.example.entidad.Horario;
import com.example.entidad.Pago;
import com.example.entidad.Reserva;
import com.example.entidad.Usuario;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MemoriaReserva {
    private final List<Usuario> usuarios = new ArrayList<>();
    private final List<Cancha> canchas = new ArrayList<>();
    private final List<Reserva> reservas = new ArrayList<>();
    private final List<Pago> pagos = new ArrayList<>();
    private final List<Horario> horarios = new ArrayList<>();

    public List<Usuario> getUsuarios() {
        return Collections.unmodifiableList(usuarios);
    }

    public List<Cancha> getCanchas() {
        return Collections.unmodifiableList(canchas);
    }

    public List<Reserva> getReservas() {
        return Collections.unmodifiableList(reservas);
    }

    public List<Pago> getPagos() {
        return Collections.unmodifiableList(pagos);
    }

    public List<Horario> getHorarios() {
        return Collections.unmodifiableList(horarios);
    }

    public void agregarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }

    public void agregarCancha(Cancha cancha) {
        canchas.add(cancha);
    }

    public void agregarReserva(Reserva reserva) {
        reservas.add(reserva);
    }

    public void agregarPago(Pago pago) {
        pagos.add(pago);
    }

    public void agregarHorario(Horario horario) {
        horarios.add(horario);
    }

    public void limpiar() {
        usuarios.clear();
        canchas.clear();
        reservas.clear();
        pagos.clear();
        horarios.clear();
    }
}