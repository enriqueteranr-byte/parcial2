package servicios;

import Modelo.Motor;
import repositorys.MotorRepository;
import java.util.List;

public class MotorService {
    private MotorRepository motorRepo = new MotorRepository();

    public void agregarMotor(Motor m) { motorRepo.save(m); }
    public List<Motor> listarMotores() { return motorRepo.findAll(); }
}
