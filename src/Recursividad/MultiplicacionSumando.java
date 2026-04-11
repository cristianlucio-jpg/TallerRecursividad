/* @author: Cristian Alexis Lucio Narvaez
 * Ejercicio 9: Leer 2 números enteros y realizar la multiplicación de los 2 números mediante sumas sucesivas.
 * Complejidad temporal: O(n)
 * Complejidad espacial: O(n)
 */
import java.util.Scanner;

public class MultiplicacionSumando {

    /**
     * Multiplica dos números enteros mediante sumas sucesivas.
     *
     * @param primerFactor primer número entero (factor de la multiplicación)
     * @param segundoFactor segundo número entero (veces que se suma el primerFactor)
     * @return el resultado de la multiplicación
     */
    public static int multiplicar(int primerFactor, int segundoFactor) {
        if (segundoFactor == 0) {
            return 0;
        } else {
            return primerFactor + multiplicar(primerFactor, segundoFactor - 1);
        }
    }

    /**
     * Método principal que solicita dos números al usuario y muestra el resultado de la multiplicación.
     *
     * @param args argumentos de línea de comandos (no utilizados en este programa)
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese el primer número: ");
        int primerFactor = scanner.nextInt(); // antes: numeroA

        System.out.print("Ingrese el segundo número: ");
        int segundoFactor = scanner.nextInt(); // antes: numeroB

        int resultado = multiplicar(primerFactor, segundoFactor);

        System.out.println("El resultado de " + primerFactor + " x " + segundoFactor + " es: " + resultado);
    }
}
