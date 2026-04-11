/* @author Cristian Alexis Lucio Narvaez 
 * Ejercicio 3: Leer un valor entero y calcular la sumatoria  1 + ½ + 1/3 + … + 1/n.
 * Complejidad temporal: O(n)
 * Complejidad espacial: O(n)
 */
import java.util.Scanner;

public class SumatoriaLeidaAscendente {

    /**
     * Calcula la sumatoria ascendente de la serie 1 + 1/2 + 1/3 + ... + 1/n.
     *
     * @param indiceActual índice actual de la sumatoria
     * @param limite valor máximo hasta el cual se calcula la sumatoria
     * @return el resultado de la sumatoria hasta 1/limite
     */
    public static double sumatoriaAscendente(int indiceActual, int limite) {
        if (indiceActual > limite) {
            return 0.0; // Caso base
        } else {
            return 1.0 / indiceActual + sumatoriaAscendente(indiceActual + 1, limite);
        }
    }

    /**
     * Método principal que solicita un número entero al usuario y muestra la sumatoria hasta 1/n.
     *
     * @param args argumentos de línea de comandos (no utilizados en este programa)
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese un número entero: ");
        int limite = scanner.nextInt(); // antes: numero

        double resultado = sumatoriaAscendente(1, limite);

        System.out.println("La sumatoria hasta 1/" + limite + " es: " + resultado);
    }
}

