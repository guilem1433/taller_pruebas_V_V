package edu.eseit.parqueadero;

/** El valor recibido es menor que el cobro. */
public class PagoInsuficienteException extends RuntimeException {
    public PagoInsuficienteException(String mensaje) {
        super(mensaje);
    }
}
