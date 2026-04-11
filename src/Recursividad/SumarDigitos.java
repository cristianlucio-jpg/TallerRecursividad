/* @author Cristian Alexis Lucio Narvaez
 * Ejercicio 5: Leer un número y sumar los dígitos de un número. Ejemplo: Entrada: 123 Resultado: 6
 * Complejidad temporal: O(log n)
 * Complejidad espacial: O(log n)
 */
import java.util.Scanner;

public class SumarDigitos {

    /**
     * Suma los dígitos de un número entero de manera recursiva.
     *
     * @param numero número entero del cual se sumarán los dígitos
     * @return la suma de los dígitos del número
     */
    public static int sumarDigitos(int numero) {
        if (numero < 10) {
            return numero; // Caso base: un solo dígito
        } else {
            return (numero % 10) + sumarDigitos(numero / 10); 
            // Caso recursivo: último dígito + suma del resto
        }
    }

    /**
     * Método principal que solicita un número al usuario y muestra la suma de sus dígitos.
     *
     * @param args argumentos de línea de comandos (no utilizados en este programa)
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese un número entero: ");
        int numeroIngresado = scanner.nextInt();

        int resultado = sumarDigitos(numeroIngresado);

        System.out.println("La suma de los dígitos es: " + resultado);
    }
}


