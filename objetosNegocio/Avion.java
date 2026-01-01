package ec.edu.uce.objetosNegocio;

public class Avion {
    private int idAvion;
    private String modelo;
    private String matricula;
    private int capacidadTotal;
    private int capacidadEconomica;
    private int capacidadEjecutiva;
    private int anoFabricacion;

    /**
     * Constructor completo
     */
    public Avion(int idAvion, String modelo, String matricula, int capacidadTotal,
                 int capacidadEconomica, int capacidadEjecutiva, int anoFabricacion) {
        this.idAvion = idAvion;
        this.modelo = modelo;
        this.matricula = matricula;
        this.capacidadTotal = capacidadTotal;
        this.capacidadEconomica = capacidadEconomica;
        this.capacidadEjecutiva = capacidadEjecutiva;
        this.anoFabricacion = anoFabricacion;
    }

    /**
     * Constructor con solo ID (para búsquedas)
     */
    public Avion(int idAvion) {
        this(idAvion, null, null, 0, 0, 0, 0);
    }

    // Getters y Setters
    public int getIdAvion() { return idAvion; }
    public void setIdAvion(int idAvion) { this.idAvion = idAvion; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public String getMatricula() { return matricula; }
    public void setMatricula(String matricula) { this.matricula = matricula; }

    public int getCapacidadTotal() { return capacidadTotal; }
    public void setCapacidadTotal(int capacidadTotal) { this.capacidadTotal = capacidadTotal; }

    public int getCapacidadEconomica() { return capacidadEconomica; }
    public void setCapacidadEconomica(int capacidadEconomica) {
        this.capacidadEconomica = capacidadEconomica;
    }

    public int getCapacidadEjecutiva() { return capacidadEjecutiva; }
    public void setCapacidadEjecutiva(int capacidadEjecutiva) {
        this.capacidadEjecutiva = capacidadEjecutiva;
    }

    public int getAnoFabricacion() { return anoFabricacion; }
    public void setAnoFabricacion(int anoFabricacion) { this.anoFabricacion = anoFabricacion; }

    /**
     * Verifica si hay mantenimiento programado
     */
    public boolean verificarMantenimiento() {
        // Lógica de verificación de mantenimiento
        return true;
    }

    /**
     * Obtiene los asientos disponibles
     */
    public int obtenerAsientosDisponibles(int asientosReservados) {
        return capacidadTotal - asientosReservados;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null) return false;
        if (getClass() != obj.getClass()) return false;

        Avion otro = (Avion) obj;
        return this.idAvion == otro.idAvion;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(idAvion);
    }

    @Override
    public String toString() {
        return "Avión [ID: " + idAvion + ", Modelo: " + modelo +
                ", Matrícula: " + matricula + ", Capacidad Total: " + capacidadTotal +
                ", Económica: " + capacidadEconomica + ", Ejecutiva: " + capacidadEjecutiva +
                ", Año: " + anoFabricacion + "]";
    }
}
