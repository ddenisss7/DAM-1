/*
Mostrar por pantalla el resultado de la multiplicacion de los
elementos de cada fila de la tabla por el correspondiente de vl.
 */
package Primera;

public class Ejercicio028 {
    public static void main(String arg[]) {
        int tabla[][] = {
            {-10, 20, 30, -40},
            {50, 60, -70, 80},
            {-90, 100, 110, -120}
        };

        int vl[] = {2, 4, 6};

        for (int i = 0; i < tabla.length; i++) {
            // primero sin coma
            System.out.printf("%d", tabla[i][0] * vl[i]);
            // resto con coma delante
            for (int j = 1; j < tabla[i].length; j++) {
                System.out.printf(", %d", tabla[i][j] * vl[i]);
            }
            System.out.println(); // salto de línea al final de cada fila
        }
    }
}
