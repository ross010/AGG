package ec.edu.uce.objetosNegocio;

public class Pais {
    private int idPais;
    private String nombre;
    private String codigoPais;
    private String continente;

    /**
     * Constructor completo
     */
    public Pais(int idPais, String nombre, String codigoPais, String continente) {
        this.idPais = idPais;
        this.nombre = nombre;
        this.codigoPais = codigoPais;
        this.continente = continente;
    }

    /**
     * Constructor con solo ID (para búsquedas)
     */
    public Pais(int idPais) {
        this(idPais, null, null, null);
    }

    // Getters y Setters
    public int getIdPais() { return idPais; }
    public void setIdPais(int idPais) { this.idPais = idPais; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCodigoPais() { return codigoPais; }
    public void setCodigoPais(String codigoPais) { this.codigoPais = codigoPais; }

    public String getContinente() { return continente; }
    public void setContinente(String continente) { this.continente = continente; }

    @Override
    public boolean equals(Object obj) {
        if (obj == null) return false;
        if (getClass() != obj.getClass()) return false;

        Pais otro = (Pais) obj;
        return this.idPais == otro.idPais;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(idPais);
    }

    @Override
    public String toString() {
        return "País [ID: " + idPais + ", Nombre: " + nombre +
                ", Código: " + codigoPais + ", Continente: " + continente + "]";
    }
}
