package Modelo;

public class Vendedor extends Usuario {
    public Vendedor(int id, String nombre, String password) {
        super(id, nombre, "VENDEDOR", password);
    }
}
