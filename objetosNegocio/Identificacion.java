package ec.edu.uce.objetosNegocio;

public class Identificacion {
    private String nombre;
    private String correo;
    private String contrasena;
    private int cedula;

    /**
     * Constructor completo
     */
    public Identificacion(String nombre, String correo, String contrasena, int cedula) {
        this.nombre = nombre;
        this.correo = correo;
        this.contrasena = contrasena;
        this.cedula = cedula;
    }

    /**
     * Constructor con solo cedula (para búsquedas)
     */
    public Identificacion(int cedula) {
        this(null, null, null, cedula);
    }

    // Getters y Setters
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getContrasena() { return contrasena; }
    public void setContrasena(String contrasena) { this.contrasena = contrasena; }

    public int getCedula() { return cedula; }
    public void setCedula(int cedula) { this.cedula = cedula; }

    @Override
    public boolean equals(Object obj) {
        if (obj == null) return false;
        if (getClass() != obj.getClass()) return false;

        Identificacion otra = (Identificacion) obj;
        return this.cedula == otra.cedula;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(cedula);
    }

    @Override
    public String toString() {
        return "Identificación [Nombre: " + nombre + ", Correo: " + correo +
                ", Cédula: " + cedula + "]";
    }
}
