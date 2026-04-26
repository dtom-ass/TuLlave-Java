package model;

// Clase que representa una Tarjeta Personalizada.
// Utiliza HERENCIA para adquirir los atributos y métodos de BaseCard.

public class PersonalizedCard extends BaseCard {

    // CONSTRUCTOR: Inicializa la tarjeta personalizada.
    // Al ser personalizada, pertenece a un usuario registrado.

    public PersonalizedCard(int userId, String userName, double balance) {
        // 'super' invoca al constructor de BaseCard para inicializar los datos básicos
        super(userId, userName, balance);
    }

    // IMPLEMENTACIÓN DE POLIM.
    // Define cómo cobra el viaje una tarjeta personalizada.

    @Override
    public void payTrip() {
        // Lógica de negocio: Verifica si hay saldo suficiente para la tarifa estándar.
        if (getBalance() >= getFare()) {
            // Se descuenta la tarifa actual (fare) del saldo (balance).
            setBalance(getBalance() - getFare());
        }
    }
}