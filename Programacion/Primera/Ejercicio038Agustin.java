/*
Instanciar un vector o una tabla
tabla1 cambiando filas por columnas)
 */
package Primera;

/**
 *
 * @author Denis
 */
public class Ejercicio038Agustin {
      public static void main(String arg[]) {
        int tabla1[][] = {
                {1,  2,  3,  4},
                {5,  6,  7,  8},
                {9, 10, 11, 12},
                {13,14, 15, 16}
        };
        int auxiliar;
   
                
        for(int i = 0; i < tabla1.length; i++){
             for(int j = i + 1; j < tabla1[i].length; j++){
                     auxiliar = tabla1[i][j];     
                     tabla1[i][j] = tabla1[j][i]; 
                     tabla1[j][i] = auxiliar;   
            }
        }

      
        System.out.println("Tabla transpuesta:");
        for (int i = 0; i < tabla1.length; i++) {
            for (int j = 0; j < tabla1[i].length; j++) {
                System.out.printf("%d ", tabla1[i][j]); // 
            }
            System.out.println();
        }
    }
}
