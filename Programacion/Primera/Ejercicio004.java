/*
Mostrar por pantalla el mayor de 3 variables
 */
package Primera;


public class Ejercicio004 {
        public static void main (String arg[]){
            int a, b, c;
            a = 1000;
            b = 1250;
            c = 950;
            if(a > b)
                if(a > c)
                    System.out.println("El mayor es :" + a);
                else
                    System.out.println("El mayor es :" + c);
            
            else
                if(b > c)
                    System.out.println("El mayor es :" + b);
                else
                    System.out.println("El mayor es :" + c);
                 
    }
}    