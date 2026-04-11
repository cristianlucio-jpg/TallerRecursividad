/* @author Cristian Alexis Lucio Narvaez
 * Ejercicio 13: La función de Ackerman se define como:
 * Ackerman(m, n) = n + 1  si m = 0
 * Ackerman(m, n) = Ackerman(m - 1, 1) si m > 0 y n = 0
 * Ackerman(m, n) = Ackerman(m - 1, Ackerman(m, n - 1)) si m > 0 y n > 0
 * Ejemplo: Ackermann(1, 2) = 4; Ackermann(3, 2) = 29
 * Realice un programa para encontrar el valor de la función de Ackerman, para dos valores enteros m,n.
 * Complejidad temporal: Crece más rápido que cualquier función primitiva recursiva
 * Complejidad espacial: Depende de la profundidad de las llamadas recursivas
 */
import java.util.Scanner;

public class FuncionAckermann {

    /**
     * Calcula el valor de la función de Ackermann para dos enteros.
     *
     * @param valorM primer parámetro (nivel de recursión)
     * @param valorN segundo parámetro
     * @return el resultado de Ackermann(valorM, valorN)
     */
    public static int ackermann(int valorM, int valorN) {
        if (valorM == 0) {
            return valorN + 1; // Caso base 1
        } else if (valorN == 0) {
            return ackermann(valorM - 1, 1); // Caso base 2
        } else {
            return ackermann(valorM - 1, ackermann(valorM, valorN - 1)); // Caso recursivo
        }
    }

    /**
     * Método principal que solicita los valores al usuario y muestra el resultado.
     *
     * @param args argumentos de línea de comandos (no utilizados en este programa)
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese el valor de m: ");
        int valorM = scanner.nextInt();

        System.out.print("Ingrese el valor de n: ");
        int valorN = scanner.nextInt();

        int resultado = ackermann(valorM, valorN);

        System.out.println("Ackermann(" + valorM + ", " + valorN + ") = " + resultado);
    }
}
