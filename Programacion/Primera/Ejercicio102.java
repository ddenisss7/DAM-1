/*
Implementa una funcion que reciba un vector de 10 enteros y un
numero entero "n" y devuelva un nuevo vector que contenga solo los
elementos del primer veector que sean mayores que "N"
 */
package Primera;


public class Ejercicio102 {
    public static void main(String arg[]){
      
      int vector[] = {123, 45, 12, 6, 56, 32, 800, 9, 100, 120};
      int n = 30;  
        
      int nuevoVector[] = mayorQueN(vector, n);  
        
       for(int i = 0; i < nuevoVector.length; i++){
           System.out.printf("%d, ", nuevoVector[i]);
       }
       
        
      
}

    private static int[] mayorQueN(int vector[], int n) {
        
        
        int contador = 0;
        
        
        for(int i = 0; i < vector.length; i ++){
            if(vector[i] > n){
                contador++;
            }
        }
            int nuevoVector[] = new int[contador];
            int indice = 0;
            
            for(int j = 0; j < vector.length; j++){
                if(vector[j] > 30){
                    nuevoVector[indice] = vector[j];
                    indice++;
                }
            }
        return nuevoVector;
    }

}
