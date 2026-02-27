package com.burgerzona.main;

import com.burgerzona.dao.UsuarioDAO;
import com.burgerzona.model.Usuario;

import java.util.List;

/**
 * Clase principal del sistema Burger Zona.
 * Evidencia: GA7-220501096-AA2-EV01
 */
public class Main {

    public static void main(String[] args) {

        UsuarioDAO usuarioDAO = new UsuarioDAO();

        // ==============================
        // 1 INSERTAR USUARIO
        // ==============================
        Usuario nuevoUsuario = new Usuario();
        nuevoUsuario.setNombre("Juan Perez");
        nuevoUsuario.setCorreo("juan3@test.com");
        nuevoUsuario.setContrasena("1234");
        nuevoUsuario.setRol("Cliente");

        if (usuarioDAO.insertarUsuario(nuevoUsuario)) {
            System.out.println("Usuario insertado correctamente.");
        } else {
            System.out.println("Error al insertar usuario.");
        }

        // ==============================
        // 2 LISTA DE USUARIOS
        // ==============================
        System.out.println("\nLista de usuarios:");
        List<Usuario> lista = usuarioDAO.listarUsuarios();

        for (Usuario u : lista) {
            System.out.println("ID: " + u.getIdUsuario()
                    + " | Nombre: " + u.getNombre()
                    + " | Correo: " + u.getCorreo()
                    + " | Rol: " + u.getRol());
        }

        // ==============================
        // 3 ACTUALIZAR USUARIO
        // ==============================
        if (!lista.isEmpty()) {
            Usuario usuarioActualizar = lista.get(0);
            usuarioActualizar.setNombre("Juan Actualizado");

            if (usuarioDAO.actualizarUsuario(usuarioActualizar)) {
                System.out.println("\nUsuario actualizado correctamente.");
            } else {
                System.out.println("\nError al actualizar usuario.");
            }
        }

        // ==============================
        //4️ ELIMINAR USUARIO
        // ==============================
        if (!lista.isEmpty()) {
            int idEliminar = lista.get(lista.size() - 1).getIdUsuario();

            if (usuarioDAO.eliminarUsuario(idEliminar)) {
                System.out.println("Usuario eliminado correctamente.");
            } else {
                System.out.println("Error al eliminar usuario.");
            }
        }

        System.out.println("\nProceso finalizado.");
    }
}
