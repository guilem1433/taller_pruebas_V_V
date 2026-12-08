package edu.eseit.parqueadero;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/** Ejemplo de dos pruebas. Bórrelo o úselo de guía; sus pruebas van en clases nuevas. */
class EjemploTest {

    @Test
    void unitaria_dentroDeLaToleranciaNoCobra() {
        assertEquals(0, Tarifario.cobroPermanencia(TipoVehiculo.CARRO, 10, false, false));
    }

    @Test
    void integracion_elPrimerTicketSeLlamaT0001() {
        RelojFalso reloj = new RelojFalso();
        ParqueaderoServicio servicio = new ParqueaderoServicio(reloj, new RepositorioEnMemoria(), 2, 1);
        Ticket t = servicio.registrarIngreso("ABC123", TipoVehiculo.CARRO, false);
        assertEquals("T-0001", t.getId());
    }
}
