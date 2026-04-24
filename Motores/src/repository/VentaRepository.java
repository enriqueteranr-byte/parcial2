package repositorys;

import Modelo.Venta;
import java.util.ArrayList;
import java.util.List;

public class VentaRepository {
    private List<Venta> ventas = new ArrayList<>();

    public void save(Venta v) { ventas.add(v); }
    public Venta findById(int id) {
        return ventas.stream().filter(v -> v.getId() == id).findFirst().orElse(null);
    }
    public List<Venta> findAll() { return ventas; }
}
