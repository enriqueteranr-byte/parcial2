package Modelo;

public class Usuario {
    private int id;
    private String nombre;
    private String rol;
    private String password;

    public Usuario(int id, String nombre, String rol, String password) {
        this.id = id;
        this.nombre = nombre;
        this.rol = rol;
        this.password = password;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getRol() { return rol; }
    public String getPassword() { return password; }
}
