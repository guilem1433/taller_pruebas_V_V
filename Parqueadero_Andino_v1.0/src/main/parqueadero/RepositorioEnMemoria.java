package edu.eseit.parqueadero;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/** Implementación en memoria, suficiente para el taller. */
public class RepositorioEnMemoria implements TicketRepositorio {
    private final Map<String, Ticket> tickets = new LinkedHashMap<>();

    @Override
    public void guardar(Ticket ticket) {
        tickets.put(ticket.getId(), ticket);
    }

    @Override
    public Optional<Ticket> buscarPorId(String id) {
        return Optional.ofNullable(tickets.get(id));
    }

    @Override
    public List<Ticket> todos() {
        return new ArrayList<>(tickets.values());
    }
}
