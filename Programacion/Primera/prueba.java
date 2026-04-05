/*
Factorizar
 */
package Primera;
public class prueba {
    public static void main(String arg[]){
        int numero = 5;
        int factorial = 1;
        for(int i = 1; i <= numero; i++){
            factorial = factorial * i;
        }
     System.out.printf("El factorial de %d es %d", numero, factorial);
}
}
