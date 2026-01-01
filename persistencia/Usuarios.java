package ec.edu.uce.persistencia;

import java.util.ArrayList;

public class Usuarios {
    protected ArrayList<Usuario> listaUsuarios;

    /**
     * Constructor que inicializa la colección
     */
    public Usuarios(int capacidadInicial) {
        this.listaUsuarios = new ArrayList<>(capacidadInicial);
    }

    /**
     * Busca la posición de un usuario en la colección
     */
    public int indice(Usuario usuario) {
        return listaUsuarios.indexOf(usuario);
    }

    /**
     * Obtiene un usuario de la colección
     */
    public Usuario obten(Usuario usuario) {
        int pos = indice(usuario);
        if (pos >= 0) return listaUsuarios.get(pos);
        return null;
    }

    /**
     * Agrega un usuario a la colección
     */
    public void agrega(Usuario usuario) throws PersistenciaException {
        listaUsuarios.add(usuario);
    }

    /**
     * Actualiza un usuario en la colección
     */
    public void actualiza(Usuario usuario) throws PersistenciaException {
        int pos = indice(usuario);
        if (pos < 0) throw new PersistenciaException("Usuario inexistente");
        listaUsuarios.set(pos, usuario);
    }

    /**
     * Elimina un usuario de la colección
     */
    public void elimina(Usuario usuario) throws PersistenciaException {
        int pos = indice(usuario);
        if (pos < 0) throw new PersistenciaException("El Usuario a eliminar no existe");
        listaUsuarios.remove(pos);
    }

    /**
     * Retorna lista completa de usuarios
     */
    public ArrayList<Usuario> lista() {
        return new ArrayList<>(listaUsuarios);
    }

    /**
     * Lista solo agencias de viajes
     */
    public ArrayList<AgenciaViajes> listaAgencias() {
        ArrayList<AgenciaViajes> resultado = new ArrayList<>();
        for (Usuario usuario : listaUsuarios) {
            if (usuario instanceof AgenciaViajes) {
                resultado.add((AgenciaViajes) usuario);
            }
        }
        return resultado;
    }

    /**
     * Lista solo administradores
     */
    public ArrayList<Administrador> listaAdministradores() {
        ArrayList<Administrador> resultado = new ArrayList<>();
        for (Usuario usuario : listaUsuarios) {
            if (usuario instanceof Administrador) {
                resultado.add((Administrador) usuario);
            }
        }
        return resultado;
    }

    /**
     * Busca usuario por correo
     */
    public Usuario buscarPorCorreo(String correo) {
        for (Usuario usuario : listaUsuarios) {
            if (correo.equals(usuario.getCorreo())) {
                return usuario;
            }
        }
        return null;
    }

    /**
     * Verifica credenciales de login
     */
    public Usuario verificarCredenciales(String correo, String contrasena) {
        for (Usuario usuario : listaUsuarios) {
            if (correo.equals(usuario.getCorreo()) &&
                    contrasena.equals(usuario.getContrasena())) {
                return usuario;
            }
        }
        return null;
    }
}
