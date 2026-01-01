package ec.edu.uce.objetosNegocio;

public class Asiento {private String numAsiento;
    private String clase; // Económica, Ejecutiva, Primera
    private boolean disponible;

    public Asiento(String numAsiento, String clase, boolean disponible) {
        this.numAsiento = numAsiento;
        this.clase = clase;
        this.disponible = disponible;
    }

    public String getNumAsiento() {
        return numAsiento;
    }

    public void setNumAsiento(String numAsiento) {
        this.numAsiento = numAsiento;
    }

    public String getClase() {
        return clase;
    }

    public void setClase(String clase) {
        this.clase = clase;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    @Override
    public String toString() {
        return numAsiento + " (" + clase + ") - " + (disponible ? "Libre" : "Ocupado");
    }
}
