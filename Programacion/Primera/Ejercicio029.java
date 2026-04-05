/*
Acumular por filas y por columnas el contenido de los elementos de una tabla
 */
package Primera;

public class Ejercicio029 {
    public static void main(String arg[]) {
        // Definimos una tabla de 3 filas y 4 columnas
        int tabla[][] = {
            {10, 20, 30, 40},
            {50, 60, 70, 80},
            {90, 100, 110, 120}
        };

        // Array para acumular los resultados por filas (tenemos 3 filas)
        int acumFilas[] = {0, 0, 0};

        // Array para acumular los resultados por columnas (tenemos 4 columnas)
        int acumColumnas[] = {0, 0, 0, 0};

        // Recorremos toda la tabla con dos bucles: i = filas, j = columnas
        for (int i = 0; i < tabla.length; i++) {          // i recorre las FILAS (0 → 2)
            for (int j = 0; j < tabla[i].length; j++) {   // j recorre las COLUMNAS (0 → 3)

                // Acumulamos el valor de la fila i
                // Usamos tabla[i][j] → valor de la fila i y columna j
                // Se suma al acumulador de la fila i
                acumFilas[i] += tabla[i][j];

                // Acumulamos el valor de la columna j
                // Se suma al acumulador de la columna j
                acumColumnas[j] += tabla[i][j];
            }
        }

        // Imprimir resultados
        System.out.println("Acumulados por filas:");
        for (int i = 0; i < acumFilas.length; i++) {
            // Imprime el total de la fila i
            System.out.printf("Fila %d = %d\n", i, acumFilas[i]);
        }

        System.out.println("\nAcumulados por columnas:");
        for (int j = 0; j < acumColumnas.length; j++) {
            // Imprime el total de la columna j
            System.out.printf("Columna %d = %d\n", j, acumColumnas[j]);
        }
    }
}
