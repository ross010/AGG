package ec.edu.uce.objetosServicio;

public class Fecha {
    private int dia;
    private int mes;
    private int anio;

    /**
     * Constructor que inicializa una fecha
     * @param dia Día de la fecha (1-31)
     * @param mes Mes de la fecha (1-12)
     * @param anio Año de la fecha
     */
    public Fecha(int dia, int mes, int anio) {
        this.dia = dia;
        this.mes = mes;
        this.anio = anio;
    }

    // ========== Getters y Setters ==========

    public int getDia() {
        return dia;
    }

    public void setDia(int dia) {
        this.dia = dia;
    }

    public int getMes() {
        return mes;
    }

    public void setMes(int mes) {
        this.mes = mes;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    // ========== Métodos de Comparación ==========

    /**
     * Verifica si esta fecha es mayor o igual que otra
     * @param f Fecha a comparar
     * @return true si esta fecha es mayor o igual, false en caso contrario
     */
    public boolean esMayorIgual(Fecha f) {
        if (this.anio > f.anio) return true;
        if (this.anio == f.anio && this.mes > f.mes) return true;
        return this.anio == f.anio && this.mes == f.mes && this.dia >= f.dia;
    }

    /**
     * Verifica si esta fecha es menor o igual que otra
     * @param f Fecha a comparar
     * @return true si esta fecha es menor o igual, false en caso contrario
     */
    public boolean esMenorIgual(Fecha f) {
        if (this.anio < f.anio) return true;
        if (this.anio == f.anio && this.mes < f.mes) return true;
        return this.anio == f.anio && this.mes == f.mes && this.dia <= f.dia;
    }

    /**
     * Verifica si esta fecha es igual a otra
     * @param f Fecha a comparar
     * @return true si las fechas son iguales
     */
    public boolean esIgual(Fecha f) {
        return this.dia == f.dia && this.mes == f.mes && this.anio == f.anio;
    }

    // ========== Métodos Object ==========

    @Override
    public String toString() {
        return String.format("%02d/%02d/%04d", dia, mes, anio);
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null) return false;
        if (getClass() != obj.getClass()) return false;

        Fecha otra = (Fecha) obj;
        return this.dia == otra.dia &&
                this.mes == otra.mes &&
                this.anio == otra.anio;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 31 * hash + dia;
        hash = 31 * hash + mes;
        hash = 31 * hash + anio;
        return hash;
    }
}