package edu.eseit.parqueadero;

import java.time.Duration;
import java.time.Instant;

/** Reloj controlable para las pruebas: el tiempo solo avanza cuando la prueba lo dice. */
class RelojFalso implements Reloj {
    private Instant ahora = Instant.parse("2026-03-10T08:00:00Z");

    @Override
    public Instant ahora() {
        return ahora;
    }

    void avanzarMinutos(long minutos) {
        ahora = ahora.plus(Duration.ofMinutes(minutos));
    }

    void avanzarSegundos(long segundos) {
        ahora = ahora.plus(Duration.ofSeconds(segundos));
    }
}
