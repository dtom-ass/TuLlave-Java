package model;

// Clase que representa una Tarjeta Especial (con beneficio de subsidio).
// Utiliza HERENCIA para adquirir los atributos y métodos de BaseCard.

public class SpecialCard extends BaseCard {

    // CONSTRUCTOR: Inicializa la tarjeta especial.
    // Al ser una tarjeta con beneficio social, se le asigna una tarifa reducida.

    public SpecialCard(int userId, String userName, double balance) {
        // 'super' invoca al constructor de BaseCard para inicializar los datos básicos.
        super(userId, userName, balance);

        // Se establece el costo del pasaje con el beneficio.
        // Se utiliza el método protegido setFare definido en la clase padre.
        setFare(1950.0);
    }

    // IMPLEMENTACIÓN DE POLIMORFISMO [1].
    // Define cómo cobra el viaje una tarjeta especial aplicando el descuento.

    @Override
    public void payTrip() {
        // Lógica de negocio: Verifica si el saldo es suficiente para la tarifa
        // especial.
        if (getBalance() >= getFare()) {
            // Se actualiza el saldo restando el valor del pasaje subsidiado.
            setBalance(getBalance() - getFare());
        }
    }
}