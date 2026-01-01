package ec.edu.uce.fachadas;

import ec.edu.uce.interfaz.IFachada;
import ec.edu.uce.persistencia.*;

public class FachadaArreglos implements IFachada {
    // Catálogos de persistencia
    private Paises catalogoPaises;
    private Ciudades catalogoCiudades;
    private Aeropuertos catalogoAeropuertos;
    private Aviones catalogoAviones;
    private Aerolineas catalogoAerolineas;
    private Vuelos catalogoVuelos;
    private Usuarios catalogoUsuarios;
    private Reservas catalogoReservas;
    private Pagos catalogoPagos;

    /**
     * Constructor que inicializa todos los catálogos
     */
    public FachadaArreglos() {
        catalogoPaises = new Paises(50);
        catalogoCiudades = new Ciudades(200);
        catalogoAeropuertos = new Aeropuertos(100);
        catalogoAviones = new Aviones(100);
        catalogoAerolineas = new Aerolineas(50);
        catalogoVuelos = new Vuelos(500);
        catalogoUsuarios = new Usuarios(200);
        catalogoReservas = new Reservas(1000);
        catalogoPagos = new Pagos(1000);
    }

    // ===============================================================
    // GESTIÓN DE PAÍSES
    // ===============================================================

    @Override
    public Pais obten(Pais pais) throws FachadaException {
        return catalogoPaises.obten(pais);
    }

    @Override
    public void agrega(Pais pais) throws FachadaException {
        Pais paisBuscado = catalogoPaises.obten(pais);
        if (paisBuscado != null)
            throw new FachadaException("País repetido");
        try {
            catalogoPaises.agrega(pais);
        } catch (PersistenciaException pe) {
            throw new FachadaException("No se puede agregar el país", pe);
        }
    }

    @Override
    public void actualiza(Pais pais) throws FachadaException {
        try {
            catalogoPaises.actualiza(pais);
        } catch (PersistenciaException pe) {
            throw new FachadaException("No se puede actualizar el país", pe);
        }
    }

    @Override
    public void elimina(Pais pais) throws FachadaException {
        try {
            catalogoPaises.elimina(pais);
        } catch (PersistenciaException pe) {
            throw new FachadaException("No se puede eliminar el país", pe);
        }
    }

    @Override
    public ArrayList<Pais> consultarPaises() throws FachadaException {
        return catalogoPaises.lista();
    }

    @Override
    public ArrayList<Pais> consultarPaisesPorContinente(String continente) throws FachadaException {
        return catalogoPaises.listaPorContinente(continente);
    }

    // ===============================================================
    // GESTIÓN DE CIUDADES
    // ===============================================================

    @Override
    public Ciudad obten(Ciudad ciudad) throws FachadaException {
        return catalogoCiudades.obten(ciudad);
    }

    @Override
    public void agrega(Ciudad ciudad) throws FachadaException {
        Ciudad ciudadBuscada = catalogoCiudades.obten(ciudad);
        if (ciudadBuscada != null)
            throw new FachadaException("Ciudad repetida");
        try {
            catalogoCiudades.agrega(ciudad);
        } catch (PersistenciaException pe) {
            throw new FachadaException("No se puede agregar la ciudad", pe);
        }
    }

    @Override
    public void actualiza(Ciudad ciudad) throws FachadaException {
        try {
            catalogoCiudades.actualiza(ciudad);
        } catch (PersistenciaException pe) {
            throw new FachadaException("No se puede actualizar la ciudad", pe);
        }
    }

    @Override
    public void elimina(Ciudad ciudad) throws FachadaException {
        try {
            catalogoCiudades.elimina(ciudad);
        } catch (PersistenciaException pe) {
            throw new FachadaException("No se puede eliminar la ciudad", pe);
        }
    }

    @Override
    public ArrayList<Ciudad> consultarCiudades() throws FachadaException {
        return catalogoCiudades.lista();
    }

    @Override
    public ArrayList<Ciudad> consultarCiudadesPorPais(int idPais) throws FachadaException {
        return catalogoCiudades.listaPorPais(idPais);
    }

    // ===============================================================
    // GESTIÓN DE AEROPUERTOS
    // ===============================================================

    @Override
    public Aeropuerto obten(Aeropuerto aeropuerto) throws FachadaException {
        return catalogoAeropuertos.obten(aeropuerto);
    }

    @Override
    public void agrega(Aeropuerto aeropuerto) throws FachadaException {
        Aeropuerto aeropuertoBuscado = catalogoAeropuertos.obten(aeropuerto);
        if (aeropuertoBuscado != null)
            throw new FachadaException("Aeropuerto repetido");
        try {
            catalogoAeropuertos.agrega(aeropuerto);
        } catch (PersistenciaException pe) {
            throw new FachadaException("No se puede agregar el aeropuerto", pe);
        }
    }

    @Override
    public void actualiza(Aeropuerto aeropuerto) throws FachadaException {
        try {
            catalogoAeropuertos.actualiza(aeropuerto);
        } catch (PersistenciaException pe) {
            throw new FachadaException("No se puede actualizar el aeropuerto", pe);
        }
    }

    @Override
    public void elimina(Aeropuerto aeropuerto) throws FachadaException {
        try {
            catalogoAeropuertos.elimina(aeropuerto);
        } catch (PersistenciaException pe) {
            throw new FachadaException("No se puede eliminar el aeropuerto", pe);
        }
    }

    @Override
    public ArrayList<Aeropuerto> consultarAeropuertos() throws FachadaException {
        return catalogoAeropuertos.lista();
    }

    @Override
    public ArrayList<Aeropuerto> consultarAeropuertosPorCiudad(int idCiudad) throws FachadaException {
        return catalogoAeropuertos.listaPorCiudad(idCiudad);
    }
// ===============================================================
    // GESTIÓN DE AVIONES
    // ===============================================================

    @Override
    public Avion obten(Avion avion) throws FachadaException {
        return catalogoAviones.obten(avion);
    }

    @Override
    public void agrega(Avion avion) throws FachadaException {
        Avion avionBuscado = catalogoAviones.obten(avion);
        if (avionBuscado != null)
            throw new FachadaException("Avión repetido");
        try {
            catalogoAviones.agrega(avion);
        } catch (PersistenciaException pe) {
            throw new FachadaException("No se puede agregar el avión", pe);
        }
    }

    @Override
    public void actualiza(Avion avion) throws FachadaException {
        try {
            catalogoAviones.actualiza(avion);
        } catch (PersistenciaException pe) {
            throw new FachadaException("No se puede actualizar el avión", pe);
        }
    }

    @Override
    public void elimina(Avion avion) throws FachadaException {
        try {
            catalogoAviones.elimina(avion);
        } catch (PersistenciaException pe) {
            throw new FachadaException("No se puede eliminar el avión", pe);
        }
    }

    @Override
    public ArrayList<Avion> consultarAviones() throws FachadaException {
        return catalogoAviones.lista();
    }

    // ===============================================================
    // GESTIÓN DE AEROLÍNEAS
    // ===============================================================

    @Override
    public Aerolinea obten(Aerolinea aerolinea) throws FachadaException {
        return catalogoAerolineas.obten(aerolinea);
    }

    @Override
    public void agrega(Aerolinea aerolinea) throws FachadaException {
        Aerolinea aerolineaBuscada = catalogoAerolineas.obten(aerolinea);
        if (aerolineaBuscada != null)
            throw new FachadaException("Aerolínea repetida");
        try {
            catalogoAerolineas.agrega(aerolinea);
        } catch (PersistenciaException pe) {
            throw new FachadaException("No se puede agregar la aerolínea", pe);
        }
    }

    @Override
    public void actualiza(Aerolinea aerolinea) throws FachadaException {
        try {
            catalogoAerolineas.actualiza(aerolinea);
        } catch (PersistenciaException pe) {
            throw new FachadaException("No se puede actualizar la aerolínea", pe);
        }
    }

    @Override
    public void elimina(Aerolinea aerolinea) throws FachadaException {
        try {
            catalogoAerolineas.elimina(aerolinea);
        } catch (PersistenciaException pe) {
            throw new FachadaException("No se puede eliminar la aerolínea", pe);
        }
    }

    @Override
    public ArrayList<Aerolinea> consultarAerolineas() throws FachadaException {
        return catalogoAerolineas.lista();
    }

    // ===============================================================
    // GESTIÓN DE VUELOS
    // ===============================================================

    @Override
    public Vuelo obten(Vuelo vuelo) throws FachadaException {
        return catalogoVuelos.obten(vuelo);
    }

    @Override
    public void agrega(Vuelo vuelo) throws FachadaException {
        Vuelo vueloBuscado = catalogoVuelos.obten(vuelo);
        if (vueloBuscado != null)
            throw new FachadaException("Vuelo repetido");
        try {
            catalogoVuelos.agrega(vuelo);
        } catch (PersistenciaException pe) {
            throw new FachadaException("No se puede agregar el vuelo", pe);
        }
    }

    @Override
    public void actualiza(Vuelo vuelo) throws FachadaException {
        try {
            catalogoVuelos.actualiza(vuelo);
        } catch (PersistenciaException pe) {
            throw new FachadaException("No se puede actualizar el vuelo", pe);
        }
    }

    @Override
    public void elimina(Vuelo vuelo) throws FachadaException {
        try {
            catalogoVuelos.elimina(vuelo);
        } catch (PersistenciaException pe) {
            throw new FachadaException("No se puede eliminar el vuelo", pe);
        }
    }

    @Override
    public ArrayList<Vuelo> consultarVuelos() throws FachadaException {
        return catalogoVuelos.lista();
    }

    @Override
    public ArrayList<Vuelo> consultarVuelosPorAerolinea(int idAerolinea) throws FachadaException {
        return catalogoVuelos.listaPorAerolinea(idAerolinea);
    }

    @Override
    public ArrayList<Vuelo> consultarVuelosDisponibles() throws FachadaException {
        return catalogoVuelos.listaConDisponibilidad();
    }

    @Override
    public ArrayList<Vuelo> consultarVuelosPorPrecio(double min, double max) throws FachadaException {
        return catalogoVuelos.listaPorPrecio(min, max);
    }

    @Override
    public ArrayList<Vuelo> consultarVuelosPorOrigen(String ciudad) throws FachadaException {
        return catalogoVuelos.listaPorOrigen(ciudad);
    }

    @Override
    public ArrayList<Vuelo> consultarVuelosPorDestino(String ciudad) throws FachadaException {
        return catalogoVuelos.listaPorDestino(ciudad);
    }

    // ===============================================================
    // GESTIÓN DE USUARIOS
    // ===============================================================

    @Override
    public Usuario obten(Usuario usuario) throws FachadaException {
        return catalogoUsuarios.obten(usuario);
    }

    @Override
    public void agrega(Usuario usuario) throws FachadaException {
        Usuario usuarioBuscado = catalogoUsuarios.obten(usuario);
        if (usuarioBuscado != null)
            throw new FachadaException("Usuario repetido");
        try {
            catalogoUsuarios.agrega(usuario);
        } catch (PersistenciaException pe) {
            throw new FachadaException("No se puede agregar el usuario", pe);
        }
    }

    @Override
    public void actualiza(Usuario usuario) throws FachadaException {
        try {
            catalogoUsuarios.actualiza(usuario);
        } catch (PersistenciaException pe) {
            throw new FachadaException("No se puede actualizar el usuario", pe);
        }
    }

    @Override
    public void elimina(Usuario usuario) throws FachadaException {
        try {
            catalogoUsuarios.elimina(usuario);
        } catch (PersistenciaException pe) {
            throw new FachadaException("No se puede eliminar el usuario", pe);
        }
    }

    @Override
    public ArrayList<Usuario> consultarUsuarios() throws FachadaException {
        return catalogoUsuarios.lista();
    }

    @Override
    public ArrayList<AgenciaViajes> consultarAgencias() throws FachadaException {
        return catalogoUsuarios.listaAgencias();
    }

    @Override
    public ArrayList<Administrador> consultarAdministradores() throws FachadaException {
        return catalogoUsuarios.listaAdministradores();
    }

    @Override
    public Usuario verificarCredenciales(String correo, String contrasena) throws FachadaException {
        return catalogoUsuarios.verificarCredenciales(correo, contrasena);
    }

    // ===============================================================
    // GESTIÓN DE RESERVAS
    // ===============================================================

    @Override
    public Reserva obten(Reserva reserva) throws FachadaException {
        return catalogoReservas.obten(reserva);
    }

    @Override
    public void agrega(Reserva reserva) throws FachadaException {
        Reserva reservaBuscada = catalogoReservas.obten(reserva);
        if (reservaBuscada != null)
            throw new FachadaException("Reserva repetida");
        try {
            catalogoReservas.agrega(reserva);
        } catch (PersistenciaException pe) {
            throw new FachadaException("No se puede agregar la reserva", pe);
        }
    }

    @Override
    public void actualiza(Reserva reserva) throws FachadaException {
        try {
            catalogoReservas.actualiza(reserva);
        } catch (PersistenciaException pe) {
            throw new FachadaException("No se puede actualizar la reserva", pe);
        }
    }

    @Override
    public void elimina(Reserva reserva) throws FachadaException {
        try {
            catalogoReservas.elimina(reserva);
        } catch (PersistenciaException pe) {
            throw new FachadaException("No se puede eliminar la reserva", pe);
        }
    }

    @Override
    public ArrayList<Reserva> consultarReservas() throws FachadaException {
        return catalogoReservas.lista();
    }

    @Override
    public ArrayList<Reserva> consultarReservasPorUsuario(int idUsuario) throws FachadaException {
        return catalogoReservas.listaPorUsuario(idUsuario);
    }

    @Override
    public ArrayList<Reserva> consultarReservasPorEstado(String estado) throws FachadaException {
        return catalogoReservas.listaPorEstado(estado);
    }

    @Override
    public ArrayList<Reserva> consultarReservasPorVuelo(int numeroVuelo) throws FachadaException {
        return catalogoReservas.listaPorVuelo(numeroVuelo);
    }

    // ===============================================================
    // GESTIÓN DE PAGOS
    // ===============================================================

    @Override
    public Pago obten(Pago pago) throws FachadaException {
        return catalogoPagos.obten(pago);
    }

    @Override
    public void agrega(Pago pago) throws FachadaException {
        Pago pagoBuscado = catalogoPagos.obten(pago);
        if (pagoBuscado != null)
            throw new FachadaException("Pago repetido");
        try {
            catalogoPagos.agrega(pago);
        } catch (PersistenciaException pe) {
            throw new FachadaException("No se puede agregar el pago", pe);
        }
    }

    @Override
    public void actualiza(Pago pago) throws FachadaException {
        try {
            catalogoPagos.actualiza(pago);
        } catch (PersistenciaException pe) {
            throw new FachadaException("No se puede actualizar el pago", pe);
        }
    }

    @Override
    public void elimina(Pago pago) throws FachadaException {
        try {
            catalogoPagos.elimina(pago);
        } catch (PersistenciaException pe) {
            throw new FachadaException("No se puede eliminar el pago", pe);
        }
    }

    @Override
    public ArrayList<Pago> consultarPagos() throws FachadaException {
        return catalogoPagos.lista();
    }

    @Override
    public ArrayList<Pago> consultarPagosPorEstado(String estado) throws FachadaException {
        return catalogoPagos.listaPorEstado(estado);
    }
}