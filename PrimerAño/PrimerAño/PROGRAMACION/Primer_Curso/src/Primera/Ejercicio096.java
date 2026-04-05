/*
Tenemos un número en base 10 decimal, hay que hacer una función recursiva que lo pase a binario
 */
package Primera;

/**
 *
 * @author dmaic
 */
public class Ejercicio096 {
    public static void main(String arg[]){
        enBinario(19);
    }
    
    public static void enBinario(int x){
        if(x != 0){
            enBinario(x/2);
            System.out.printf("%d", x%2);
        }
        
        
    }
}
