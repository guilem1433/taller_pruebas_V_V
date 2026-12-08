package edu.eseit.parqueadero;

import java.time.Instant;

/** Fuente de la hora actual. Se inyecta para poder controlar el tiempo en las pruebas. */
public interface Reloj {
    Instant ahora();
}
