/*
Hacer el factorial con recursividad
 */
package Primera;

/**
 *
 * @author Denis
 */
public class Ejercicio091 {
    public static void main(String arg[]) {
      int resultado = Factorizar(5);
      System.out.println(resultado);
    }
    
    public static int Factorizar(int a){
        if(a == 1)
            return a;
        else
            return Factorizar(a-1) * a;
    }
}
