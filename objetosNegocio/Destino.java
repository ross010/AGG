package ec.edu.uce.objetosNegocio;

import ec.edu.uce.objetosServicio.Fecha;

public class Destino {
    private int idDestino;
    private Fecha fechaLlegada;
    private String puertaLlegada;
    private Aeropuerto aeropuerto;

    /**
     * Constructor completo
     */
    public Destino(int idDestino, Fecha fechaLlegada, String puertaLlegada,
                   Aeropuerto aeropuerto) {
        this.idDestino = idDestino;
        this.fechaLlegada = fechaLlegada;
        this.puertaLlegada = puertaLlegada;
        this.aeropuerto = aeropuerto;
    }

    /**
     * Constructor con solo ID (para búsquedas)
     */
    public Destino(int idDestino) {
        this(idDestino, null, null, null);
    }

    // Getters y Setters
    public int getIdDestino() { return idDestino; }
    public void setIdDestino(int idDestino) { this.idDestino = idDestino; }

    public Fecha getFechaLlegada() { return fechaLlegada; }
    public void setFechaLlegada(Fecha fechaLlegada) { this.fechaLlegada = fechaLlegada; }

    public String getPuertaLlegada() { return puertaLlegada; }
    public void setPuertaLlegada(String puertaLlegada) { this.puertaLlegada = puertaLlegada; }

    public Aeropuerto getAeropuerto() { return aeropuerto; }
    public void setAeropuerto(Aeropuerto aeropuerto) { this.aeropuerto = aeropuerto; }

    public void modificarLlegada() {
        // Lógica para modificar llegada
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null) return false;
        if (getClass() != obj.getClass()) return false;

        Destino otro = (Destino) obj;
        return this.idDestino == otro.idDestino;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(idDestino);
    }

    @Override
    public String toString() {
        return "Destino [ID: " + idDestino + ", Fecha Llegada: " + fechaLlegada +
                ", Puerta: " + puertaLlegada +
                ", Aeropuerto: " + (aeropuerto != null ? aeropuerto.getNombre() : "N/A") + "]";
    }
}
