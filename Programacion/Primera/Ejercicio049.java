/*
Metodo de ordenación.
Crear un metodo que ordene un vector
 */
package Primera;

/**
 *
 * @author Denis
 */
public class Ejercicio049 {
    public static void main(String arg[]){
          int vector[] = {25, 2, 73, 81, 16, 4, 33};
         
        int resultado[] = ordenar(vector);
       
        for(int i = 0; i < vector.length; i++){
            System.out.printf("%d, ", resultado[i] );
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
    
