/*
Variaciones
package Primera;
*/
public class pruebaVaria {
    public static void main(String arg[]){
        int resultado = 1;
        int numUno = 7;
        int numDos = 4;
        for(int valor = numDos + 1 ; valor <= numUno; valor++){
              resultado = resultado * valor;
        }
          
        System.out.printf(" Variaciones de %d elementos tomados de %d son %d ", numUno, numDos, resultado);
    }
}
