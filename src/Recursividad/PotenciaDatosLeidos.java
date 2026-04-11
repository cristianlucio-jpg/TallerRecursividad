/* @author: Cristian Alexis Lucio Narvaez
 * Ejercicio 6: Leer un número llamado base y otro exponente y calcular la potencia elevando la base al exponente.
 * Complejidad temporal: O(exponente)
 * Complejidad espacial: O(exponente)
 */
import java.util.Scanner;

public class PotenciaDatosLeidos {

    /**
     * Calcula la potencia de un número entero elevando la base al exponente.
     *
     * @param base número entero que se eleva
     * @param exponente número entero que indica la potencia
     * @return el resultado de base elevado a exponente
     */
    public static int calcularPotencia(int base, int exponente) {
        if (exponente == 0) {
            return 1; // Caso base
        } else {
            return base * calcularPotencia(base, exponente - 1); // Caso recursivo
        }
    }

    /**
     * Método principal que solicita la base y el exponente al usuario y muestra el resultado.
     *
     * @param args argumentos de línea de comandos (no utilizados en este programa)
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese la base: ");
        int base = scanner.nextInt();

        System.out.print("Ingrese el exponente: ");
        int exponente = scanner.nextInt();

        int resultado = calcularPotencia(base, exponente);

        System.out.println(base + " elevado a " + exponente + " es: " + resultado);
    }
}


