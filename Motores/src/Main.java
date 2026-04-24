package main;

import views.LoginView;
import views.MotorView;
import views.VentaView;
import Modelo.Vendedor;
import Modelo.Motor;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LoginView loginView = new LoginView();
        MotorView motorView = new MotorView();
        VentaView ventaView = new VentaView();

        int opcion;
        do {
            System.out.println("\n=== SISTEMA MOTORES INDUSTRIALES ===");
            System.out.println("1. Login");
            System.out.println("2. Gestionar Motores");
            System.out.println("3. Registrar Venta");
            System.out.println("4. Listar Ventas");
            System.out.println("0. Salir");
            System.out.print("Seleccione opción: ");
            opcion = sc.nextInt(); sc.nextLine();

            switch(opcion) {
                case 1:
                    loginView.mostrarLogin();
                    break;
                case 2:
                    motorView.mostrarMenuMotor();
                    break;
                case 3:
                    Vendedor v = new Vendedor(1, "Carlos", "1234");
                    List<Motor> motores = motorView.getMotoresRegistrados();
                    ventaView.registrarVenta(v, motores);
                    break;
                case 4:
                    ventaView.mostrarVentas();
                    break;
            }
        } while(opcion != 0);
    }
}
