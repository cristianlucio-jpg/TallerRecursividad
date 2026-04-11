/* @author Cristian Alexis Lucio Narvaez
 * Ejercicio 2: Leer un número entero y calcular la sumatoria hasta el número leído.
 * Complejidad temporal: O(n)
 * Complejidad espacial: O(n)
 */
import java.util.Scanner;

public class SumatoriaLeida {

    /**
     * Calcula la sumatoria de los números enteros desde 1 hasta el valor indicado.
     *
     * @param numero número entero hasta el cual se calcula la sumatoria
     * @return la sumatoria de los números desde 1 hasta numero
     */
    public static int sumatoria(int numero) {
        if (numero == 1) {
            return 1;
        } else {
            return numero + sumatoria(numero - 1);
        }
    }

    /**
     * Método principal que solicita un número al usuario y muestra la sumatoria hasta ese número.
     *
     * @param args argumentos de línea de comandos (no utilizados en este programa)
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingrese un número: ");
        int numeroIngresado = scanner.nextInt(); // antes: num

        int resultado = sumatoria(numeroIngresado);
        System.out.println("La sumatoria hasta " + numeroIngresado + " es: " + resultado);
    }
}


