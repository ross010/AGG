package ec.edu.uce.persistencia;

import ec.edu.uce.objetosNegocio.Reserva;
import ec.edu.uce.objetosServicio.Fecha;

import java.util.ArrayList;

public class Reservas {
    protected ArrayList<Reserva> listaReservas;

    /**
     * Constructor que inicializa la colección
     */
    public Reservas(int capacidadInicial) {
        this.listaReservas = new ArrayList<>(capacidadInicial);
    }

    /**
     * Busca la posición de una reserva en la colección
     */
    public int indice(Reserva reserva) {
        return listaReservas.indexOf(reserva);
    }

    /**
     * Obtiene una reserva de la colección
     */
    public Reserva obten(Reserva reserva) {
        int pos = indice(reserva);
        if (pos >= 0) return listaReservas.get(pos);
        return null;
    }

    /**
     * Agrega una reserva a la colección
     */
    public void agrega(Reserva reserva) throws PersistenciaException {
        listaReservas.add(reserva);
    }

    /**
     * Actualiza una reserva en la colección
     */
    public void actualiza(Reserva reserva) throws PersistenciaException {
        int pos = indice(reserva);
        if (pos < 0) throw new PersistenciaException("Reserva inexistente");
        listaReservas.set(pos, reserva);
    }

    /**
     * Elimina una reserva de la colección
     */
    public void elimina(Reserva reserva) throws PersistenciaException {
        int pos = indice(reserva);
        if (pos < 0) throw new PersistenciaException("La Reserva a eliminar no existe");
        listaReservas.remove(pos);
    }

    /**
     * Retorna lista completa de reservas
     */
    public ArrayList<Reserva> lista() {
        return new ArrayList<>(listaReservas);
    }

    /**
     * Lista reservas por usuario
     */
    public ArrayList<Reserva> listaPorUsuario(int idUsuario) {
        ArrayList<Reserva> resultado = new ArrayList<>();
        for (Reserva reserva : listaReservas) {
            if (reserva.getUsuario() != null &&
                    reserva.getUsuario().getIdUsuario() == idUsuario) {
                resultado.add(reserva);
            }
        }
        return resultado;
    }

    /**
     * Lista reservas por estado
     */
    public ArrayList<Reserva> listaPorEstado(String estado) {
        ArrayList<Reserva> resultado = new ArrayList<>();
        for (Reserva reserva : listaReservas) {
            if (estado.equals(reserva.getEstado())) {
                resultado.add(reserva);
            }
        }
        return resultado;
    }

    /**
     * Lista reservas por vuelo
     */
    public ArrayList<Reserva> listaPorVuelo(int numeroVuelo) {
        ArrayList<Reserva> resultado = new ArrayList<>();
        for (Reserva reserva : listaReservas) {
            if (reserva.getVuelo() != null &&
                    reserva.getVuelo().getNumeroVuelo() == numeroVuelo) {
                resultado.add(reserva);
            }
        }
        return resultado;
    }

    /**
     * Lista reservas por fecha
     */
    public ArrayList<Reserva> listaPorFecha(Fecha fecha) {
        ArrayList<Reserva> resultado = new ArrayList<>();
        for (Reserva reserva : listaReservas) {
            if (reserva.getFecha() != null && reserva.getFecha().equals(fecha)) {
                resultado.add(reserva);
            }
        }
        return resultado;
    }
}
