package ec.edu.uce.objetosNegocio;

import ec.edu.uce.objetosServicio.Fecha;

public class Pasaporte {
    private Fecha fechaEmision;
    private Fecha fechaVencimiento;
    private String pais;
    private String numeroPasaporte;
    private Identificacion identificacion;

    public Pasaporte(Fecha fechaEmision, Fecha fechaVencimiento, String pais,
                     String numeroPasaporte, Identificacion identificacion) {
        this.fechaEmision = fechaEmision;
        this.fechaVencimiento = fechaVencimiento;
        this.pais = pais;
        this.numeroPasaporte = numeroPasaporte;
        this.identificacion = identificacion;
    }

    public Pasaporte(String numeroPasaporte) {
        this(null, null, null, numeroPasaporte, null);
    }

    public Fecha getFechaEmision() { return fechaEmision; }
    public void setFechaEmision(Fecha fechaEmision) { this.fechaEmision = fechaEmision; }

    public Fecha getFechaVencimiento() { return fechaVencimiento; }
    public void setFechaVencimiento(Fecha fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    public String getPais() { return pais; }
    public void setPais(String pais) { this.pais = pais; }

    public String getNumeroPasaporte() { return numeroPasaporte; }
    public void setNumeroPasaporte(String numeroPasaporte) {
        this.numeroPasaporte = numeroPasaporte;
    }

    public Identificacion getIdentificacion() { return identificacion; }
    public void setIdentificacion(Identificacion identificacion) {
        this.identificacion = identificacion;
    }

    public boolean validarPasaporte() {
        if (fechaVencimiento == null) return false;
        Fecha hoy = new Fecha(3, 12, 2025);
        return fechaVencimiento.esMayorIgual(hoy);
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null) return false;
        if (getClass() != obj.getClass()) return false;
        Pasaporte otro = (Pasaporte) obj;
        if (this.numeroPasaporte == null) return otro.numeroPasaporte == null;
        return this.numeroPasaporte.equals(otro.numeroPasaporte);
    }

    @Override
    public int hashCode() {
        return numeroPasaporte != null ? numeroPasaporte.hashCode() : 0;
    }

    @Override
    public String toString() {
        return "Pasaporte [Número: " + numeroPasaporte + ", País: " + pais +
                ", Emisión: " + fechaEmision + ", Vencimiento: " + fechaVencimiento +
                ", Titular: " + (identificacion != null ? identificacion.getNombre() : "N/A") + "]";
    }

}
