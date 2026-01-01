package ec.edu.uce.objetosNegocio;

public class AgenciaViajes extends Usuario {
    private int idAgencia;
    private String ruc;
    private String direccion;
    private String telefono;
    private String sitioWeb;

    public AgenciaViajes(int idUsuario, String nombre, String correo, String contrasena,
                         Identificacion identificacion, int idAgencia, String ruc,
                         String direccion, String telefono, String sitioWeb) {
        super(idUsuario, nombre, correo, contrasena, identificacion);
        this.idAgencia = idAgencia;
        this.ruc = ruc;
        this.direccion = direccion;
        this.telefono = telefono;
        this.sitioWeb = sitioWeb;
    }

    public AgenciaViajes(int idUsuario) {
        super(idUsuario);
        this.idAgencia = 0;
        this.ruc = null;
        this.direccion = null;
        this.telefono = null;
        this.sitioWeb = null;
    }

    public int getIdAgencia() { return idAgencia; }
    public void setIdAgencia(int idAgencia) { this.idAgencia = idAgencia; }

    public String getRuc() { return ruc; }
    public void setRuc(String ruc) { this.ruc = ruc; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getSitioWeb() { return sitioWeb; }
    public void setSitioWeb(String sitioWeb) { this.sitioWeb = sitioWeb; }

    public void gestionarReserva(Reserva reserva) { }
    public void gestionarPago(Pago pago) { }
    public void generarReportes() { }

    @Override
    public String definirClase() {
        return "Agencia de Viajes";
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nID Agencia: " + idAgencia + ", RUC: " + ruc +
                "\nDirección: " + direccion + ", Teléfono: " + telefono +
                "\nSitio Web: " + sitioWeb;
    }
}

