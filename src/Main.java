import controller.MainController;

// Clase principal que sirve como punto de entrada al programa.
// Su unica responsabilidad es instanciar e iniciar el controlador.

public class Main {
    public static void main(String[] args) {
        // Se crea el objeto del controlador principal (el Chef)
        MainController app = new MainController();

        // Se llama al metodo que arranca el flujo y los menus
        app.start();
    }
}