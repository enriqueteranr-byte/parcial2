package controllers;

import servicios.MotorService;
import Modelo.Motor;
import java.util.List;

public class MotorController {
    private MotorService motorService = new MotorService();

    public void agregarMotor(Motor m) { motorService.agregarMotor(m); }
    public List<Motor> listarMotores() { return motorService.listarMotores(); }
}
