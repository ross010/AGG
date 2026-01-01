package ec.edu.uce.interfaz;

public interface IFachada {
    // ========== GESTIÓN DE PAÍSES ==========
    Pais obten(Pais pais) throws FachadaException;
    void agrega(Pais pais) throws FachadaException;
    void actualiza(Pais pais) throws FachadaException;
    void elimina(Pais pais) throws FachadaException;
    ArrayList<Pais> consultarPaises() throws FachadaException;
    ArrayList<Pais> consultarPaisesPorContinente(String continente) throws FachadaException;

    // ========== GESTIÓN DE CIUDADES ==========
    Ciudad obten(Ciudad ciudad) throws FachadaException;
    void agrega(Ciudad ciudad) throws FachadaException;
    void actualiza(Ciudad ciudad) throws FachadaException;
    void elimina(Ciudad ciudad) throws FachadaException;
    ArrayList<Ciudad> consultarCiudades() throws FachadaException;
    ArrayList<Ciudad> consultarCiudadesPorPais(int idPais) throws FachadaException;

    // ========== GESTIÓN DE AEROPUERTOS ==========
    Aeropuerto obten(Aeropuerto aeropuerto) throws FachadaException;
    void agrega(Aeropuerto aeropuerto) throws FachadaException;
    void actualiza(Aeropuerto aeropuerto) throws FachadaException;
    void elimina(Aeropuerto aeropuerto) throws FachadaException;
    ArrayList<Aeropuerto> consultarAeropuertos() throws FachadaException;
    ArrayList<Aeropuerto> consultarAeropuertosPorCiudad(int idCiudad) throws FachadaException;

    // ========== GESTIÓN DE AVIONES ==========
    Avion obten(Avion avion) throws FachadaException;
    void agrega(Avion avion) throws FachadaException;
    void actualiza(Avion avion) throws FachadaException;
    void elimina(Avion avion) throws FachadaException;
    ArrayList<Avion> consultarAviones() throws FachadaException;

    // ========== GESTIÓN DE AEROLÍNEAS ==========
    Aerolinea obten(Aerolinea aerolinea) throws FachadaException;
    void agrega(Aerolinea aerolinea) throws FachadaException;
    void actualiza(Aerolinea aerolinea) throws FachadaException;
    void elimina(Aerolinea aerolinea) throws FachadaException;
    ArrayList<Aerolinea> consultarAerolineas() throws FachadaException;

    // ========== GESTIÓN DE VUELOS ==========
    Vuelo obten(Vuelo vuelo) throws FachadaException;
    void agrega(Vuelo vuelo) throws FachadaException;
    void actualiza(Vuelo vuelo) throws FachadaException;
    void elimina(Vuelo vuelo) throws FachadaException;
    ArrayList<Vuelo> consultarVuelos() throws FachadaException;
    ArrayList<Vuelo> consultarVuelosPorAerolinea(int idAerolinea) throws FachadaException;
    ArrayList<Vuelo> consultarVuelosDisponibles() throws FachadaException;
    ArrayList<Vuelo> consultarVuelosPorPrecio(double min, double max) throws FachadaException;
    ArrayList<Vuelo> consultarVuelosPorOrigen(String ciudad) throws FachadaException;
    ArrayList<Vuelo> consultarVuelosPorDestino(String ciudad) throws FachadaException;

    // ========== GESTIÓN DE USUARIOS ==========
    Usuario obten(Usuario usuario) throws FachadaException;
    void agrega(Usuario usuario) throws FachadaException;
    void actualiza(Usuario usuario) throws FachadaException;
    void elimina(Usuario usuario) throws FachadaException;
    ArrayList<Usuario> consultarUsuarios() throws FachadaException;
    ArrayList<AgenciaViajes> consultarAgencias() throws FachadaException;
    ArrayList<Administrador> consultarAdministradores() throws FachadaException;
    Usuario verificarCredenciales(String correo, String contrasena) throws FachadaException;

    // ========== GESTIÓN DE RESERVAS ==========
    Reserva obten(Reserva reserva) throws FachadaException;
    void agrega(Reserva reserva) throws FachadaException;
    void actualiza(Reserva reserva) throws FachadaException;
    void elimina(Reserva reserva) throws FachadaException;
    ArrayList<Reserva> consultarReservas() throws FachadaException;
    ArrayList<Reserva> consultarReservasPorUsuario(int idUsuario) throws FachadaException;
    ArrayList<Reserva> consultarReservasPorEstado(String estado) throws FachadaException;
    ArrayList<Reserva> consultarReservasPorVuelo(int numeroVuelo) throws FachadaException;

    // ========== GESTIÓN DE PAGOS ==========
    Pago obten(Pago pago) throws FachadaException;
    void agrega(Pago pago) throws FachadaException;
    void actualiza(Pago pago) throws FachadaException;
    void elimina(Pago pago) throws FachadaException;
    ArrayList<Pago> consultarPagos() throws FachadaException;
    ArrayList<Pago> consultarPagosPorEstado(String estado) throws FachadaException;

}
