package motores.controllers;

import motores.Modelo.Usuario;
import motores.servicios.LoginService;
import motores.repositorios.UsuarioRepository;

public class LoginController {
    private LoginService loginService;

    public LoginController() {
        this.loginService = new LoginService(new UsuarioRepository());
    }

    public Usuario autenticar(String nombre, String password) {
        return loginService.login(nombre, password);
    }
}
