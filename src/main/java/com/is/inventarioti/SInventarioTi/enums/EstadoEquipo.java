package com.is.inventarioti.SInventarioTi.enums;

public enum EstadoEquipo {
    Disponible("Disponible"),Asignado("Asignado"),En_Reparacion("En Reparacion"),De_Baja("De Baja");

    private final String valor;

    EstadoEquipo(String valor) {
        this.valor = valor;
    }

    public String getValor() {
        return valor;
    }

    // Método para convertir texto a enum
    public static EstadoEquipo fromValor(String valor) {
        for (EstadoEquipo e : values()) {
            if (e.valor.equalsIgnoreCase(valor)) {
                return e;
            }
        }
        throw new IllegalArgumentException("Estado inválido: " + valor);
    }
}
