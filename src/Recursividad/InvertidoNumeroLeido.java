/* @author Cristian Alexis Lucio Narvaez
 * Ejercicio 4: Leer un número entero e invertirlo. Ejemplo: Entrada: 123 Salida: 321
 * Complejidad temporal: O(log n)
 * Complejidad espacial: O(log n)
 */
import java.util.Scanner;

public class InvertidoNumeroLeido {

    /**
     * Método principal que solicita un número al usuario, calcula su inverso y muestra el resultado.
     *
     * @param args argumentos de línea de comandos (no utilizados en este programa)
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese un número entero: ");
        int numeroIngresado = scanner.nextInt();

        // Calculamos cuántos dígitos tiene el número
        int cantidadPosiciones = String.valueOf(numeroIngresado).length() - 1;

        int numeroInvertido = invertirNumero(numeroIngresado, cantidadPosiciones);

        System.out.println("El número invertido es: " + numeroInvertido);
    }

    /**
     * Función recursiva para invertir un número entero.
     *
     * @param numeroActual número que se está procesando
     * @param posicionActual posición del dígito actual en el número invertido
     * @return el número invertido
     */
    public static int invertirNumero(int numeroActual, int posicionActual) {
        if (numeroActual < 10) {
            return numeroActual; // Caso base: un solo dígito
        } else {
            return (numeroActual % 10) * (int) Math.pow(10, posicionActual) 
                   + invertirNumero(numeroActual / 10, posicionActual - 1);
        }
    }
}


