package model;

// Clase abstracta que sirve como "molde" base para el sistema Tu Llave.
public abstract class BaseCard {

    // Atributos privados: Aplicación de ENCAPSULAMIENTO para proteger la
    // información.
    private int userId;
    private String userName;
    private double balance;
    private double fare; // Representa el costo del viaje

    // CONSTRUCTOR: Método especial para inicializar el objeto.
    public BaseCard(int userId, String userName, double balance) {
        this.userId = userId;
        this.userName = userName;
        this.balance = balance;
        this.fare = 3500.0; // Tarifa estándar definida por defecto
    }

    // Método de acción: Permite aumentar el saldo de la tarjeta.
    public void recharge(double amount) {
        this.balance += amount;
    }

    // MÉTODO ABSTRACTO: Define la acción de pagar un viaje.
    // Al ser abstracto, obliga a las clases hijas (Generica, Personalizada,
    // Subsidio)
    // a implementar su propia lógica de cobro, aplicando POLIMORFISMO.
    public abstract void payTrip();

    // MÉTODOS GETTERS Y SETTERS

    protected void setFare(double fare) {
        this.fare = fare;
    }

    public double getFare() {
        return this.fare;
    }

    public double getBalance() {
        return this.balance;
    }

    // Permite a las clases hijas actualizar el saldo tras un pago.
    protected void setBalance(double balance) {
        this.balance = balance;
    }

    public int getUserId() {
        return this.userId;
    }

    public String getUserName() {
        return this.userName;
    }
}
