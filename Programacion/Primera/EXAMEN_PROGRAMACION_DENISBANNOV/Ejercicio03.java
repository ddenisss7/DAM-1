/*
Dada una matriz de 4*4 enteros y un vector de 4 enteros, implementa una
función que reciba ambas estructuras y devuelva una nueva matriz que contenga
la multiplicación de la matriz por el vector.
Muestra el contenido de la tabla resultado desde el programa principal.
tabla:
 */
package Primera.EXAMEN_PROGRAMACION_DENISBANNOV;

public class Ejercicio03 {

    public static void main(String[] args) {
        int matriz[][] = {
            {1, 2, 3, 4},
            {5, 6, 7, 8},
            {9, 10, 11, 12},
            {13, 14, 15, 16}
        };
        
        int multiplicar[] = {2, 4, 1, 3};
        
        String[][] resultadoFinal = resultado(matriz, multiplicar);
        
        for(int i = 0; i < resultadoFinal.length; i++){
            for(int j = 0; j < resultadoFinal[i].length; j++){
                 System.out.printf("%s  ", resultadoFinal[i][j]); 
            }
            System.out.println();
        }
    }

    public static String[][] resultado(int matriz[][], int multiplicar[]) {
        String[][] guardar = new String[4][4];
        
        for(int i = 0; i < matriz.length; i++){
            for(int j = 0; j < matriz[i].length; j++){
                guardar[i][j] = matriz[i][j] + " * " + multiplicar[j];
            }
        }
        return guardar;
    }
}