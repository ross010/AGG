package ec.edu.uce.objetosNegocio;

public class MetodoPago {
    private int idPago;
    private String tipoPago;
    private String estado;

    public MetodoPago(int idPago, String tipoPago, String estado) {
        this.idPago = idPago;
        this.tipoPago = tipoPago;
        this.estado = estado;
    }

    public int getIdPago() { return idPago; }
    public void setIdPago(int idPago) { this.idPago = idPago; }

    public String getTipoPago() { return tipoPago; }
    public void setTipoPago(String tipoPago) { this.tipoPago = tipoPago; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    @Override
    public String toString() {
        return "MetodoPago [ID: " + idPago + ", Tipo: " + tipoPago + ", Estado: " + estado + "]";
    }

}
