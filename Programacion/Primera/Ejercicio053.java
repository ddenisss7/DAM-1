/*
Implementar una funcion que modifique todos los elementos de la tabla
multiplicandolos por el multiplicador
 */
package Primera;


public class Ejercicio053 {
    public static void main(String arg[]){
        int tabla[][] = {
            { 1,  2,  3,  4 },
            { 5,  6,  7,  8 },
            { 9, 10, 11, 12 },
            {13, 14, 15, 16 }
        };
        
        int multi = 4;
        
        multiplicar(tabla, multi);
       
         
                 
                 for(int i = 0; i <tabla.length; i++){
                   for(int j = 0; j < tabla[i].length; j++){
                 
                   System.out.printf(" %d", tabla[i][j]);
             }
                   System.out.println("");
        }
    
    }
    
         
        public static void multiplicar(int vector[][], int multi){
        
            

        for(int i = 0; i < vector.length; i++){
            for(int j = 0; j < vector[i].length; j++){
                vector[i][j] *= multi;
            }
        }
    
   }
   }
    

