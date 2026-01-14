import java.util.Scanner;

public class CalculadoraApp {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("**** Bienvenido a la Calculadora ****");
        while (true) {
            mostrarMenu();
            System.out.print("Seleccione una opción (1-5): ");
            try {
                int opcion = Integer.parseInt(scanner.nextLine());
                if (opcion >= 1 && opcion <= 4) {
                    ejecutarOperacion(opcion, scanner);
                } else if (opcion == 5) {
                    System.out.println("\nGracias por usar la calculadora. ¡Hasta luego!");
                    break;
                } else {
                    System.out.println("\nOpción no válida. Por favor, seleccione una opción entre 1 y 5.");
                }
                System.out.println("\n--------------------------------------------------------------\n");
            } catch (Exception e) {
                System.out.println("\nEntrada no válida. Por favor, intente de nuevo.\n");
                System.out.println("--------------------------------------------------------------\n");
            } // Fin del try-catch
        }// Fin del while
    } // Fin del main

    // Metodo que muestra el Menu
    private static void mostrarMenu() {
        System.out.println("""
                1. Sumar
                2. Restar
                3. Multiplicar
                4. Dividir
                5. Salir
                """);
    } // Fin del showMenu

    // Metodo para ejecutar las Operaciones
    private static void ejecutarOperacion(int opcion, Scanner scanner) {
        double num1, num2, resultado;
        System.out.print("Ingrese el primer número: ");
        num1 = Double.parseDouble(scanner.nextLine());
        System.out.print("Ingrese el segundo número: ");
        num2 = Double.parseDouble(scanner.nextLine());
        switch (opcion) {
            case 1 -> {
                resultado = calcularSuma(num1, num2);
                System.out.println("\nEl resultado de la suma es: " + resultado);
            }
            case 2 -> {
                resultado = calcularResta(num1, num2);
                System.out.println("\nEl resultado de la resta es: " + resultado);
            }
            case 3 -> {
                resultado = calcularMultiplicacion(num1, num2);
                System.out.println("\nEl resultado de la multiplicación es: " + resultado);
            }
            case 4 -> {
                if (num2 != 0) {
                    resultado = calcularDivision(num1, num2);
                    System.out.println("\nEl resultado de la división es: " + resultado);
                } else {
                    System.out.println("\nError: No se puede dividir entre cero.");
                }
            }
            default -> {
                System.out.println("\nOpción no válida.");
            }
        } // Fin del switch
    } // Fin del ejecutarOperacion

    private static Double calcularSuma(Double a, Double b) {
        return a + b;
    } // Fin del calcularSuma

    private static Double calcularResta(Double a, Double b) {
        return a - b;
    } // Fin del calcularResta

    private static Double calcularMultiplicacion(Double a, Double b) {
        return a * b;
    } // Fin del calcularMultiplicacion

    private static Double calcularDivision(Double a, Double b) {
            return a / b;
    } // Fin del calcularDivision
} // Fin de la clase CalculadoraApp