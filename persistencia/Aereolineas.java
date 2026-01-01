package ec.edu.uce.persistencia;

public class Aereolineas {
    protected ArrayList<Aerolinea> listaAerolineas;

    public Aerolineas(int capacidadInicial) {
        this.listaAerolineas = new ArrayList<>(capacidadInicial);
    }

    public int indice(Aerolinea aerolinea) {
        return listaAerolineas.indexOf(aerolinea);
    }

    public Aerolinea obten(Aerolinea aerolinea) {
        int pos = indice(aerolinea);
        if (pos >= 0) return listaAerolineas.get(pos);
        return null;
    }

    public void agrega(Aerolinea aerolinea) throws PersistenciaException {
        listaAerolineas.add(aerolinea);
    }

    public void actualiza(Aerolinea aerolinea) throws PersistenciaException {
        int pos = indice(aerolinea);
        if (pos < 0) throw new PersistenciaException("Aerolínea inexistente");
        listaAerolineas.set(pos, aerolinea);
    }

    public void elimina(Aerolinea aerolinea) throws PersistenciaException {
        int pos = indice(aerolinea);
        if (pos < 0) throw new PersistenciaException("La Aerolínea a eliminar no existe");
        listaAerolineas.remove(pos);
    }

    public ArrayList<Aerolinea> lista() {
        return new ArrayList<>(listaAerolineas);
    }
}
