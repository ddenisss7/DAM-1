/*
Multiplicacion mediante sumas
 */
package Primera;


public class Ejercicio011 {
    public static void main(String arg[]){
        int fin = 0;
        int numero = 5;
        int multiplicando = 7;
     
        for(int i = 0; i < multiplicando; i++){
            fin = fin + numero; // acumulador = acumulador * numero
        
        
        }
        System.out.printf("%d sumado %d veces es = %d ", numero, multiplicando, fin);
    }
}

