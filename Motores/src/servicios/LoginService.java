package motores.servicios;

import motores.Modelo.Usuario;
import motores.repositorios.UsuarioRepository;

public class LoginService {
    private UsuarioRepository usuarioRepo;

    public LoginService(UsuarioRepository repo) {
        this.usuarioRepo = repo;
    }

    public Usuario login(String nombre, String password) {
        Usuario u = usuarioRepo.findByNombre(nombre);
        if (u != null && u.validarPassword(password)) {
            return u;
        }
        return null;
    }
}
