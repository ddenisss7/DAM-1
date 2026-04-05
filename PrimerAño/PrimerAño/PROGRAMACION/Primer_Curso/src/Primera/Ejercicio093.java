/*
División mediante restas con recursividad
 */
/*
División mediante restas con recursividad
 */
package Primera;

/**
 *
 * @author dmaic
 */
public class Ejercicio093 {
    public static void main(String args[]) {
        int resultado = division(7, 2);
        System.out.println("El resultado de dividir 7/2 " + resultado);
    }
    
    public static int division(int n, int b) {
        
        if (n < b) {
            return 0;
        } else {
            
            return  division(n - b, b)+ 1;
        }
    }
}
