package motores.views;

import motores.controllers.UsuarioController;
import motores.Modelo.Usuario;
import java.util.List;

public class UsuarioView {
    private UsuarioController usuarioController;

    public UsuarioView(usuarioController controller) {
        this.usuarioController = controller;
    }

    public void mostrarUsuarios() {
        List<Usuario> usuarios = usuarioController.listarUsuarios();
        for (Usuario u : usuarios) {
            System.out.println(u.getNombre() + " - Rol: " + u.getRol());
        }
    }
}
