package ec.edu.uce.objetosNegocio;

import java.util.ArrayList;

public class Ciudad {
    private int idCiudad;
    private String nombre;
    private String codigoPostal;
    private int poblacion;
    private String zonaHoraria;
    private Pais pais;

    public Ciudad(int idCiudad, String nombre, String codigoPostal,
                  int poblacion, String zonaHoraria, Pais pais) {
        this.idCiudad = idCiudad;
        this.nombre = nombre;
        this.codigoPostal = codigoPostal;
        this.poblacion = poblacion;
        this.zonaHoraria = zonaHoraria;
        this.pais = pais;
    }

    public Ciudad(int idCiudad) {
        this(idCiudad, null, null, 0, null, null);
    }

    public int getIdCiudad() { return idCiudad; }
    public void setIdCiudad(int idCiudad) { this.idCiudad = idCiudad; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCodigoPostal() { return codigoPostal; }
    public void setCodigoPostal(String codigoPostal) { this.codigoPostal = codigoPostal; }

    public int getPoblacion() { return poblacion; }
    public void setPoblacion(int poblacion) { this.poblacion = poblacion; }

    public String getZonaHoraria() { return zonaHoraria; }
    public void setZonaHoraria(String zonaHoraria) { this.zonaHoraria = zonaHoraria; }

    public Pais getPais() { return pais; }
    public void setPais(Pais pais) { this.pais = pais; }

    public boolean obtenerAeropuerto() {
        return true; // Método del diagrama
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null) return false;
        if (getClass() != obj.getClass()) return false;
        Ciudad otra = (Ciudad) obj;
        return this.idCiudad == otra.idCiudad;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(idCiudad);
    }

    @Override
    public String toString() {
        return "Ciudad [ID: " + idCiudad + ", Nombre: " + nombre +
                ", Código Postal: " + codigoPostal + ", Población: " + poblacion +
                ", Zona Horaria: " + zonaHoraria +
                ", País: " + (pais != null ? pais.getNombre() : "N/A") + "]";
    }
}
