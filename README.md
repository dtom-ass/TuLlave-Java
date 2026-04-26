Sistema de Transporte Tu Llave
Proyecto de Programación Orientada a Objetos (POO)
Este proyecto es una simulación robusta del sistema de recaudo de transporte público de Bogotá, desarrollado bajo el paradigma de Programación Orientada a Objetos y siguiendo el patrón de arquitectura MVC (Modelo-Vista-Controlador).
1. Contexto del Sistema
El software permite la gestión de diferentes tipos de tarjetas de transporte, simulando operaciones reales como recarga de saldo, consulta de estado de cuenta y validación de pasajes con tarifas diferenciales según el perfil del usuario.

--------------------------------------------------------------------------------
2. Arquitectura de Software (Patrón MVC)
Modelo (model): Contiene la "comida" (la lógica de negocio). Define la estructura de los datos y las reglas de las tarjetas.
Vista (view): Actúa como el "mesero". Se encarga exclusivamente de la presentación estética en consola mediante bloques ASCII y no realiza cálculos.
Controlador (controller): Es el "chef". Recibe las órdenes del usuario a través del teclado, coordina al modelo y le indica a la vista qué mostrar.

--------------------------------------------------------------------------------
3. Pilares de POO Aplicados
Herencia (extends): Se utiliza una clase abstracta BaseCard que sirve como molde para PersonalizedCard, SpecialCard y SubsidizedCard, evitando la duplicación de código.
Polimorfismo Dinámico (@Override): El método payTrip() está definido en la clase padre pero cada tarjeta hija lo implementa de forma distinta (tarifa estándar de $3500 vs tarifa subsidiada de $1950), permitiendo que el controlador ejecute la acción correcta sin conocer el tipo exacto de tarjeta.
Encapsulamiento: Los atributos sensibles (como balance e userId) son privados y solo se acceden o modifican a través de métodos seguros get y set.

--------------------------------------------------------------------------------
4. Estructura del Proyecto
El código está organizado profesionalmente separando el código fuente de los archivos compilados:
TULLAVE - PROJECT/
├── src/                      <-- Código Fuente (.java) 
│   ├── controller/           
│   │   └── MainController.java
│   ├── model/                
│   │   ├── BaseCard.java
│   │   ├── PersonalizedCard.java
│   │   ├── SpecialCard.java
│   │   └── SubsidizedCard.java
│   ├── view/                 
│   │   └── ConsoleView.java
│   └── Main.java             <-- Punto de entrada del sistema 
└── bin/                      <-- Bytecode compilado (.class) 

--------------------------------------------------------------------------------
5. Características Técnicas Destacadas
Interfaz Estética y Alineación
La vista utiliza el método System.out.printf con formatos específicos como $%-24.2f. Esto garantiza que los bloques de texto en la terminal sean perfectamente cuadrados, alineando los bordes ASCII sin importar la longitud del nombre del usuario o el monto del saldo.
Lógica de Simulación
Validación de Saldo: El sistema impide el pago de viajes si el saldo es inferior al costo del pasaje.
Gestión de Usuarios: Implementa un contador dinámico para asignar IDs únicos a cada nueva tarjeta creada.

--------------------------------------------------------------------------------
6. Instrucciones de Ejecución
Compilación: Desde la raíz del proyecto, compilar los archivos asegurando que el destino sea la carpeta bin.
Ejecución: Iniciar el programa ejecutando la clase Main.
Uso:
Seleccione el tipo de tarjeta inicial (Personalizada, Subsidiada o Especial).
Navegue por el menú principal para realizar recargas o validar pasajes.
Utilice la opción 0 para cerrar el sistema de forma segura.
--------------------------------------------------------------------------------
Desarrollado para: Clase de POO de Ingeniería de Sistemas, - UNIMINUTO.