/*
Implementar un metodo que modifique los elementos de la tabla de kilos,
de maner que multiplique cada uno de ellos por el multiplicador si
el elemento es menor que 10.

Mostrar por pantalla una vez modificado
 */
package Primera;

public class Ejercicio057 {
     public static void main(String arg[]){
        int kilos[][] = {{5, 4, 3, 5, 2, 23, 21},
                        {15, 24, 3, 7, 8, 23, 12}
                            };
        
        int multiplicador =  7;
        int copia[][] = {{5, 4, 3, 5, 2, 23, 21},
                        {15, 24, 3, 7, 8, 23, 12}
                            }; 
        
        multiplicar(kilos, multiplicador);
        
         System.out.println("LOS QUE SEAN MAYORES QUE 10 NO SE MULTIPLICARAN:");
        for(int i = 0; i < kilos.length; i++){
             for(int j = 0; j < kilos[i].length; j++){
                 System.out.printf(" | %d * %d = %d ", copia[i][j], multiplicador, kilos[i][j]);
             }
             System.out.println("");
        }
     }
     public static void multiplicar(int vector[][], int multiplicador){
         for(int i = 0; i < vector.length; i++){
           for(int j = 0; j < vector[i].length; j++){
               
               if(vector[i][j] < 10){
                   vector[i][j] *= multiplicador;
               }
               
               
           }       
         }
     }
}
