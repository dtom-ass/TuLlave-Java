package model;

// Clase que representa una Tarjeta con Subsidio (Tarjeta Especial).
// Hereda de BaseCard para aplicar beneficios de tarifa reducida.

public class SubsidizedCard extends BaseCard {

    // CONSTRUCTOR: Inicializa la tarjeta con subsidio.
    // Al ser una tarjeta especial, se asigna una tarifa reducida.

    public SubsidizedCard(int userId, String userName, double balance) {
        // 'super' envía los datos al constructor del padre
        super(userId, userName, balance);
        // Se ajusta el costo del pasaje al valor subsidiado (2800)
        setFare(2800.0);
    }

    // IMPLEMENTACIÓN DE POLIM.
    // Aplica el cobro con el beneficio de tarifa reducida.

    @Override
    public void payTrip() {
        // Lógica de negocio: Solo descuenta si el saldo cubre la tarifa subsidiada.
        if (getBalance() >= getFare()) {
            // Se actualiza el saldo restando el valor del pasaje especial.
            setBalance(getBalance() - getFare());
        }
    }
}