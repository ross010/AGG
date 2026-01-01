package ec.edu.uce.objetosNegocio;

import ec.edu.uce.objetosServicio.Fecha;

public class Factura {
    private int idFactura;
    private Fecha fechaEmision;
    private Fecha fechaPago;
    private double impuesto;
    private String estado;
    private Pago pago;

    /**
     * Constructor completo
     */
    public Factura(int idFactura, Fecha fechaEmision, Fecha fechaPago,
                   double impuesto, String estado, Pago pago) {
        this.idFactura = idFactura;
        this.fechaEmision = fechaEmision;
        this.fechaPago = fechaPago;
        this.impuesto = impuesto;
        this.estado = estado;
        this.pago = pago;
    }

    /**
     * Constructor con solo ID (para búsquedas)
     */
    public Factura(int idFactura) {
        this(idFactura, null, null, 0.0, null, null);
    }

    // Getters y Setters
    public int getIdFactura() { return idFactura; }
    public void setIdFactura(int idFactura) { this.idFactura = idFactura; }

    public Fecha getFechaEmision() { return fechaEmision; }
    public void setFechaEmision(Fecha fechaEmision) { this.fechaEmision = fechaEmision; }

    public Fecha getFechaPago() { return fechaPago; }
    public void setFechaPago(Fecha fechaPago) { this.fechaPago = fechaPago; }

    public double getImpuesto() { return impuesto; }
    public void setImpuesto(double impuesto) { this.impuesto = impuesto; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public Pago getPago() { return pago; }
    public void setPago(Pago pago) { this.pago = pago; }

    /**
     * Genera el detalle de la factura
     */
    public void generarFactura() {
        // Lógica para generar factura
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null) return false;
        if (getClass() != obj.getClass()) return false;

        Factura otra = (Factura) obj;
        return this.idFactura == otra.idFactura;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(idFactura);
    }

    @Override
    public String toString() {
        return "Factura [ID: " + idFactura + ", Emisión: " + fechaEmision +
                ", Pago: " + fechaPago + ", Impuesto: $" + String.format("%.2f", impuesto) +
                ", Estado: " + estado + "]";
    }
}

