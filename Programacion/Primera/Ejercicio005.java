/*
Mostrar por pantalla si un numero es par o impar
 */
package Primera;


public class Ejercicio005 {
    public static void main(String arg[]){
        int a = 1001;
        if((a % 2) == 0)
            System.out.printf("El valor %d es par", a);
        else
            System.out.printf("El valor %d es impar", a);
    }
}
