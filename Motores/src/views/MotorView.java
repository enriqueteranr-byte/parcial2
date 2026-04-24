package views;

import controllers.MotorController;
import Modelo.Motor;
import java.util.Scanner;

public class MotorView {
    private MotorController motorController = new MotorController();

    public void mostrarMenuMotor() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Marca: ");
        String marca = sc.nextLine();
        System.out.print("Modelo: ");
        String modelo = sc.nextLine();
        System.out.print("HP: ");
        int hp = sc.nextInt(); sc.nextLine();
        System.out.print("Tipo: ");
        String tipo = sc.nextLine();
        System.out.print("Precio: ");
        double precio = sc.nextDouble();
        System.out.print("Stock: ");
        int stock = sc.nextInt();

        Motor m = new Motor(0, marca, modelo, hp, tipo, precio, stock);
        motorController.agregarMotor(m);

        System.out.println("Motores registrados:");
        motorController.listarMotores().forEach(mo ->
                System.out.println(mo.getMarca() + " " + mo.getModelo() + " - $" + mo.getPrecio())
        );
    }
}
