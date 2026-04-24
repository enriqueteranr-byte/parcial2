package controllers;

import servicios.VentaService;
import Modelo.Venta;
import java.util.List;

public class VentaController {
    private VentaService ventaService = new VentaService();

    public void registrarVenta(Venta v) { ventaService.registrarVenta(v); }
    public List<Venta> listarVentas() { return ventaService.listarVentas(); }
}
