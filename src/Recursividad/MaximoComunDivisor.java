/* @author Cristian Alexis Lucio Narvaez
 * Ejercicio 7: Leer dos números enteros y calcular el máximo común divisor (M.C.D.) de dos números enteros (M,N)
 * utilizando el algoritmo de Euclides.
 * Si M >= N una función recursiva para MCD es:
 * MCD = M si N = 0 
 * MCD = MCD(N, M % N) si N <> 0
 * Complejidad temporal: O(log(min(m,n)))
 * Complejidad espacial: O(log(min(m,n)))
 */
import java.util.Scanner;

public class MaximoComunDivisor {

    /**
     * Calcula el máximo común divisor (MCD) de dos números enteros usando el algoritmo de Euclides.
     *
     * @param primerNumero primer número entero
     * @param segundoNumero segundo número entero
     * @return el máximo común divisor de primerNumero y segundoNumero
     */
    public static int calcularMCD(int primerNumero, int segundoNumero) {
        if (segundoNumero == 0) {
            return primerNumero;
        } else {
            return calcularMCD(segundoNumero, primerNumero % segundoNumero);
        }
    }

    /**
     * Método principal que solicita dos números al usuario y muestra el MCD.
     *
     * @param args argumentos de línea de comandos (no utilizados en este programa)
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese el primer número: ");
        int primerNumero = scanner.nextInt(); // antes: M

        System.out.print("Ingrese el segundo número: ");
        int segundoNumero = scanner.nextInt(); // antes: N

        int resultado = calcularMCD(primerNumero, segundoNumero);

        System.out.println("El MCD de " + primerNumero + " y " + segundoNumero + " es: " + resultado);
    }
}
