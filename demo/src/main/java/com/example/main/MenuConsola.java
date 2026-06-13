package com.example.main;

import com.example.entidad.Cancha;
import com.example.entidad.Pago;
import com.example.entidad.Reserva;
import com.example.servicio.ConsultaReservas;
import com.example.servicio.GestionReservas;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Scanner;

public class MenuConsola {
    private final ConsultaReservas consultaReservas;
    private final GestionReservas gestionReservas;
    private final Scanner scanner;

    public MenuConsola(ConsultaReservas consultaReservas, GestionReservas gestionReservas, Scanner scanner) {
        this.consultaReservas = consultaReservas;
        this.gestionReservas = gestionReservas;
        this.scanner = scanner;
    }

    // Dependency Inversion Principle (DIP): la consola depende de abstracciones pequenas en lugar de depender de la clase concreta.
    public void ejecutar() {
        boolean salir = false;

        while (!salir) {
            imprimirMenu();
            String opcion = scanner.nextLine().trim();

            try {
                switch (opcion) {
                    case "1" -> crearReserva();
                    case "2" -> listarReservas();
                    case "3" -> listarPagos();
                    case "4" -> salir = true;
                    default -> System.out.println("Opcion no valida.");
                }
            } catch (RuntimeException ex) {
                System.out.println("Error: " + ex.getMessage());
            }
        }

        gestionReservas.limpiarMemoria();
        System.out.println("Memoria liberada correctamente.");
    }

    // Single Responsibility Principle (SRP): este metodo solo muestra el menu de opciones.
    private void imprimirMenu() {
        System.out.println();
        System.out.println("=== Sistema de Reserva de Cancha de Futbol ===");
        System.out.println("1. Registrar reserva");
        System.out.println("2. Listar reservas");
        System.out.println("3. Listar pagos");
        System.out.println("4. Salir");
        System.out.print("Seleccione una opcion: ");
    }

    // Single Responsibility Principle (SRP), Interface Segregation Principle (ISP) y Dependency Inversion Principle (DIP): este metodo solo recoge datos y delega la creacion a la abstraccion correspondiente.
    private void crearReserva() {
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine().trim();

        System.out.print("Apellido: ");
        String apellido = scanner.nextLine().trim();

        System.out.print("Correo: ");
        String correo = scanner.nextLine().trim();

        System.out.print("Telefono: ");
        String telefono = scanner.nextLine().trim();

        System.out.print("Contrasena: ");
        String contrasena = scanner.nextLine().trim();

        System.out.print("Rol (cliente/administrador): ");
        String rol = scanner.nextLine().trim();

        mostrarCanchas(consultaReservas.obtenerCanchas());
        System.out.print("Seleccione la cancha: ");
        int canchaSeleccionada = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Fecha (yyyy-MM-dd): ");
        LocalDate fecha = LocalDate.parse(scanner.nextLine().trim());

        System.out.print("Hora inicio (HH:mm): ");
        LocalTime horaInicio = LocalTime.parse(scanner.nextLine().trim());

        System.out.print("Hora fin (HH:mm): ");
        LocalTime horaFin = LocalTime.parse(scanner.nextLine().trim());

        System.out.print("Metodo de pago (efectivo/transferencia/tarjeta): ");
        String metodoPago = scanner.nextLine().trim();

        Reserva reserva = gestionReservas.registrarReserva(nombre, apellido, correo, telefono, contrasena, rol, canchaSeleccionada, fecha, horaInicio, horaFin, metodoPago);
        System.out.println("Reserva registrada correctamente.");
        System.out.println(reserva);
    }

    // Single Responsibility Principle (SRP) e Interface Segregation Principle (ISP): este metodo solo presenta el listado de reservas obtenido por consulta.
    private void listarReservas() {
        List<Reserva> reservas = consultaReservas.obtenerReservas();
        if (reservas.isEmpty()) {
            System.out.println("No existen reservas registradas.");
            return;
        }

        System.out.println("--- Reservas ---");
        reservas.forEach(System.out::println);
    }

    // Single Responsibility Principle (SRP) e Interface Segregation Principle (ISP): este metodo solo presenta el listado de pagos obtenido por consulta.
    private void listarPagos() {
        List<Pago> pagos = consultaReservas.obtenerPagos();
        if (pagos.isEmpty()) {
            System.out.println("No existen pagos registrados.");
            return;
        }

        System.out.println("--- Pagos ---");
        pagos.forEach(System.out::println);
    }

    // Single Responsibility Principle (SRP): este metodo solo formatea el catalogo de canchas para mostrarlo al usuario.
    private void mostrarCanchas(List<Cancha> canchas) {
        System.out.println("--- Canchas disponibles ---");
        for (int i = 0; i < canchas.size(); i++) {
            Cancha cancha = canchas.get(i);
            System.out.println((i + 1) + ". " + cancha.getNombre() + " | " + cancha.getTipo() + " | " + cancha.getUbicacion() + " | S/" + cancha.getPrecioPorHora());
        }
    }
}