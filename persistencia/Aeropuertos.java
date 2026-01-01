package ec.edu.uce.persistencia;

import ec.edu.uce.Excepciones.PersistenciaException;
import ec.edu.uce.objetosNegocio.Aeropuerto;

import java.util.ArrayList;

public class Aeropuertos {
    protected ArrayList<Aeropuerto> listaAeropuertos;

    public Aeropuertos(int capacidadInicial) {
        this.listaAeropuertos = new ArrayList<>(capacidadInicial);
    }

    public int indice(Aeropuerto aeropuerto) {
        return listaAeropuertos.indexOf(aeropuerto);
    }

    public Aeropuerto obten(Aeropuerto aeropuerto) {
        int pos = indice(aeropuerto);
        if (pos >= 0) return listaAeropuertos.get(pos);
        return null;
    }

    public void agrega(Aeropuerto aeropuerto) throws PersistenciaException {
        listaAeropuertos.add(aeropuerto);
    }

    public void actualiza(Aeropuerto aeropuerto) throws PersistenciaException {
        int pos = indice(aeropuerto);
        if (pos < 0) throw new PersistenciaException("Aeropuerto inexistente");
        listaAeropuertos.set(pos, aeropuerto);
    }

    public void elimina(Aeropuerto aeropuerto) throws PersistenciaException {
        int pos = indice(aeropuerto);
        if (pos < 0) throw new PersistenciaException("El Aeropuerto a eliminar no existe");
        listaAeropuertos.remove(pos);
    }

    public ArrayList<Aeropuerto> lista() {
        return new ArrayList<>(listaAeropuertos);
    }

    public ArrayList<Aeropuerto> listaPorCiudad(int idCiudad) {
        ArrayList<Aeropuerto> resultado = new ArrayList<>();
        for (Aeropuerto aeropuerto : listaAeropuertos) {
            if (aeropuerto.getCiudad() != null &&
                    aeropuerto.getCiudad().getIdCiudad() == idCiudad) {
                resultado.add(aeropuerto);
            }
        }
        return resultado;
    }
}
