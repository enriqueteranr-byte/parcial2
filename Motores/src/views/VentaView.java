package views;

import controllers.VentaController;
import Modelo.Venta;
import Modelo.Vendedor;
import Modelo.Motor;
import java.util.*;

public class VentaView {
    private VentaController ventaController = new VentaController();

    public void registrarVenta(Vendedor vendedor, List<Motor> motores) {
        Venta v = new Venta(0, new Date(), vendedor, motores);
        ventaController.registrarVenta(v);
        System.out.println("Venta registrada. Total: " + v.getTotal());
    }

    public void mostrarVentas() {
        ventaController.listarVentas().forEach(v ->
                System.out.println("Venta #" + v.getId() + " - Total: " + v.getTotal())
        );
    }
}
