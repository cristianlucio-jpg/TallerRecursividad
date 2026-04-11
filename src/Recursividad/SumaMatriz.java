/* @author Cristian Alexis Lucio Narvaez
 * Ejercicio 11: Cree una matriz de tamaño mXn y sume los elementos de la matriz.
 * Complejidad temporal: O(m·n)
 * Complejidad espacial: O(m·n)
 */
import java.util.Scanner;

public class SumaMatriz {

    /**
     * Suma los elementos de una matriz de manera recursiva.
     *
     * @param matriz matriz de enteros
     * @param fila índice de la fila actual
     * @param columna índice de la columna actual
     * @return la suma de todos los elementos de la matriz
     */
    public static int sumarMatriz(int[][] matriz, int fila, int columna) {
        if (fila == matriz.length) {
            return 0;
        }
        if (columna == matriz[fila].length) {
            return sumarMatriz(matriz, fila + 1, 0);
        }
        return matriz[fila][columna] + sumarMatriz(matriz, fila, columna + 1);
    }

    /**
     * Método principal que solicita al usuario los valores de la matriz y muestra la suma de sus elementos.
     *
     * @param args argumentos de línea de comandos (no utilizados en este programa)
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese el número de filas: ");
        int filas = scanner.nextInt(); // antes: m

        System.out.print("Ingrese el número de columnas: ");
        int columnas = scanner.nextInt(); // antes: n

        int[][] matriz = new int[filas][columnas];

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                System.out.print("Ingrese el valor en posición [" + i + "][" + j + "]: ");
                matriz[i][j] = scanner.nextInt();
            }
        }

        int resultado = sumarMatriz(matriz, 0, 0);

        System.out.println("La suma de los elementos de la matriz es: " + resultado);
    }
}
