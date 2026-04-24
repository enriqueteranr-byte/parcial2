package views;

import controllers.UsuarioController;
import Modelo.Usuario;
import java.util.Scanner;

public class LoginView {
    private UsuarioController usuarioController = new UsuarioController();

    public void mostrarLogin() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Usuario: ");
        String nombre = sc.nextLine();
        System.out.print("Contraseña: ");
        String password = sc.nextLine();

        Usuario u = usuarioController.buscarUsuario(nombre);
        if (u != null && u.getPassword().equals(password)) {
            System.out.println("Bienvenido " + u.getNombre() + " (" + u.getRol() + ")");
        } else {
            System.out.println("Credenciales inválidas");
        }
    }
}
