package ec.edu.uce.objetosNegocio;

public abstract class Usuario {
    protected int idUsuario;
    protected String nombre;
    protected String correo;
    protected String contrasena;
    protected Identificacion identificacion;

    public Usuario(int idUsuario, String nombre, String correo, String contrasena,
                   Identificacion identificacion) {
        this.idUsuario = idUsuario;
        this.nombre = nombre;
        this.correo = correo;
        this.contrasena = contrasena;
        this.identificacion = identificacion;
    }

    public Usuario(int idUsuario) {
        this(idUsuario, null, null, null, null);
    }

    public int getIdUsuario() { return idUsuario; }
    public void setIdUsuario(int idUsuario) { this.idUsuario = idUsuario; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getContrasena() { return contrasena; }
    public void setContrasena(String contrasena) { this.contrasena = contrasena; }

    public Identificacion getIdentificacion() { return identificacion; }
    public void setIdentificacion(Identificacion identificacion) {
        this.identificacion = identificacion;
    }

    public abstract String definirClase();

    @Override
    public boolean equals(Object obj) {
        if (obj == null) return false;
        if (getClass() != obj.getClass()) return false;
        Usuario otro = (Usuario) obj;
        return this.idUsuario == otro.idUsuario;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(idUsuario);
    }

    @Override
    public String toString() {
        return "Usuario [ID: " + idUsuario + ", Nombre: " + nombre +
                ", Correo: " + correo + "]";
    }
}
