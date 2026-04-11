/* @author Cristian Alexis Lucio Narvaez
 * Ejercicio 8: Leer 2 números enteros y calcular el cociente de la división entera (sugerencia: use restas sucesivas).
 * Complejidad temporal: O(cociente)
 * Complejidad espacial: O(cociente)
 */
import java.util.Scanner;

public class CocienteRestando {

    /**
     * Calcula el cociente de una división entera mediante restas sucesivas.
     *
     * @param dividendo número entero a dividir
     * @param divisor número entero por el cual se divide
     * @return el cociente entero de la división
     */
    public static int calcularCociente(int dividendo, int divisor) {
        if (dividendo < divisor) {
            return 0;
        } else {
            return 1 + calcularCociente(dividendo - divisor, divisor);
        }
    }

    /**
     * Método principal que solicita los valores al usuario y muestra el resultado.
     *
     * @param args argumentos de línea de comandos (no utilizados en este programa)
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese el dividendo: ");
        int dividendo = scanner.nextInt(); // antes: M

        System.out.print("Ingrese el divisor: ");
        int divisor = scanner.nextInt(); // antes: N

        int resultado = calcularCociente(dividendo, divisor);

        System.out.println("El cociente de " + dividendo + " dividido entre " + divisor + " es: " + resultado);
    }
}


