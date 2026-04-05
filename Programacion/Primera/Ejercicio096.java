/*
pasar un numero de decimal a binario
 */
package Primera;

/**
 *
 * @author Denis
 */
public class Ejercicio096 {
    public static void main(String[] arg) {
    
        int numero = 10;
        // en binario es 1010
        
        mostrar(numero);
        
    }
    
     public static void mostrar(int numero){
      if(numero > 1){
            mostrar(numero / 2);   // Llamada recursiva
        }
        
        System.out.printf("%d", numero % 2); // Imprime el bit
        
     }
}
