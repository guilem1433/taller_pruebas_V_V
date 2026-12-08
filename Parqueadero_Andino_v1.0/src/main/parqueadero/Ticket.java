package edu.eseit.parqueadero;

import java.time.Instant;

/** Ticket de un vehículo dentro del parqueadero. */
public class Ticket {
    private final String id;
    private final String placa;
    private final TipoVehiculo tipo;
    private final boolean electrico;
    private final Instant ingreso;
    private EstadoTicket estado = EstadoTicket.ACTIVO;
    private boolean convenio;
    private boolean perdido;
    private long cobro;
    private long valorRecibido;
    private Instant pago;

    public Ticket(String id, String placa, TipoVehiculo tipo, boolean electrico, Instant ingreso) {
        this.id = id;
        this.placa = placa;
        this.tipo = tipo;
        this.electrico = electrico;
        this.ingreso = ingreso;
    }

    public String getId() { return id; }
    public String getPlaca() { return placa; }
    public TipoVehiculo getTipo() { return tipo; }
    public boolean isElectrico() { return electrico; }
    public Instant getIngreso() { return ingreso; }
    public EstadoTicket getEstado() { return estado; }
    public boolean isConvenio() { return convenio; }
    public boolean isPerdido() { return perdido; }
    public long getCobro() { return cobro; }
    public long getValorRecibido() { return valorRecibido; }
    public Instant getPago() { return pago; }

    void setEstado(EstadoTicket estado) { this.estado = estado; }
    void setConvenio(boolean convenio) { this.convenio = convenio; }
    void setPerdido(boolean perdido) { this.perdido = perdido; }
    void registrarPago(long cobro, long valorRecibido, Instant pago) {
        this.cobro = cobro;
        this.valorRecibido = valorRecibido;
        this.pago = pago;
    }
}
