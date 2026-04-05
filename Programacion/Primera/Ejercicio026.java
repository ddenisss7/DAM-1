/*
Modificar el contenido de la tabla, de manera que cada elemento del vector, 
si es negativo se convierta en positivo y si es positivo se 
multiplique por dos
 */
package Primera;

public class Ejercicio026 {
      public static void main(String arg[]) {
               int tabla[][] = {   {-10, 20, 30, -40},
                           {50, 60, -70, 80},
                           {-90, 100, 110, -120}};
        for (int x = 0; x < tabla.length; x++) {
              for (int contador = 0; contador < tabla[x].length; contador++) {
            if (tabla[x][contador] < 0) {
                // Si es negativo → lo paso a positivo
                tabla[x][contador] = tabla[x][contador] * -1;
              
                
            } else {
                
                // Si es positivo → lo multiplico por 2
               tabla[x][contador] = tabla[x][contador] * 2;
               
            }      
        }
        
               
         // Imprimimos
            for (int i = 0; i < tabla.length; i++) {
                 for (int j = 0; j < tabla[i].length; j++) 
                                      System.out.printf(" %d ", tabla[x][j]);
                                      System.out.println(); 
        }
             System.out.println();
      }
    }
}