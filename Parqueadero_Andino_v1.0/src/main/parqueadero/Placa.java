package edu.eseit.parqueadero;

import java.util.regex.Pattern;

/** Validación y normalización de placas colombianas (formato simplificado). */
public final class Placa {
    private static final Pattern CARRO = Pattern.compile("^[A-Z]{3}[0-9]{3}$");
    private static final Pattern MOTO = Pattern.compile("^[A-Z]{3}[0-9]{2}[A-Z0-9]$");

    private Placa() { }

    /** Quita espacios de los extremos y pasa a mayúsculas. */
    public static String normalizar(String placa) {
        if (placa == null) {
            throw new IllegalArgumentException("La placa es obligatoria");
        }
        return placa.trim().toUpperCase();
    }

    /** Devuelve la placa normalizada o lanza IllegalArgumentException si no cumple el formato del tipo. */
    public static String validar(String placa, TipoVehiculo tipo) {
        String p = normalizar(placa);
        Pattern patron = (tipo == TipoVehiculo.CARRO) ? CARRO : MOTO;
        if (!patron.matcher(p).matches()) {
            throw new IllegalArgumentException("Placa inválida para " + tipo + ": " + p);
        }
        return p;
    }
}
