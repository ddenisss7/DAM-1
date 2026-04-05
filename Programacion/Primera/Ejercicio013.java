/*
Division mediante restas
 */
package Primera;


public class Ejercicio013 {
    public static void main(String arg[]){
        int dividendo = 11;
        int divisor = 3;
        int contador = 0;
        
        int a = dividendo;
        int b = divisor; 
        
        while(dividendo >= divisor){
            contador++;
            dividendo = dividendo - divisor ; // dividendo -= divisor;
            
        }
        System.out.printf("El resultado de %d entre % d es = %d y su es resto %d ", a, b, contador, dividendo);
    }
}
