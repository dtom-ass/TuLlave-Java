package controller;

import java.util.Scanner;
import model.*;
import view.ConsoleView;

// Clase controladora que coordina la comunicacion entre el modelo y la vista.
// Maneja el flujo de creacion de tarjetas y las operaciones de transporte.

public class MainController {
    private ConsoleView view = new ConsoleView();
    private BaseCard card;

    // Metodo principal que inicia la ejecucion del sistema.
    public void start() {
        Scanner sc = new Scanner(System.in);
        int userCounter = 0;
        boolean isAppRunning = true;

        view.clear();

        // Bucle externo para gestionar la entrada de nuevos usuarios al sistema.
        while (isAppRunning) {
            view.displayCardTypeMenu();
            int userTypeOption = sc.nextInt();
            sc.nextLine(); // Limpiar el buffer tras leer un numero

            switch (userTypeOption) {
                case 1:
                    view.clear();
                    userCounter++;
                    view.displayMessage("Nuevo usuario");
                    System.out.print(" Ingrese nombre: ");
                    String userName = sc.nextLine();
                    card = new PersonalizedCard(userCounter, userName, 0.0);
                    view.clear();
                    view.displayBalance(card);
                    view.displayNewCardInfo(card);
                    break;
                case 2:
                    view.clear();
                    userCounter++;
                    view.displayMessage("Nuevo usuario");
                    System.out.print(" Ingrese nombre: ");
                    userName = sc.nextLine();
                    // Se asigna saldo inicial de prueba segun tu codigo original.
                    card = new SubsidizedCard(userCounter, userName, 200000.0);
                    view.clear();
                    view.displayBalance(card);
                    view.displayNewCardInfo(card);
                    break;
                case 3:
                    view.clear();
                    userCounter++;
                    view.displayMessage("Nuevo usuario");
                    System.out.print(" Ingrese nombre: ");
                    userName = sc.nextLine();
                    card = new SpecialCard(userCounter, userName, 0.0);
                    view.clear();
                    view.displayBalance(card);
                    view.displayNewCardInfo(card);
                    break;
                case 0:
                    isAppRunning = false;
                    view.clear();
                    view.displayMessage("Sistema TuLlave Cerrado");
                    break;
            }

            // Si el usuario decide salir, rompemos el flujo.
            if (!isAppRunning)
                break;

            boolean isMenuRunning = true;

            // Bucle interno para realizar operaciones con la tarjeta creada.
            while (isMenuRunning) {
                view.displayMainMenu();
                int operationOption = sc.nextInt();

                switch (operationOption) {
                    case 1:
                        view.clear();
                        view.displayBalance(card);
                        break;
                    case 2:
                        view.clear();
                        // Aplicacion de POLIMORFISMO: se cobra segun el tipo de tarjeta [3].
                        if (card.getBalance() >= card.getFare()) {
                            card.payTrip();
                            view.displayPaymentInfo(card);
                        } else {
                            view.displayMessage("SALDO INSUFICIENTE");
                        }
                        break;
                    case 3:
                        view.clear();
                        view.displayMessage("Sistema de Recargas");
                        System.out.print(" Ingrese monto: $");
                        double rechargeAmount = sc.nextDouble();

                        if (rechargeAmount > 0) {
                            card.recharge(rechargeAmount);
                            view.displayRechargeInfo(card);
                        } else {
                            view.displayMessage("MONTO INVALIDO");
                        }
                        break;
                    case 0:
                        view.clear();
                        isMenuRunning = false;
                        break;
                }
            }
        }
        sc.close();
    }
}