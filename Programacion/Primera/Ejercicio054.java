/*
Tenemos dos productos y guardados en la tabla de kilos está lo que
se ha vendido de cada producto, cada día de la semana.
El vecor de precios nos indica cuanto vale el kilo de cada producto.
Implementar un método que modifique la tabla, multiplicando sus
elementos por el elemnto del vector precios correspondiente
 */
package Primera;


public class Ejercicio054 {
    public static void main(String arg[]){
        int kilos[][] = {{5, 4, 3, 5, 2, 23, 21},
                        {15, 24, 3, 7, 8, 23, 12}
                            };
        
        int precios[] = {6, 7};
        
             multiplicar(kilos, precios);
    
             for(int i = 0; i <kilos.length; i++){
                   for(int j = 0; j < kilos[i].length; j++){
                 
                   System.out.printf(" %d", kilos[i][j]);
             }
                   System.out.println("");
        }
             
        }
    
   
         
        public static void multiplicar(int vector[][], int multi[]){
        
            

        for(int i = 0; i < vector.length; i++){
            for(int j = 0; j < vector[i].length; j++){
                vector[i][j] *= multi[i];
            }
        }
    
   }
    }

