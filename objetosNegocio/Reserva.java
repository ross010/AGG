package ec.edu.uce.objetosNegocio;

import ec.edu.uce.objetosServicio.Fecha;

public class Reserva {
    private int idReserva;
    private Fecha fecha;
    private String caseVuelo;
    private String estado;
    private Usuario usuario;
    private Vuelo vuelo;

    /**
     * Constructor completo
     */
    public Reserva(int idReserva, Fecha fecha, String caseVuelo, String estado,
                   Usuario usuario, Vuelo vuelo) {
        this.idReserva = idReserva;
        this.fecha = fecha;
        this.caseVuelo = caseVuelo;
        this.estado = estado;
        this.usuario = usuario;
        this.vuelo = vuelo;
    }

    /**
     * Constructor con solo ID (para búsquedas)
     */
    public Reserva(int idReserva) {
        this(idReserva, null, null, null, null, null);
    }

    // Getters y Setters
    public int getIdReserva() { return idReserva; }
    public void setIdReserva(int idReserva) { this.idReserva = idReserva; }

    public Fecha getFecha() { return fecha; }
    public void setFecha(Fecha fecha) { this.fecha = fecha; }

    public String getCaseVuelo() { return caseVuelo; }
    public void setCaseVuelo(String caseVuelo) { this.caseVuelo = caseVuelo; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }

    public Vuelo getVuelo() { return vuelo; }
    public void setVuelo(Vuelo vuelo) { this.vuelo = vuelo; }

    /**
     * Verifica la disponibilidad de la reserva
     */
    public boolean verificarDisponibilidad() {
        return vuelo != null && vuelo.hayAsientosDisponibles();
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null) return false;
        if (getClass() != obj.getClass()) return false;

        Reserva otra = (Reserva) obj;
        return this.idReserva == otra.idReserva;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(idReserva);
    }

    @Override
    public String toString() {
        return "\n=== RESERVA #" + idReserva + " ===" +
                "\nFecha: " + fecha +
                "\nClase de Vuelo: " + caseVuelo +
                "\nEstado: " + estado +
                "\nUsuario: " + (usuario != null ? usuario.getNombre() : "N/A") +
                "\nVuelo: " + (vuelo != null ? "#" + vuelo.getNumeroVuelo() : "N/A");
    }
}
