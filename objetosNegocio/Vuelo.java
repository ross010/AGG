package ec.edu.uce.objetosNegocio;

import ec.edu.uce.objetosServicio.Fecha;

import java.util.ArrayList;
import java.util.List;

public class Vuelo {
    private String numeroVuelo;
    private Aerolinea aerolinea;
    private Aeropuerto origen;
    private Aeropuerto destino;
    private Fecha fechaSalida;
    private Fecha fechaLlegada;
    private double precioBase;

    private List<Asiento> asientos;

    public Vuelo(String numeroVuelo, Aerolinea aerolinea, Aeropuerto origen,
                 Aeropuerto destino, Fecha fechaSalida, Fecha fechaLlegada,
                 double precioBase) {
        this.numeroVuelo = numeroVuelo;
        this.aerolinea = aerolinea;
        this.origen = origen;
        this.destino = destino;
        this.fechaSalida = fechaSalida;
        this.fechaLlegada = fechaLlegada;
        this.precioBase = precioBase;
        this.asientos = new ArrayList<>();
    }

    public Vuelo(String numeroVuelo) {
        this(numeroVuelo, null, null, null, null, null, 0.0);
    }

    public String getNumeroVuelo() {
        return numeroVuelo;
    }

    public void setNumeroVuelo(String numeroVuelo) {
        this.numeroVuelo = numeroVuelo;
    }

    public Aerolinea getAerolinea() {
        return aerolinea;
    }

    public void setAerolinea(Aerolinea aerolinea) {
        this.aerolinea = aerolinea;
    }

    public Aeropuerto getOrigen() {
        return origen;
    }

    public void setOrigen(Aeropuerto origen) {
        this.origen = origen;
    }

    public Aeropuerto getDestino() {
        return destino;
    }

    public void setDestino(Aeropuerto destino) {
        this.destino = destino;
    }

    public Fecha getFechaSalida() {
        return fechaSalida;
    }

    public void setFechaSalida(Fecha fechaSalida) {
        this.fechaSalida = fechaSalida;
    }

    public Fecha getFechaLlegada() {
        return fechaLlegada;
    }

    public void setFechaLlegada(Fecha fechaLlegada) {
        this.fechaLlegada = fechaLlegada;
    }

    public double getPrecioBase() {
        return precioBase;
    }

    public void setPrecioBase(double precioBase) {
        this.precioBase = precioBase;
    }

    public List<Asiento> getAsientos() {
        return asientos;
    }

    public void agregarAsiento(Asiento asiento) {
        this.asientos.add(asiento);
    }

    public List<Asiento> obtenerAsientosDisponibles() {
        List<Asiento> disponibles = new ArrayList<>();
        for (Asiento asiento : asientos) {
            if (asiento.isDisponible()) {
                disponibles.add(asiento);
            }
        }
        return disponibles;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Vuelo vuelo = (Vuelo) o;

        return numeroVuelo != null ? numeroVuelo.equals(vuelo.numeroVuelo) : vuelo.numeroVuelo == null;
    }

    @Override
    public int hashCode() {
        return numeroVuelo != null ? numeroVuelo.hashCode() : 0;
    }

    @Override
    public String toString() {
        return "Vuelo " + numeroVuelo + " " + aerolinea + " " +
                origen.getCodigoIATA() + " -> " + destino.getCodigoIATA() +
                " salida: " + fechaSalida + " llegada: " + fechaLlegada +
                " precio base: " + precioBase;
    }
}

