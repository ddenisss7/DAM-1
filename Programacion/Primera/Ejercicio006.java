/*
Mostrar por pantalla si el numero termina en 5
 */
package Primera;



public class Ejercicio006 {
    public static void main(String arg[]){
        int a = 75;
        if((a % 2) == 0)
              System.out.printf("El numero %d NO termina en 5 ", a);
        else
            if((a % 5) == 0)
            System.out.printf("El numero %d termina en 5 ", a);
            else
            System.out.printf("El numero %d NO termina en 5 ", a);
    }
    
}
/*tambien se puede con (a % 10 == 5 y que de resto 5) y se hace más corto */