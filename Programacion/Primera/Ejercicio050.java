/*
Ordenar todos los vectores unidimensionales de la tabla de salarios
utilizando la función ordenar.
 */
package Primera;

/**
 *
 * @author Denis
 */
public class Ejercicio050 {
    public static void main(String arg[]){
        int salarios[][] = {
              {1456, 982, 1764, 2435, 3124},
              {2187, 876, 3091, 1852, 4999},
              {3430, 1675, 2983, 1204, 2345},
              {4120, 2567, 3789, 1423, 1890}
        };
        
        for(int i = 0; i < salarios.length; i++)
            ordenar(salarios[i]);
            
        for(int i = 0; i < salarios.length; i++){
            for(int j = 0; j < salarios.length; j++){
                System.out.printf(" %d ", salarios[i][j]);
            
        }
            System.out.println();
    }
        
    }
    
 public static int[] ordenar(int vector[]) { 
         int inter;
         
         for(int contador= 0; contador < vector.length; contador++)  
          for(int i = vector.length - 1; i > 0; i--){
              if(vector[i] < vector[i - 1]){
                  inter = vector[i];
                  vector[i] = vector[i - 1];
                  vector[i - 1] = inter;
              }
          }
         
        return vector;
    }
    
}
