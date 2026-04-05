/*
Multiplicar medianre suma con recursividad
 */
package Primera;

/**
 *
 * @author Denis
 */
public class Ejercicio090 {
    public static void main(String arg[]) {
      int resultado = multiplicar(5, 4);
      System.out.println(resultado);
    }
    
    public static int multiplicar(int a, int b ){
        if(b == 1)
            return a;
        else
            return multiplicar(a, b-1) + a;
    }
}
