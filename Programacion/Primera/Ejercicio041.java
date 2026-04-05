/*
Metodo de ordenación de un vector. Método de la burbuja.
 */
package Primera;


public class Ejercicio041 {
      public static void main(String arg[]){
          int vector[] = {25, 2, 73, 81, 16, 4, 33};
          int inter;
        
        for(int contador= 0; contador < vector.length; contador++)  
          for(int i = vector.length - 1; i > 0; i--){
              
              if(vector[i] < vector[i - 1]){
                  inter = vector[i];
                  vector[i] = vector[i - 1];
                  vector[i - 1] = inter;
              }
          }
          
          for(int j = 0; j < vector.length; j++){
              System.out.printf("%d - ", vector[j]);
          }
          
      }
}
