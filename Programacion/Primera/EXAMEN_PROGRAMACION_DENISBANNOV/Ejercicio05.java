/*
Implementar un método recursivo que reciba un número entero positivo y
devuelva cuántos dígitos pares contiene.
 */
package Primera.EXAMEN_PROGRAMACION_DENISBANNOV;

public class Ejercicio05 {

    public static void main(String[] args) {
        int numero = 812360; 
        
        System.out.println("El numero " + numero + " tiene " + contarPares(numero) + " digitos pares.");
    }

    public static int contarPares(int numero){
        int c = 0;
        
        if(numero == 0){
            return 0;
        }
        
        int aux = numero % 10;
        
        if(aux % 2 == 0){
            c++;
        }

        contarPares(numero / 10);
        
        return c;
    }
}
