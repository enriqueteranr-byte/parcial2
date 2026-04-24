package Modelo;

import java.util.Date;
import java.util.List;

public class Venta {
    private int id;
    private Date fecha;
    private Vendedor vendedor;
    private List<Motor> motores;
    private double total;

    public Venta(int id, Date fecha, Vendedor vendedor, List<Motor> motores) {
        this.id = id;
        this.fecha = fecha;
        this.vendedor = vendedor;
        this.motores = motores;
        this.total = calcularTotal();
    }

    private double calcularTotal() {
        return motores.stream().mapToDouble(Motor::getPrecio).sum();
    }

    public int getId() { return id; }
    public Date getFecha() { return fecha; }
    public Vendedor getVendedor() { return vendedor; }
    public List<Motor> getMotores() { return motores; }
    public double getTotal() { return total; }
}
