package edu.eseit.parqueadero;

import java.time.Instant;

/** Reloj real del sistema. */
public class RelojSistema implements Reloj {
    @Override
    public Instant ahora() {
        return Instant.now();
    }
}
