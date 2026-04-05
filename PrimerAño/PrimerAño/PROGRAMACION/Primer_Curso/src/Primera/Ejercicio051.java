/*
 * Combinaciones
 */
package Primera;

/**
 *
 * @author usuario
 */
public class Ejercicio051 {
    public static int factorial(int n){
        for(int i = n-1; i > 1; i--)
            n *= i;
        return n;
    }
    
    public static void main(String arg[]){
        int a = 5;
        int b = 2;
        
        int sol = factorial(a)/(factorial(a-b)*factorial(b));
        System.out.println(sol);
    }
}
