package ec.edu.uce.objetosNegocio;

public class Aeropuerto {
    private int idAeropuerto;
    private String nombre;
    private int codigo;
    private String codigoIATA;
    private String codigoICAO;
    private Ciudad ciudad;

    /**
     * Constructor completo
     */
    public Aeropuerto(int idAeropuerto, String nombre, int codigo,
                      String codigoIATA, String codigoICAO, Ciudad ciudad) {
        this.idAeropuerto = idAeropuerto;
        this.nombre = nombre;
        this.codigo = codigo;
        this.codigoIATA = codigoIATA;
        this.codigoICAO = codigoICAO;
        this.ciudad = ciudad;
    }

    /**
     * Constructor con solo ID (para búsquedas)
     */
    public Aeropuerto(int idAeropuerto) {
        this(idAeropuerto, null, 0, null, null, null);
    }

    // Getters y Setters
    public int getIdAeropuerto() { return idAeropuerto; }
    public void setIdAeropuerto(int idAeropuerto) { this.idAeropuerto = idAeropuerto; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getCodigo() { return codigo; }
    public void setCodigo(int codigo) { this.codigo = codigo; }

    public String getCodigoIATA() { return codigoIATA; }
    public void setCodigoIATA(String codigoIATA) { this.codigoIATA = codigoIATA; }

    public String getCodigoICAO() { return codigoICAO; }
    public void setCodigoICAO(String codigoICAO) { this.codigoICAO = codigoICAO; }

    public Ciudad getCiudad() { return ciudad; }
    public void setCiudad(Ciudad ciudad) { this.ciudad = ciudad; }

    @Override
    public boolean equals(Object obj) {
        if (obj == null) return false;
        if (getClass() != obj.getClass()) return false;

        Aeropuerto otro = (Aeropuerto) obj;
        return this.idAeropuerto == otro.idAeropuerto;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(idAeropuerto);
    }

    @Override
    public String toString() {
        return "Aeropuerto [ID: " + idAeropuerto + ", Nombre: " + nombre +
                ", Código: " + codigo + ", IATA: " + codigoIATA +
                ", ICAO: " + codigoICAO +
                ", Ciudad: " + (ciudad != null ? ciudad.getNombre() : "N/A") + "]";
    }
}
