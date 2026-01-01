package ec.edu.uce;

import ec.edu.uce.fachadas.FachadaArreglos;
import ec.edu.uce.Excepciones.FachadaExcepcion;
import ec.edu.uce.Excepciones.PersistenciaException;
import ec.edu.uce.interfaz.IFachada;
import ec.edu.uce.objetosNegocio.*;
import ec.edu.uce.objetosServicio.Fecha;

import java.util.ArrayList;

public class Prueba {public static void main(String[] args) {
    System.out.println("========================================");
    System.out.println("SISTEMA DE AGENCIA DE VIAJES - PRUEBA");
    System.out.println("========================================\n");

    // Crear la fachada
    IFachada fachada = new FachadaArreglos();

    // ================================================
    // PRUEBA 1: GESTIÓN DE PAÍSES
    // ================================================
    System.out.println("\n--- PRUEBA 1: GESTIÓN DE PAÍSES ---");

    Pais ecuador = new Pais(1, "Ecuador", "EC", "América del Sur");
    Pais colombia = new Pais(2, "Colombia", "CO", "América del Sur");
    Pais peru = new Pais(3, "Perú", "PE", "América del Sur");
    Pais mexico = new Pais(4, "México", "MX", "América del Norte");

    // Agregar países
    try {
        fachada.agrega(ecuador);
        fachada.agrega(colombia);
        fachada.agrega(peru);
        fachada.agrega(mexico);
        System.out.println("✓ Se agregaron 4 países al sistema");
    } catch (FachadaException fe) {
        System.out.println("✗ Error: " + fe.getMessage());
    }

    // Consultar países
    try {
        ArrayList<Pais> listaPaises = fachada.consultarPaises();
        System.out.println("✓ Total de países registrados: " + listaPaises.size());

        ArrayList<Pais> paisesAmerica = fachada.consultarPaisesPorContinente("América del Sur");
        System.out.println("✓ Países de América del Sur: " + paisesAmerica.size());
    } catch (FachadaException fe) {
        System.out.println("✗ Error: " + fe.getMessage());
    }

    // ================================================
    // PRUEBA 2: GESTIÓN DE CIUDADES Y AEROPUERTOS
    // ================================================
    System.out.println("\n--- PRUEBA 2: CIUDADES Y AEROPUERTOS ---");

    Ciudad quito = new Ciudad(1, "Quito", "170150", 2781641, "GMT-5", ecuador);
    Ciudad guayaquil = new Ciudad(2, "Guayaquil", "090150", 2698077, "GMT-5", ecuador);
    Ciudad bogota = new Ciudad(3, "Bogotá", "110111", 7412566, "GMT-5", colombia);

    try {
        fachada.agrega(quito);
        fachada.agrega(guayaquil);
        fachada.agrega(bogota);
        System.out.println("✓ Se agregaron 3 ciudades al sistema");
    } catch (FachadaException fe) {
        System.out.println("✗ Error: " + fe.getMessage());
    }

    Aeropuerto mariscalSucre = new Aeropuerto(1, "Mariscal Sucre", 101, "UIO", "SEQU", quito);
    Aeropuerto joseJoaquin = new Aeropuerto(2, "José Joaquín de Olmedo", 102, "GYE", "SEGU", guayaquil);
    Aeropuerto eldorado = new Aeropuerto(3, "El Dorado", 103, "BOG", "SKBO", bogota);

    try {
        fachada.agrega(mariscalSucre);
        fachada.agrega(joseJoaquin);
        fachada.agrega(eldorado);
        System.out.println("✓ Se agregaron 3 aeropuertos al sistema");
    } catch (FachadaException fe) {
        System.out.println("✗ Error: " + fe.getMessage());
    }

    // ================================================
    // PRUEBA 3: GESTIÓN DE AEROLÍNEAS Y AVIONES
    // ================================================
    System.out.println("\n--- PRUEBA 3: AEROLÍNEAS Y AVIONES ---");

    Aerolinea latam = new Aerolinea(1, "LATAM Airlines", "LATAM Airlines Group S.A.",
            new Fecha(5, 6, 2012), "Comercial");
    Aerolinea avianca = new Aerolinea(2, "Avianca", "Avianca S.A.",
            new Fecha(5, 12, 1919), "Comercial");

    try {
        fachada.agrega(latam);
        fachada.agrega(avianca);
        System.out.println("✓ Se agregaron 2 aerolíneas al sistema");
    } catch (FachadaException fe) {
        System.out.println("✗ Error: " + fe.getMessage());
    }

    Avion boeing737 = new Avion(1, "Boeing 737-800", "HC-CGK", 180, 162, 18, 2010);
    Avion airbusA320 = new Avion(2, "Airbus A320", "HC-CPZ", 174, 156, 18, 2015);

    try {
        fachada.agrega(boeing737);
        fachada.agrega(airbusA320);
        System.out.println("✓ Se agregaron 2 aviones al sistema");
    } catch (FachadaException fe) {
        System.out.println("✗ Error: " + fe.getMessage());
    }

    // ================================================
    // PRUEBA 4: GESTIÓN DE VUELOS
    // ================================================
    System.out.println("\n--- PRUEBA 4: GESTIÓN DE VUELOS ---");

    Origen origenQuito = new Origen(1, new Fecha(15, 12, 2025), "A12", mariscalSucre);
    Destino destinoBogota = new Destino(1, new Fecha(15, 12, 2025), "B5", eldorado);

    Vuelo vuelo1 = new Vuelo(1001, origenQuito, destinoBogota, 150, 250.00, boeing737, latam);

    Origen origenGuayaquil = new Origen(2, new Fecha(16, 12, 2025), "C3", joseJoaquin);
    Destino destinoQuito = new Destino(2, new Fecha(16, 12, 2025), "A8", mariscalSucre);

    Vuelo vuelo2 = new Vuelo(1002, origenGuayaquil, destinoQuito, 120, 85.00, airbusA320, avianca);

    try {
        fachada.agrega(vuelo1);
        fachada.agrega(vuelo2);
        System.out.println("✓ Se agregaron 2 vuelos al sistema");
    } catch (FachadaException fe) {
        System.out.println("✗ Error: " + fe.getMessage());
    }

    // Consultar vuelos disponibles
    try {
        ArrayList<Vuelo> vuelosDisponibles = fachada.consultarVuelosDisponibles();
        System.out.println("✓ Vuelos disponibles: " + vuelosDisponibles.size());
        for (Vuelo v : vuelosDisponibles) {
            System.out.println(v);
        }
    } catch (FachadaException fe) {
        System.out.println("✗ Error: " + fe.getMessage());
    }

    // Consultar vuelos por aerolínea
    try {
        ArrayList<Vuelo> vuelosLatam = fachada.consultarVuelosPorAerolinea(1);
        System.out.println("\n✓ Vuelos de LATAM: " + vuelosLatam.size());
    } catch (FachadaException fe) {
        System.out.println("✗ Error: " + fe.getMessage());
    }

    // ================================================
    // PRUEBA 5: GESTIÓN DE USUARIOS
    // ================================================
    System.out.println("\n--- PRUEBA 5: GESTIÓN DE USUARIOS ---");

    Identificacion idCliente = new Identificacion("Juan Pérez", "juan@mail.com", "pass123", 1234567890);
    AgenciaViajes agencia1 = new AgenciaViajes(1, "Viajes Express", "viajes@mail.com",
            "admin123", idCliente, 100, "1234567890001",
            "Av. Amazonas", "02-2345678", "www.viajesexpress.com");

    Identificacion idAdmin = new Identificacion("María Admin", "admin@mail.com", "admin456", 1987654321);
    Administrador admin1 = new Administrador(2, "María Admin", "admin@mail.com",
            "admin456", idAdmin, 1, "Gerente");

    try {
        fachada.agrega(agencia1);
        fachada.agrega(admin1);
        System.out.println("✓ Se agregaron 2 usuarios (1 agencia + 1 admin)");
    } catch (FachadaException fe) {
        System.out.println("✗ Error: " + fe.getMessage());
    }

    // Verificar credenciales
    try {
        Usuario usuarioLogin = fachada.verificarCredenciales("admin@mail.com", "admin456");
        if (usuarioLogin != null) {
            System.out.println("✓ Login exitoso: " + usuarioLogin.getNombre() +
                    " - Tipo: " + usuarioLogin.definirClase());
        }
    } catch (FachadaException fe) {
        System.out.println("✗ Error: " + fe.getMessage());
    }

    // ================================================
    // PRUEBA 6: GESTIÓN DE RESERVAS Y PAGOS
    // ================================================
    System.out.println("\n--- PRUEBA 6: RESERVAS Y PAGOS ---");

    Reserva reserva1 = new Reserva(1, new Fecha(10, 12, 2025), "Económica",
            "Confirmada", agencia1, vuelo1);

    try {
        fachada.agrega(reserva1);
        System.out.println("✓ Se creó la reserva #" + reserva1.getIdReserva());
    } catch (FachadaException fe) {
        System.out.println("✗ Error: " + fe.getMessage());
    }

    Pago pago1 = new Pago(1, "Tarjeta de Crédito", new Fecha(10, 12, 2025),
            "Pagado", 250.00, reserva1);

    try {
        fachada.agrega(pago1);
        System.out.println("✓ Se registró el pago #" + pago1.getIdPago());
        System.out.println(pago1);
    } catch (FachadaException fe) {
        System.out.println("✗ Error: " + fe.getMessage());
    }

    // Consultar reservas por usuario
    try {
        ArrayList<Reserva> reservasUsuario = fachada.consultarReservasPorUsuario(1);
        System.out.println("\n✓ Reservas del usuario: " + reservasUsuario.size());
        for (Reserva r : reservasUsuario) {
            System.out.println(r);
        }
    } catch (FachadaException fe) {
        System.out.println("✗ Error: " + fe.getMessage());
    }

    // ================================================
    // RESUMEN FINAL
    // ================================================
    System.out.println("\n========================================");
    System.out.println("RESUMEN DEL SISTEMA");
    System.out.println("========================================");

    try {
        System.out.println("Países registrados: " + fachada.consultarPaises().size());
        System.out.println("Ciudades registradas: " + fachada.consultarCiudades().size());
        System.out.println("Aeropuertos registrados: " + fachada.consultarAeropuertos().size());
        System.out.println("Aerolíneas registradas: " + fachada.consultarAerolineas().size());
        System.out.println("Aviones registrados: " + fachada.consultarAviones().size());
        System.out.println("Vuelos registrados: " + fachada.consultarVuelos().size());
        System.out.println("Usuarios registrados: " + fachada.consultarUsuarios().size());
        System.out.println("Reservas registradas: " + fachada.consultarReservas().size());
        System.out.println("Pagos registrados: " + fachada.consultarPagos().size());
    } catch (FachadaException fe) {
        System.out.println("✗ Error: " + fe.getMessage());
    }

    System.out.println("\n========================================");
    System.out.println("PRUEBA COMPLETADA EXITOSAMENTE");
    System.out.println("========================================");
}
}