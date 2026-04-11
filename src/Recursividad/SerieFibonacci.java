/* @author: Cristian Alexis Lucio Narvaez
 * Ejercicio 12: La serie de Fibonacci puede definirse en términos recursivos así:
 * (1) Fib(1) = 1 ; Fib(0) = 0
 * (2) Fib(n) = Fib(n-1) + Fib(n-2) si n >= 2.
 * Lea un valor entero que representa el límite de la serie e imprímala hasta el valor límite.
 * Complejidad temporal: O(2^n)
 * Complejidad espacial: O(2^n)
 */
import java.util.Scanner;

public class SerieFibonacci {

    /**
     * Calcula el n-ésimo número de la serie de Fibonacci.
     *
     * @param numero posición en la serie
     * @return el valor de Fibonacci en la posición indicada
     */
    public static int fibonacci(int numero) {
        if (numero == 0) {
            return 0; // Caso base
        } else if (numero == 1) {
            return 1; // Caso base
        } else {
            return fibonacci(numero - 1) + fibonacci(numero - 2); // Caso recursivo
        }
    }

    /**
     * Método principal que solicita el límite al usuario y muestra la serie de Fibonacci hasta ese valor.
     *
     * @param args argumentos de línea de comandos (no utilizados en este programa)
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese el límite de la serie: ");
        int limite = scanner.nextInt();

        System.out.println("Serie de Fibonacci hasta " + limite + ":");
        for (int i = 0; i <= limite; i++) {
            System.out.print(fibonacci(i) + " ");
        }
    }
}
