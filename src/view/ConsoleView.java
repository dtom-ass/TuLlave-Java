package view;

import model.BaseCard;

// Clase encargada de la interfaz de usuario en la terminal.
// Gestiona la presentacion visual usando bloques de texto encuadrados.

public class ConsoleView {

    private String translatedType = "";

    // Desplaza el texto anterior imprimiendo lineas en blanco.
    public void clear() {
        for (int i = 0; i < 100; i++) {
            System.out.println();
        }
    }

    // Presenta el menu principal dentro de un bloque ASCII cuadrado.
    public void displayMainMenu() {
        System.out.println(" +---------------------------------------+");
        System.out.println(" |           MENU TULLAVE                |");
        System.out.println(" +---------------------------------------+");
        System.out.println(" | 1 -> Ver Saldo                        |");
        System.out.println(" | 2 -> Validar Pasaje                   |");
        System.out.println(" | 3 -> Recargar Tarjeta                 |");
        System.out.println(" | 0 -> Salir                            |");
        System.out.println(" +---------------------------------------+");
        System.out.print(" Seleccione operacion: ");
    }

    // Muestra las opciones de tipos de tarjetas en un bloque cuadrado.
    public void displayCardTypeMenu() {
        System.out.println(" +---------------------------------------+");
        System.out.println(" |       SISTEMA DE TARJETAS             |");
        System.out.println(" +---------------------------------------+");
        System.out.println(" | 1 -> Tarjeta Personalizada            |");
        System.out.println(" | 2 -> Tarjeta Subsidiada               |");
        System.out.println(" | 3 -> Tarjeta Especial                 |");
        System.out.println(" | 0 -> Salir                            |");
        System.out.println(" +---------------------------------------+");
        System.out.print(" Seleccione tipo de tarjeta: ");
    }

    // Imprime un mensaje del sistema dentro de un recuadro.
    public void displayMessage(String message) {
        System.out.println(" +---------------------------------------+");
        System.out.printf(" | [AVISO]: %-28s |\n", message);
        System.out.println(" +---------------------------------------+");
    }

    // Informa sobre un pago procesado con exito y el costo del pasaje.
    public void displayPaymentInfo(BaseCard card) {
        System.out.println(" +---------------------------------------+");
        System.out.println(" |          PASAJE VALIDADO              |");
        System.out.println(" +---------------------------------------+");
        System.out.printf(" | Usuario:    %-25s |\n", card.getUserName());
        System.out.printf(" | Tarifa:     $%-24.2f |\n", card.getFare());
        System.out.printf(" | Restante:   $%-24.2f |\n", card.getBalance());
        System.out.println(" +---------------------------------------+");
    }

    // Confirma la recarga y muestra el nuevo monto disponible.
    public void displayRechargeInfo(BaseCard card) {
        System.out.println(" +---------------------------------------+");
        System.out.println(" |         RECARGA EXITOSA               |");
        System.out.println(" +---------------------------------------+");
        System.out.printf(" | Usuario:    %-25s |\n", card.getUserName());
        System.out.printf(" | Nuevo Saldo:$%-24.2f |\n", card.getBalance());
        System.out.println(" +---------------------------------------+");
    }

    // Identifica el tipo de tarjeta y su costo usando polimorfismo.
    public void displayNewCardInfo(BaseCard card) {
        String cardType = card.getClass().getSimpleName();
        switch (cardType) {
            case "PersonalizedCard":
                translatedType = "Personalizada";
                break;
            case "SubsidizedCard":
                translatedType = "Subsidiada";
                break;
            case "SpecialCard":
                translatedType = "Especial";
                break;
            default:
                translatedType = "Generica";
        }

        System.out.println(" +---------------------------------------+");
        System.out.println(" |       NUEVA TARJETA CREADA            |");
        System.out.println(" +---------------------------------------+");
        System.out.printf(" | Tipo:       %-25s |\n", translatedType);
        System.out.printf(" | Costo Viaje:$%-24.2f |\n", card.getFare());
        System.out.println(" +---------------------------------------+");
    }

    // Muestra el estado de cuenta accediendo a los datos de la tarjeta.
    // Utiliza printf para asegurar que los margenes queden rectos.
    public void displayBalance(BaseCard card) {
        System.out.println(" +---------------------------------------+");
        System.out.println(" |           ESTADO DE CUENTA            |");
        System.out.println(" +---------------------------------------+");
        System.out.printf(" | ID Usuario: %-25d |\n", card.getUserId());
        System.out.printf(" | Nombre:     %-25s |\n", card.getUserName());
        System.out.printf(" | Saldo:      $%-24.2f |\n", card.getBalance());
        System.out.printf(" | Tipo:       %-25s |\n", translatedType);
        System.out.printf(" | Costo Viaje:$%-24.2f |\n", card.getFare());
        System.out.println(" +---------------------------------------+");
    }
}