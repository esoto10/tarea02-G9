package com.example.servicio;

import java.util.HashMap;
import java.util.Map;

public class SecuenciaId {
    private final Map<String, Integer> secuencias = new HashMap<>();

    public synchronized String siguiente(String prefijo) {
        int valor = secuencias.getOrDefault(prefijo, 0) + 1;
        secuencias.put(prefijo, valor);
        return String.format("%s-%03d", prefijo, valor);
    }
}