package ec.edu.uce.objetosNegocio;

public class Administrador extends Usuario {
    private int idAdmin;
    private String cargo;

    public Administrador(int idUsuario, String nombre, String correo, String contrasena,
                         Identificacion identificacion, int idAdmin, String cargo) {
        super(idUsuario, nombre, correo, contrasena, identificacion);
        this.idAdmin = idAdmin;
        this.cargo = cargo;
    }

    public Administrador(int idUsuario) {
        super(idUsuario);
        this.idAdmin = 0;
        this.cargo = null;
    }

    public int getIdAdmin() { return idAdmin; }
    public void setIdAdmin(int idAdmin) { this.idAdmin = idAdmin; }

    public String getCargo() { return cargo; }
    public void setCargo(String cargo) { this.cargo = cargo; }

    public void gestionarReserva(Reserva reserva) { }
    public void gestionarPago(Pago pago) { }
    public void gestionarAerolinea(Aerolinea aerolinea) { }

    @Override
    public String definirClase() {
        return "Administrador";
    }

    @Override
    public String toString() {
        return super.toString() + ", Cargo: " + cargo + ", ID Admin: " + idAdmin;
    }
}