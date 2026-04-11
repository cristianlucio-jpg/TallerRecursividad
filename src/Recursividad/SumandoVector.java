/* @author Cristian Alexis Lucio Narvaez
 * Ejercicio 10: Leer n valores enteros, almacenarlos en un arreglo y realizar la suma de los elementos del vector.
 * Complejidad temporal: O(n)
 * Complejidad espacial: O(n)
 */
import java.util.Scanner;

public class SumandoVector {

    /**
     * Suma los elementos de un vector de manera recursiva.
     *
     * @param vector arreglo de números enteros
     * @param indice posición actual en el vector
     * @return la suma de los elementos del vector
     */
    public static int sumarElementos(int[] vector, int indice) {
        if (indice == vector.length) {
            return 0;
        } else {
            return vector[indice] + sumarElementos(vector, indice + 1);
        }
    }

    /**
     * Método principal que solicita al usuario los valores del vector y muestra la suma de sus elementos.
     *
     * @param args argumentos de línea de comandos (no utilizados en este programa)
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese la cantidad de valores: ");
        int cantidadElementos = scanner.nextInt(); // antes: n

        int[] arreglo = new int[cantidadElementos];

        for (int i = 0; i < cantidadElementos; i++) {
            System.out.print("Ingrese el valor " + (i + 1) + ": ");
            arreglo[i] = scanner.nextInt();
        }

        int resultado = sumarElementos(arreglo, 0);

        System.out.println("La suma de los elementos del vector es: " + resultado);
    }
}



