/*
El mismo que el 54, pero eñ resultado se guarda en una nueva tabla
 */
package Primera;


public class Ejercicio055 {
    public static void main(String arg[]){
        int kilos[][] = {{5, 4, 3, 5, 2, 23, 21},
                        {15, 24, 3, 7, 8, 23, 12}
                            };
        
        int precios[] = {6, 7};
        int ventas[][] = new int[2][7]; //instancio un array bidimensional de enteros.
        
        //Sacar funcion 1 al main
             multiplicar(kilos, precios, ventas);
       
        //Sacar funcion 2 al main
            int alter[][] = multiplicarDos(kilos, precios);

            
        
             //forma 1
                 System.out.println("FORMA 1:");
             for(int i = 0; i <kilos.length; i++){
                   for(int j = 0; j < kilos[i].length; j++){
                 
                   System.out.printf(" %d", ventas[i][j]);
             }
                   System.out.println("");
        }
             
             
            //forma 2
               System.out.println("FORMA 2:");
             for(int i = 0; i <kilos.length; i++){
                   for(int j = 0; j < kilos[i].length; j++){
                 
                   System.out.printf(" %d", alter[i][j]);
             }
                   System.out.println("");
        }
             
        }
    
   //FUNCIONES:
    
        //forma 1
        public static void multiplicar(int vector[][], int multi[], int ventas[][]){     

        for(int i = 0; i < vector.length; i++){
            for(int j = 0; j < vector[i].length; j++){
                ventas[i][j] = vector[i][j];
                ventas[i][j]  *= multi[i];
            }
        }
    }
        
      
        
        //forma 2
        public static int[][] multiplicarDos(int vector[][], int multi[]){
            int alter[][] = new int[2][7];
            for(int i = 0; i < vector.length; i++){
            for(int j = 0; j < vector[i].length; j++){
                alter[i][j] = vector[i][j];
                alter[i][j]  *= multi[i];
            }
        }
            return alter;
        }
        
  }
            
    


