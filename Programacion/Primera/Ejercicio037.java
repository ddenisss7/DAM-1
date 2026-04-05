/*
Instanciar un vector o una tabla
cargar tabla2 con el contenido de la tabla1, pero cambiando filas por columnas)
 */
package Primera;

public class Ejercicio037 {
    public static void main(String arg[]) {
        int tabla1[][] = {
                {1,  2,  3,  4},
                {5,  6,  7,  8},
                {9, 10, 11, 12},
                {13,14, 15, 16}
        };

      
        int tabla2[][] = new int[4][4];

        // Trasponer tabla1 a tabla2
        for (int i = 0; i < tabla1.length; i++) {
            for (int j = 0; j < tabla1[i].length; j++) {
                tabla2[j][i] = tabla1[i][j];
            }
        }

        // Mostrar tabla2 usando printf simple
        System.out.println("Tabla transpuesta:");
        for (int i = 0; i < tabla2.length; i++) {
            for (int j = 0; j < tabla2[i].length; j++) {
                System.out.printf("%d ", tabla2[i][j]); // solo %d y un espacio
            }
            System.out.println();
        }
    }
}
