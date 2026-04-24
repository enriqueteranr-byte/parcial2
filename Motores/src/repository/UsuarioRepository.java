package repositorys;

import Modelo.Usuario;
import java.util.ArrayList;
import java.util.List;

public class UsuarioRepository {
    private List<Usuario> usuarios = new ArrayList<>();

    public void save(Usuario u) { usuarios.add(u); }
    public Usuario findByNombre(String nombre) {
        return usuarios.stream()
                .filter(u -> u.getNombre().equalsIgnoreCase(nombre))
                .findFirst()
                .orElse(null);
    }
    public List<Usuario> findAll() { return usuarios; }
}
