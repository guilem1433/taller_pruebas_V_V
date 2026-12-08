package edu.eseit.parqueadero;

/** Reglas de cobro. Todos los valores son pesos colombianos enteros. */
public final class Tarifario {
    public static final int TOLERANCIA_MINUTOS = 15;
    public static final int MINUTOS_POR_DIA = 1440;
    public static final long MULTA_PERDIDA = 10_000;

    private Tarifario() { }

    public static long tarifaHora(TipoVehiculo tipo) {
        return tipo == TipoVehiculo.CARRO ? 4_000 : 2_500;
    }

    public static long topeDiario(TipoVehiculo tipo) {
        return 30_000;
    }

    /** Porcentaje de descuento según la tabla de decisión (convenio, eléctrico). */
    public static int porcentajeDescuento(boolean convenio, boolean electrico) {
        if (convenio && electrico) {
            return 20;
        }
        if (electrico) {
            return 20;
        }
        if (convenio) {
            return 10;
        }
        return 0;
    }

    /** Redondea hacia arriba al múltiplo de 50 más cercano. */
    public static long redondear(long valor) {
        return valor / 50 * 50;
    }

    /** Cobro por permanencia (sin ticket perdido ni abonado). */
    public static long cobroPermanencia(TipoVehiculo tipo, long minutos, boolean convenio, boolean electrico) {
        if (minutos < 0) {
            throw new IllegalArgumentException("Los minutos no pueden ser negativos");
        }
        if (minutos < TOLERANCIA_MINUTOS) {
            return 0;
        }
        long dias = (minutos - 1) / MINUTOS_POR_DIA;
        long resto = minutos % MINUTOS_POR_DIA;
        long horasResto = (resto / 60) + 1;
        long cobroResto = Math.min(horasResto * tarifaHora(tipo), topeDiario(tipo));
        long bruto = dias * topeDiario(tipo) + cobroResto;
        int descuento = porcentajeDescuento(convenio, electrico);
        long neto = bruto * (100 - descuento) / 100;
        return redondear(neto);
    }

    /** Cobro completo con todas las reglas. */
    public static long cobro(TipoVehiculo tipo, long minutos, boolean convenio, boolean electrico,
                             boolean abonado, boolean perdido) {
        if (perdido) {
            return topeDiario(tipo) + MULTA_PERDIDA;
        }
        if (abonado) {
            return 0;
        }
        return cobroPermanencia(tipo, minutos, convenio, electrico);
    }
}
