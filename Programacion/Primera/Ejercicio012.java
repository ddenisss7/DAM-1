/*
Calculo de variaciones matematicas
 */
package Primera;


public class Ejercicio012 {
    public static void main(String arg[]){
        int resultado = 1;
        int numUno = 7;
        int numDos = 4;
        for(int valor = numDos + 1; valor <= numUno; valor++)
            resultado = valor * resultado;
         
        System.out.printf(" Variaciones de %d elementos tomados de %d son %d ", numUno, numDos, resultado);
        
        
        
        resultado = 1;
        for(int valor = numUno; numUno > numDos; valor--)
            resultado = valor * resultado;
        
        System.out.printf(" Variaciones de %d elementos tomados de %d son %d ", numUno, numDos, resultado);
    }
    
}


