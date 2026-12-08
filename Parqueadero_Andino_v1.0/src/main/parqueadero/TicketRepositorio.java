package edu.eseit.parqueadero;

import java.util.List;
import java.util.Optional;

/** Almacén de tickets. */
public interface TicketRepositorio {
    void guardar(Ticket ticket);
    Optional<Ticket> buscarPorId(String id);
    List<Ticket> todos();
}
