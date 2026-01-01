package ec.edu.uce.objetosNegocio;

import ec.edu.uce.objetosServicio.Fecha;

public class Aerolinea {
    private int idAerolinea;
    private String nombre;
    private String razonSocial;
    private Fecha fechaNacimiento;
    private String genero;

    public Aerolinea(int idAerolinea, String nombre, String razonSocial,
                     Fecha fechaNacimiento, String genero) {
        this.idAerolinea = idAerolinea;
        this.nombre = nombre;
        this.razonSocial = razonSocial;
        this.fechaNacimiento = fechaNacimiento;
        this.genero = genero;
    }

    public Aerolinea(int idAerolinea) {
        this(idAerolinea, null, null, null, null);
    }

    public int getIdAerolinea() { return idAerolinea; }
    public void setIdAerolinea(int idAerolinea) { this.idAerolinea = idAerolinea; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getRazonSocial() { return razonSocial; }
    public void setRazonSocial(String razonSocial) { this.razonSocial = razonSocial; }

    public Fecha getFechaNacimiento() { return fechaNacimiento; }
    public void setFechaNacimiento(Fecha fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }

    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }

    public void agregarVuelo(Vuelo vuelo) { }
    public void eliminarVuelo(Vuelo vuelo) { }
    public double calcularDuracion(Vuelo vuelo) { return 0.0; }

    @Override
    public boolean equals(Object obj) {
        if (obj == null) return false;
        if (getClass() != obj.getClass()) return false;
        Aerolinea otra = (Aerolinea) obj;
        return this.idAerolinea == otra.idAerolinea;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(idAerolinea);
    }

    @Override
    public String toString() {
        return "Aerolínea [ID: " + idAerolinea + ", Nombre: " + nombre +
                ", Razón Social: " + razonSocial + ", Fundación: " + fechaNacimiento +
                ", Género: " + genero + "]";
    }

}
