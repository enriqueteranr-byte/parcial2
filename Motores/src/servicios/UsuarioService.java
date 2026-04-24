package servicios;

import Modelo.Usuario;
import repositorys.UsuarioRepository;
import java.util.List;

public class UsuarioService {
    private UsuarioRepository usuarioRepo = new UsuarioRepository();

    public void crearUsuario(Usuario u) { usuarioRepo.save(u); }
    public Usuario buscarPorNombre(String nombre) { return usuarioRepo.findByNombre(nombre); }
    public List<Usuario> listarUsuarios() { return usuarioRepo.findAll(); }
}
