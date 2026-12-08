package edu.eseit.parqueadero;

/** No hay cupo para el tipo de vehículo solicitado. */
public class ParqueaderoLlenoException extends RuntimeException {
    public ParqueaderoLlenoException(String mensaje) {
        super(mensaje);
    }
}
