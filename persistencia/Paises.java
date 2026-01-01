package ec.edu.uce.persistencia;

import ec.edu.uce.Excepciones.PersistenciaException;
import ec.edu.uce.objetosNegocio.Pais;

import java.util.ArrayList;

public class Paises {
    protected ArrayList<Pais> listaPaises;

    /**
     * Constructor que inicializa la colección
     */
    public Paises(int capacidadInicial) {
        this.listaPaises = new ArrayList<>(capacidadInicial);
    }

    /**
     * Busca la posición de un país en la colección
     */
    public int indice(Pais pais) {
        return listaPaises.indexOf(pais);
    }

    /**
     * Obtiene un país de la colección
     */
    public Pais obten(Pais pais) {
        int pos = indice(pais);
        if (pos >= 0) return listaPaises.get(pos);
        return null;
    }

    /**
     * Agrega un país a la colección
     */
    public void agrega(Pais pais) throws PersistenciaException {
        listaPaises.add(pais);
    }

    /**
     * Actualiza un país en la colección
     */
    public void actualiza(Pais pais) throws PersistenciaException {
        int pos = indice(pais);
        if (pos < 0) throw new PersistenciaException("País inexistente");
        listaPaises.set(pos, pais);
    }

    /**
     * Elimina un país de la colección
     */
    public void elimina(Pais pais) throws PersistenciaException {
        int pos = indice(pais);
        if (pos < 0) throw new PersistenciaException("El País a eliminar no existe");
        listaPaises.remove(pos);
    }

    /**
     * Retorna lista completa de países
     */
    public ArrayList<Pais> lista() {
        return new ArrayList<>(listaPaises);
    }

    /**
     * Lista países por continente
     */
    public ArrayList<Pais> listaPorContinente(String continente) {
        ArrayList<Pais> resultado = new ArrayList<>();
        for (Pais pais : listaPaises) {
            if (continente.equals(pais.getContinente())) {
                resultado.add(pais);
            }
        }
        return resultado;
    }
}