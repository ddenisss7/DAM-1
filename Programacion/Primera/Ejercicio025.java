/*
Tratamiento de tablasa
 */
package Primera;

public class Ejercicio025 {
    public static void main(String arg[]) {
        int tabla[][] = {   {10, 20, 30, 40},
                           {50, 60, 70, 80},
                           {90, 100, 110, 120}};
        
         // Imprimimos el array
            for (int i = 0; i < tabla.length; i++) {
                 for (int x = 0; x < tabla[i].length; x++) 
                                      System.out.printf(" %d ", tabla[i][x]);
                                      System.out.println(); 
        }
    }
}
