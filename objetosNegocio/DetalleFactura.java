package ec.edu.uce.objetosNegocio;

public class DetalleFactura {
    private int idDetalle;
    private int cantidad;
    private String descripcion;
    private double precioUnitario;
    private double subtotal;

    public DetalleFactura(int idDetalle, int cantidad, String descripcion,
                          double precioUnitario, double subtotal) {
        this.idDetalle = idDetalle;
        this.cantidad = cantidad;
        this.descripcion = descripcion;
        this.precioUnitario = precioUnitario;
        this.subtotal = subtotal;
    }

    public int getIdDetalle() { return idDetalle; }
    public int getCantidad() { return cantidad; }
    public String getDescripcion() { return descripcion; }
    public double getPrecioUnitario() { return precioUnitario; }
    public double getSubtotal() { return subtotal; }

    @Override
    public String toString() {
        return "DetalleFactura [Cantidad: " + cantidad + ", Descripción: " + descripcion +
                ", Precio Unit: $" + precioUnitario + ", Subtotal: $" + subtotal + "]";
    }


}
