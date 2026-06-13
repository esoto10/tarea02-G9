package com.example.main;

import com.example.servicio.MemoriaReserva;
import com.example.servicio.NotificadorConsola;
import com.example.servicio.NotificadorMemoria;
import com.example.servicio.Notificador;
import com.example.servicio.ConsultaReservas;
import com.example.servicio.GestionReservas;
import com.example.servicio.PagoService;
import com.example.servicio.ReservaService;
import com.example.servicio.SecuenciaId;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        SecuenciaId secuenciaId = new SecuenciaId();
        MemoriaReserva memoriaReserva = new MemoriaReserva();
        Notificador notificador = crearNotificador(args);
        PagoService pagoService = new PagoService(secuenciaId);
        ReservaService reservaService = new ReservaService(memoriaReserva, secuenciaId, notificador, pagoService);
        // LSP: ReservaService depende de la abstraccion Notificador, por eso cualquier implementacion valida puede reemplazarse sin cambiar el flujo.
        ConsultaReservas consultaReservas = reservaService;
        GestionReservas gestionReservas = reservaService;

        try (Scanner scanner = new Scanner(System.in)) {
            new MenuConsola(consultaReservas, gestionReservas, scanner).ejecutar();
        }
    }

    private static Notificador crearNotificador(String[] args) {
        if (args.length > 0 && "memoria".equalsIgnoreCase(args[0])) {
            return new NotificadorMemoria();
        }

        return new NotificadorConsola();
    }
}