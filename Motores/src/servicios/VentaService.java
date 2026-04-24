package servicios;

import Modelo.Venta;
import repositorys.VentaRepository;
import java.util.List;

public class VentaService {
    private VentaRepository ventaRepo = new VentaRepository();

    public void registrarVenta(Venta v) { ventaRepo.save(v); }
    public List<Venta> listarVentas() { return ventaRepo.findAll(); }
    public double calcularTotalVentas() {
        return ventaRepo.findAll().stream().mapToDouble(Venta::getTotal).sum();
    }
}
