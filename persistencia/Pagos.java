package ec.edu.uce.persistencia;

public class Pagos {
    protected ArrayList<Pago> listaPagos;

    public Pagos(int capacidadInicial) {
        this.listaPagos = new ArrayList<>(capacidadInicial);
    }

    public int indice(Pago pago) {
        return listaPagos.indexOf(pago);
    }

    public Pago obten(Pago pago) {
        int pos = indice(pago);
        if (pos >= 0) return listaPagos.get(pos);
        return null;
    }

    public void agrega(Pago pago) throws PersistenciaException {
        listaPagos.add(pago);
    }

    public void actualiza(Pago pago) throws PersistenciaException {
        int pos = indice(pago);
        if (pos < 0) throw new PersistenciaException("Pago inexistente");
        listaPagos.set(pos, pago);
    }

    public void elimina(Pago pago) throws PersistenciaException {
        int pos = indice(pago);
        if (pos < 0) throw new PersistenciaException("El Pago a eliminar no existe");
        listaPagos.remove(pos);
    }

    public ArrayList<Pago> lista() {
        return new ArrayList<>(listaPagos);
    }

    public ArrayList<Pago> listaPorEstado(String estado) {
        ArrayList<Pago> resultado = new ArrayList<>();
        for (Pago pago : listaPagos) {
            if (estado.equals(pago.getEstado())) {
                resultado.add(pago);
            }
        }
        return resultado;
    }
}
