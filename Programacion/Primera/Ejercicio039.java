/* 
Intercambio de las diagonales principales de una matriz cuadrada
 */
package Primera;

public class Ejercicio039 {
    public static void main(String arg[]) {
        
        // 🔹 Declaramos una matriz de 4x4 con valores consecutivos
        int tabla1[][] = {
            {1,  2,  3,  4},
            {5,  6,  7,  8},
            {9, 10, 11, 12},
            {13,14, 15, 16}
        };
        
        int auxiliar; // variable usada para intercambiar los valores

        // ---------------------------------------------------------------
        // 🔸 PRIMERA FORMA 
        // ---------------------------------------------------------------
        // Recorremos todas las filas (i va de 0 a 3)
        for (int i = 0; i < tabla1.length; i++) {

            // Guardamos el valor de la diagonal secundaria en 'auxiliar'
            // (posición [i][tabla1.length - 1 - i])
            auxiliar = tabla1[i][tabla1.length - 1 - i];

            // Sustituimos el valor de la diagonal secundaria
            // por el valor de la diagonal principal
            // Ejemplo: [0][3] ← [0][0]
            tabla1[i][tabla1.length - 1 - i] = tabla1[i][i];

            // Intercambiamos el valor: la diagonal principal
            // ahora recibe el valor que estaba en la diagonal secundaria
            // Ejemplo: [0][0] ← auxiliar (el antiguo [0][3])
            tabla1[i][i] = auxiliar;
        }

        // Mostramos el resultado de la primera forma
        System.out.println("🔹 Resultado (Primera forma):");
        for (int i = 0; i < tabla1.length; i++) {
            for (int j = 0; j < tabla1[i].length; j++) {
                System.out.printf("%4d", tabla1[i][j]);
            }
            System.out.println();
        }

        // ---------------------------------------------------------------
        // 🔸 FORMA ALTERNATIVA (usando dos contadores: i y j)
        // ---------------------------------------------------------------
        System.out.println("\n🔹 Resultado (Forma alternativa):");

        // En este caso usamos dos variables:
        // i → recorre la diagonal principal (0 → 1 → 2 → 3)
        // j → recorre la diagonal secundaria (3 → 2 → 1 → 0)
        for (int i = 0, j = tabla1.length - 1; i < tabla1.length; i++, j--) {

            // Guardamos el valor de la diagonal secundaria
            auxiliar = tabla1[i][j];

            // Sustituimos el valor de la secundaria por el de la principal
            tabla1[i][j] = tabla1[i][i];

            // La principal toma el valor que tenía la secundaria
            tabla1[i][i] = auxiliar;
        }

        // Mostramos el resultado final (tras la forma alternativa)
        for (int i = 0; i < tabla1.length; i++) {
            for (int j = 0; j < tabla1[i].length; j++) {
                System.out.printf("%4d", tabla1[i][j]);
            }
            System.out.println();
        }
    } 
}
