/*
Método de ordenación por selección
*/
package Primera;

public class Ejercicio042 {
    public static void main(String arg[]) {
        int vector[] = {25, 2, 73, 81, 16, 4, 33};
        int inter;        // Variable auxiliar para intercambiar valores
        int posMin;       // Posición del valor mínimo encontrado en cada iteración

        // Bucle externo: recorre cada posición del array
        for (int i = 0; i < vector.length - 1; i++) {
            posMin = i; // Suponemos que el elemento en i es el mínimo del subarray
                        // Esto es solo un punto de partida, puede ser el mayor, no importa

            // Bucle interno: buscar el mínimo real desde la posición i hasta el final
            for (int j = i; j < vector.length; j++) {
                // Si encontramos un valor menor que el actual mínimo
                if (vector[j] < vector[posMin]) {
                    posMin = j; // Actualizamos la posición del mínimo
                }
            }

            // Intercambiamos el valor mínimo encontrado con el valor en la posición i
            // Así, el menor valor del subarray queda en la posición correcta
            inter = vector[posMin];
            vector[posMin] = vector[i];
            vector[i] = inter;

            // Comentario de ejemplo:
            // Primera iteración (i=0): el mínimo del array es 2 en posMin=1
            // Se intercambia con vector[0] → 2 queda en la primera posición
        }

        // Imprimimos el array ordenado
        for (int i = 0; i < vector.length; i++) {
            System.out.printf("%d - ", vector[i]);
        }
    }
}
