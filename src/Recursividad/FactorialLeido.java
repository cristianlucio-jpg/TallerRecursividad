/* @author Cristian Alexis Lucio Narvaez
 * Ejercicio 1: Leer un número entero y calcular la factorial de dicho número.
 * Complejidad temporal: O(n) 
 * Complejidad espacial: O(n)
 */
import java.util.Scanner;

public class FactorialLeido {

    /**
     * Método principal que solicita un número al usuario y muestra el resultado del factorial.
     *
     * @param args argumentos de línea de comandos (no utilizados en este programa)
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese un numero entero: ");
        int numero = scanner.nextInt();
        int resultado = factorial(numero);
        System.out.println("el resultado es: " + resultado);
    }

    /**
     * Calcula el factorial de un número entero positivo.
     *
     * @param numero número entero del cual se quiere calcular el factorial
     * @return el resultado del factorial de numero
     */
    public static int factorial(int numero) {
        if (numero == 1) {
            return 1;
        } else {
            return numero * factorial(numero - 1);
        }
    }
}
