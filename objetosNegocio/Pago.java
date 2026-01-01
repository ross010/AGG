package ec.edu.uce.objetosNegocio;

import ec.edu.uce.objetosServicio.Fecha;

public class Pago {
    private int idPago;
    private String tipo;
    private Fecha fechaPago;
    private String estado;
    private double monto;
    private Reserva reserva;

    public Pago(int idPago, String tipo, Fecha fechaPago, String estado,
                double monto, Reserva reserva) {
        this.idPago = idPago;
        this.tipo = tipo;
        this.fechaPago = fechaPago;
        this.estado = estado;
        this.monto = monto;
        this.reserva = reserva;
    }

    public Pago(int idPago) {
        this(idPago, null, null, null, 0.0, null);
    }

    public int getIdPago() { return idPago; }
    public void setIdPago(int idPago) { this.idPago = idPago; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public Fecha getFechaPago() { return fechaPago; }
    public void setFechaPago(Fecha fechaPago) { this.fechaPago = fechaPago; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public double getMonto() { return monto; }
    public void setMonto(double monto) { this.monto = monto; }

    public Reserva getReserva() { return reserva; }
    public void setReserva(Reserva reserva) { this.reserva = reserva; }

    public Factura generarFactura() {
        return null;
    }

    public void mostrarDetalle() {
        System.out.println(this.toString());
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null) return false;
        if (getClass() != obj.getClass()) return false;
        Pago otro = (Pago) obj;
        return this.idPago == otro.idPago;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(idPago);
    }

    @Override
    public String toString() {
        return "\n=== PAGO #" + idPago + " ===" +
                "\nTipo: " + tipo +
                "\nFecha: " + fechaPago +
                "\nEstado: " + estado +
                "\nMonto: $" + String.format("%.2f", monto) +
                "\nReserva: " + (reserva != null ? "#" + reserva.getIdReserva() : "N/A");
    }
}
