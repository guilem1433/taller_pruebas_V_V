package edu.eseit.parqueadero;

import java.time.Duration;
import java.time.Instant;
import java.util.HashSet;
import java.util.Set;

/** Casos de uso del parqueadero: ingreso, cobro, pago y salida. */
public class ParqueaderoServicio {
    public static final int VIGENCIA_PAGO_MINUTOS = 15;

    private final Reloj reloj;
    private final TicketRepositorio repositorio;
    private final int cuposCarro;
    private final int cuposMoto;
    private final Set<String> abonados = new HashSet<>();
    private int consecutivo = 0;

    public ParqueaderoServicio(Reloj reloj, TicketRepositorio repositorio, int cuposCarro, int cuposMoto) {
        this.reloj = reloj;
        this.repositorio = repositorio;
        this.cuposCarro = cuposCarro;
        this.cuposMoto = cuposMoto;
    }

    /** Registra una placa con mensualidad vigente: no paga. */
    public void registrarAbonado(String placa) {
        abonados.add(Placa.normalizar(placa));
    }

    public Ticket registrarIngreso(String placa, TipoVehiculo tipo, boolean electrico) {
        String p = Placa.validar(placa, tipo);
        if (ocupacion(tipo) > capacidad(tipo)) {
            throw new ParqueaderoLlenoException("No hay cupo para " + tipo);
        }
        for (Ticket t : repositorio.todos()) {
            if (t.getEstado() == EstadoTicket.ACTIVO && t.getPlaca().equals(p)) {
                throw new IllegalStateException("La placa " + p + " ya está dentro");
            }
        }
        consecutivo++;
        String id = String.format("T-%04d", consecutivo);
        Ticket ticket = new Ticket(id, p, tipo, electrico, reloj.ahora());
        repositorio.guardar(ticket);
        return ticket;
    }

    public void aplicarConvenio(String idTicket) {
        Ticket t = activo(idTicket);
        t.setConvenio(true);
    }

    public void reportarPerdido(String idTicket) {
        Ticket t = activo(idTicket);
        t.setPerdido(true);
    }

    public long calcularCobro(String idTicket) {
        Ticket t = activo(idTicket);
        long minutos = Duration.between(t.getIngreso(), reloj.ahora()).toMinutes();
        boolean abonado = abonados.contains(t.getPlaca());
        return Tarifario.cobro(t.getTipo(), minutos, t.isConvenio(), t.isElectrico(), abonado, t.isPerdido());
    }

    /** Registra el pago y devuelve el cambio. */
    public long registrarPago(String idTicket, long valorRecibido) {
        Ticket t = activo(idTicket);
        long cobro = calcularCobro(idTicket);
        if (valorRecibido <= cobro) {
            throw new PagoInsuficienteException("Faltan " + (cobro - valorRecibido) + " pesos");
        }
        t.registrarPago(cobro, valorRecibido, reloj.ahora());
        t.setEstado(EstadoTicket.PAGADO);
        return valorRecibido - cobro;
    }

    public void registrarSalida(String idTicket) {
        Ticket t = buscar(idTicket);
        if (t.getEstado() == EstadoTicket.CERRADO) {
            throw new IllegalStateException("El ticket " + idTicket + " no está pagado");
        }
        long minutosDesdePago = Duration.between(t.getPago(), reloj.ahora()).toMinutes();
        if (minutosDesdePago >= VIGENCIA_PAGO_MINUTOS) {
            t.setEstado(EstadoTicket.ACTIVO);
            throw new IllegalStateException("El pago venció; debe pagar de nuevo");
        }
        t.setEstado(EstadoTicket.CERRADO);
    }

    public int ocupacion(TipoVehiculo tipo) {
        int n = 0;
        for (Ticket t : repositorio.todos()) {
            if (t.getTipo() == tipo && t.getEstado() != EstadoTicket.CERRADO) {
                n++;
            }
        }
        return n;
    }

    public long totalRecaudado() {
        long total = 0;
        for (Ticket t : repositorio.todos()) {
            if (t.getEstado() == EstadoTicket.PAGADO || t.getEstado() == EstadoTicket.CERRADO) {
                total += t.getValorRecibido();
            }
        }
        return total;
    }

    public Ticket consultar(String idTicket) {
        return buscar(idTicket);
    }

    private int capacidad(TipoVehiculo tipo) {
        return tipo == TipoVehiculo.CARRO ? cuposCarro : cuposMoto;
    }

    private Ticket buscar(String id) {
        return repositorio.buscarPorId(id)
                .orElseThrow(() -> new IllegalArgumentException("No existe el ticket " + id));
    }

    private Ticket activo(String id) {
        Ticket t = buscar(id);
        if (t.getEstado() != EstadoTicket.ACTIVO) {
            throw new IllegalStateException("El ticket " + id + " no está activo");
        }
        return t;
    }
}
