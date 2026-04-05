/*
Método de ordenación parcial (Selección directa con while)
*/
package Primera;

public class Ejercicio043 {
    public static void main(String arg[]) {
        int vector[] = {25, 2, 73, 81, 16, 4, 33};
        int inter;
        
        


        // 🔹 Mientras el último elemento sea menor que el anterior, intercambiamos
       for(int x = 1; x < vector.length; x++){
        int i = x; 
         while ( (i > 0) && (vector[i] < vector[i - 1])) {
                inter = vector[i];
                vector[i] = vector[i - 1];
             vector[i - 1] = inter;
              i--; // retrocedemos una posición
          }
         }
         // 🔹 Mostramos el vector resultante
           for (int con = 0; con < vector.length; con++) {
               System.out.printf("%d - ", vector[con]);
        }
    

    }
}