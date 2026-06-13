package com.example.servicio;

import com.example.entidad.Cancha;
import com.example.entidad.Pago;
import com.example.entidad.Reserva;
import com.example.entidad.Usuario;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class ReservaService implements ConsultaReservas, GestionReservas {
    private final MemoriaReserva memoriaReserva;
    private final SecuenciaId secuenciaId;
    private final Notificador notificador;
    private final PagoService pagoService;

    public ReservaService(MemoriaReserva memoriaReserva, SecuenciaId secuenciaId, Notificador notificador, PagoService pagoService) {
        this.memoriaReserva = memoriaReserva;
        this.secuenciaId = secuenciaId;
        this.notificador = notificador;
        this.pagoService = pagoService;
        cargarDatosIniciales();
    }

    // Single Responsibility Principle (SRP) e Interface Segregation Principle (ISP): este metodo solo expone el catalogo de canchas a los clientes que lo necesitan.
    public List<Cancha> obtenerCanchas() {
        return memoriaReserva.getCanchas();
    }

    // Single Responsibility Principle (SRP) e Interface Segregation Principle (ISP): este metodo solo expone las reservas a quienes solo necesitan consulta.
    public List<Reserva> obtenerReservas() {
        return memoriaReserva.getReservas();
    }

    // Single Responsibility Principle (SRP) e Interface Segregation Principle (ISP): este metodo solo expone los pagos a quienes solo necesitan consulta.
    public List<Pago> obtenerPagos() {
        return memoriaReserva.getPagos();
    }

    // Single Responsibility Principle (SRP), Interface Segregation Principle (ISP) y Dependency Inversion Principle (DIP): coordina la reserva sin obligar a los clientes a conocer mas metodos de los necesarios.
    public Reserva registrarReserva(String nombre, String apellido, String correo, String telefono, String contrasena, String rol, int canchaSeleccionada, LocalDate fecha, LocalTime horaInicio, LocalTime horaFin, String metodoPago) {
        if (canchaSeleccionada < 1 || canchaSeleccionada > memoriaReserva.getCanchas().size()) {
            throw new IllegalArgumentException("La cancha seleccionada no existe.");
        }

        Cancha cancha = memoriaReserva.getCanchas().get(canchaSeleccionada - 1);
        validarDisponibilidad(cancha, fecha, horaInicio, horaFin);

        Usuario usuario = new Usuario(secuenciaId.siguiente("USU"), nombre, apellido, correo, telefono, contrasena, rol);
        Reserva reserva = new Reserva(secuenciaId.siguiente("RES"), fecha, horaInicio, horaFin, "RESERVADA", usuario, cancha);
        Pago pago = pagoService.registrarPagoInicial(reserva, calcularMonto(cancha, horaInicio, horaFin), metodoPago);

        memoriaReserva.agregarUsuario(usuario);
        memoriaReserva.agregarReserva(reserva);
        memoriaReserva.agregarPago(pago);

        // Open/Closed Principle (OCP): el servicio puede extenderse con otro notificador sin cambiar el flujo de reserva.
        notificador.notificarReservaCreada(reserva);
        return reserva;
    }

    // Single Responsibility Principle (SRP) e Interface Segregation Principle (ISP): este metodo solo limpia el estado temporal que la consola necesita reutilizar.
    public void limpiarMemoria() {
        memoriaReserva.limpiar();
    }

    // Single Responsibility Principle (SRP): la validacion de choques de horario queda aislada en un unico metodo.
    private void validarDisponibilidad(Cancha cancha, LocalDate fecha, LocalTime horaInicio, LocalTime horaFin) {
        Reserva candidata = new Reserva("TEMP", fecha, horaInicio, horaFin, "TEMPORAL", null, cancha);
        boolean ocupada = memoriaReserva.getReservas().stream()
                .filter(reserva -> reserva.getCancha().getIdCancha().equals(cancha.getIdCancha()))
                .anyMatch(reserva -> reserva.seSuperponeCon(candidata));

        if (ocupada) {
            throw new IllegalStateException("La cancha ya tiene una reserva en ese horario.");
        }
    }

    // Single Responsibility Principle (SRP): el calculo del monto se mantiene separado de la coordinacion de la reserva.
    private BigDecimal calcularMonto(Cancha cancha, LocalTime horaInicio, LocalTime horaFin) {
        long minutos = java.time.Duration.between(horaInicio, horaFin).toMinutes();
        BigDecimal horas = BigDecimal.valueOf(minutos).divide(BigDecimal.valueOf(60), 2, java.math.RoundingMode.HALF_UP);
        return cancha.getPrecioPorHora().multiply(horas);
    }

    // Single Responsibility Principle (SRP): la carga inicial de datos queda aislada del flujo principal de negocio.
    private void cargarDatosIniciales() {
        if (!memoriaReserva.getCanchas().isEmpty()) {
            return;
        }

        // Single Responsibility Principle (SRP): esta clase coordina reservas; la carga inicial de datos es solo para el ejemplo de consola.
        memoriaReserva.agregarCancha(new Cancha("CAN-001", "Cancha Central", "futbol 7", "Zona Norte", new BigDecimal("40.00"), "disponible"));
        memoriaReserva.agregarCancha(new Cancha("CAN-002", "Cancha Verde", "fulbito", "Zona Sur", new BigDecimal("30.00"), "disponible"));
        memoriaReserva.agregarCancha(new Cancha("CAN-003", "Cancha Max", "futbol 11", "Zona Este", new BigDecimal("60.00"), "disponible"));

        // Interface Segregation Principle (ISP) y Dependency Inversion Principle (DIP): el menu consume una interfaz pequena y el servicio depende de abstracciones simples.
    }
}