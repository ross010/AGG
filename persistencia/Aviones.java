package ec.edu.uce.persistencia;

import ec.edu.uce.Excepciones.PersistenciaException;
import ec.edu.uce.objetosNegocio.Avion;

import java.util.ArrayList;

public class Aviones {
    protected ArrayList<Avion> listaAviones;

    public Aviones(int capacidadInicial) {
        this.listaAviones = new ArrayList<>(capacidadInicial);
    }

    public int indice(Avion avion) {
        return listaAviones.indexOf(avion);
    }

    public Avion obten(Avion avion) {
        int pos = indice(avion);
        if (pos >= 0) return listaAviones.get(pos);
        return null;
    }

    public void agrega(Avion avion) throws PersistenciaException {
        listaAviones.add(avion);
    }

    public void actualiza(Avion avion) throws PersistenciaException {
        int pos = indice(avion);
        if (pos < 0) throw new PersistenciaException("Avión inexistente");
        listaAviones.set(pos, avion);
    }

    public void elimina(Avion avion) throws PersistenciaException {
        int pos = indice(avion);
        if (pos < 0) throw new PersistenciaException("El Avión a eliminar no existe");
        listaAviones.remove(pos);
    }

    public ArrayList<Avion> lista() {
        return new ArrayList<>(listaAviones);
    }
}