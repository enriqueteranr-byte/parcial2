package controllers;

import servicios.UsuarioService;
import Modelo.Usuario;
import java.util.List;

public class UsuarioController {
    private UsuarioService usuarioService = new UsuarioService();

    public void crearUsuario(Usuario u) { usuarioService.crearUsuario(u); }
    public Usuario buscarUsuario(String nombre) { return usuarioService.buscarPorNombre(nombre); }
    public List<Usuario> listarUsuarios() { return usuarioService.listarUsuarios(); }
}
