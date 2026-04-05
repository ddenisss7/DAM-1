/*
Mostrar por pantalla la tabla de multiplicar de un numero
 */
package Primera;


public class Ejercicio009 {
    public static void main(String arg[]){
        int numero = 7;
        for(int multi=0; multi<=10; multi++)
            System.out.printf("%d * %d = %d\n", numero, multi, numero * multi);
            /*System.out.println(numero + " * " + multi + " es = " + (numero * multi));*/
    }
    
}
