package Modelo;

public class Motor {
    private int id;
    private String marca;
    private String modelo;
    private int potenciaHP;
    private String tipo;
    private double precio;
    private int stock;

    public Motor(int id, String marca, String modelo, int potenciaHP, String tipo, double precio, int stock) {
        this.id = id;
        this.marca = marca;
        this.modelo = modelo;
        this.potenciaHP = potenciaHP;
        this.tipo = tipo;
        this.precio = precio;
        this.stock = stock;
    }

    public int getId() { return id; }
    public String getMarca() { return marca; }
    public String getModelo() { return modelo; }
    public int getPotenciaHP() { return potenciaHP; }
    public String getTipo() { return tipo; }
    public double getPrecio() { return precio; }
    public int getStock() { return stock; }

    public void setStock(int stock) { this.stock = stock; }
}

