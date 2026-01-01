package ec.edu.uce.persistencia;

import ec.edu.uce.Excepciones.PersistenciaException;
import ec.edu.uce.objetosNegocio.Ciudad;

import java.util.ArrayList;

public class Ciudades {
    protected ArrayList<Ciudad> listaCiudades;

    public Ciudades(int capacidadInicial) {
        this.listaCiudades = new ArrayList<>(capacidadInicial);
    }

    public int indice(Ciudad ciudad) {
        return listaCiudades.indexOf(ciudad);
    }

    public Ciudad obten(Ciudad ciudad) {
        int pos = indice(ciudad);
        if (pos >= 0) return listaCiudades.get(pos);
        return null;
    }

    public void agrega(Ciudad ciudad) throws PersistenciaException {
        listaCiudades.add(ciudad);
    }

    public void actualiza(Ciudad ciudad) throws PersistenciaException {
        int pos = indice(ciudad);
        if (pos < 0) throw new PersistenciaException("Ciudad inexistente");
        listaCiudades.set(pos, ciudad);
    }

    public void elimina(Ciudad ciudad) throws PersistenciaException {
        int pos = indice(ciudad);
        if (pos < 0) throw new PersistenciaException("La Ciudad a eliminar no existe");
        listaCiudades.remove(pos);
    }

    public ArrayList<Ciudad> lista() {
        return new ArrayList<>(listaCiudades);
    }

    public ArrayList<Ciudad> listaPorPais(int idPais) {
        ArrayList<Ciudad> resultado = new ArrayList<>();
        for (Ciudad ciudad : listaCiudades) {
            if (ciudad.getPais() != null && ciudad.getPais().getIdPais() == idPais) {
                resultado.add(ciudad);
            }
        }
        return resultado;
    }
}
