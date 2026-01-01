package ec.edu.uce.objetosNegocio;

import ec.edu.uce.objetosServicio.Fecha;

public class Escala {
    private int idEscala;
    private double duracionTotal;
    private int numeroEscalas;
    private Fecha fechaNacimiento;
    private String genero;
    private Vuelo vuelo;

    /**
     * Constructor completo
     */
    public Escala(int idEscala, double duracionTotal, int numeroEscalas,
                  Fecha fechaNacimiento, String genero, Vuelo vuelo) {
        this.idEscala = idEscala;
        this.duracionTotal = duracionTotal;
        this.numeroEscalas = numeroEscalas;
        this.fechaNacimiento = fechaNacimiento;
        this.genero = genero;
        this.vuelo = vuelo;
    }

    /**
     * Constructor con solo ID (para búsquedas)
     */
    public Escala(int idEscala) {
        this(idEscala, 0.0, 0, null, null, null);
    }

    // Getters y Setters
    public int getIdEscala() { return idEscala; }
    public void setIdEscala(int idEscala) { this.idEscala = idEscala; }

    public double getDuracionTotal() { return duracionTotal; }
    public void setDuracionTotal(double duracionTotal) { this.duracionTotal = duracionTotal; }

    public int getNumeroEscalas() { return numeroEscalas; }
    public void setNumeroEscalas(int numeroEscalas) { this.numeroEscalas = numeroEscalas; }

    public Fecha getFechaNacimiento() { return fechaNacimiento; }
    public void setFechaNacimiento(Fecha fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }

    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }

    public Vuelo getVuelo() { return vuelo; }
    public void setVuelo(Vuelo vuelo) { this.vuelo = vuelo; }

    /**
     * Agrega un vuelo a la escala
     */
    public void agregarVuelo(Vuelo vuelo) {
        this.vuelo = vuelo;
    }

    /**
     * Elimina el vuelo asociado
     */
    public void eliminarVuelo() {
        this.vuelo = null;
    }

    /**
     * Calcula la duración total incluyendo escalas
     */
    public void calcularDuracion() {
        // Lógica de cálculo
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null) return false;
        if (getClass() != obj.getClass()) return false;

        Escala otra = (Escala) obj;
        return this.idEscala == otra.idEscala;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(idEscala);
    }

    @Override
    public String toString() {
        return "Escala [ID: " + idEscala + ", Duración Total: " + duracionTotal +
                " hrs, Número de Escalas: " + numeroEscalas +
                ", Vuelo: " + (vuelo != null ? vuelo.getNumeroVuelo() : "N/A") + "]";
    }
}
