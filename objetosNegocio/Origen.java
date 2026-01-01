package ec.edu.uce.objetosNegocio;

import ec.edu.uce.objetosServicio.Fecha;

public class Origen {
    private int idOrigen;
    private Fecha fechaSalida;
    private String puertaEmbarque;
    private Aeropuerto aeropuerto;

    /**
     * Constructor completo
     */
    public Origen(int idOrigen, Fecha fechaSalida, String puertaEmbarque,
                  Aeropuerto aeropuerto) {
        this.idOrigen = idOrigen;
        this.fechaSalida = fechaSalida;
        this.puertaEmbarque = puertaEmbarque;
        this.aeropuerto = aeropuerto;
    }

    /**
     * Constructor con solo ID (para búsquedas)
     */
    public Origen(int idOrigen) {
        this(idOrigen, null, null, null);
    }

    // Getters y Setters
    public int getIdOrigen() { return idOrigen; }
    public void setIdOrigen(int idOrigen) { this.idOrigen = idOrigen; }

    public Fecha getFechaSalida() { return fechaSalida; }
    public void setFechaSalida(Fecha fechaSalida) { this.fechaSalida = fechaSalida; }

    public String getPuertaEmbarque() { return puertaEmbarque; }
    public void setPuertaEmbarque(String puertaEmbarque) { this.puertaEmbarque = puertaEmbarque; }

    public Aeropuerto getAeropuerto() { return aeropuerto; }
    public void setAeropuerto(Aeropuerto aeropuerto) { this.aeropuerto = aeropuerto; }

    public boolean verificarDisponibilidad() {
        // Lógica de verificación de disponibilidad
        return aeropuerto != null && fechaSalida != null;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null) return false;
        if (getClass() != obj.getClass()) return false;

        Origen otro = (Origen) obj;
        return this.idOrigen == otro.idOrigen;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(idOrigen);
    }

    @Override
    public String toString() {
        return "Origen [ID: " + idOrigen + ", Fecha Salida: " + fechaSalida +
                ", Puerta: " + puertaEmbarque +
                ", Aeropuerto: " + (aeropuerto != null ? aeropuerto.getNombre() : "N/A") + "]";
    }
}
