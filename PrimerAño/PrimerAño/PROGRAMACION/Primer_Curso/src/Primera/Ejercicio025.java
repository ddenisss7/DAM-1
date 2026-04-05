/*
 * Tablas de multiplicar
 */
package Primera;

/**
 *
 * @author usuario
 */
public class Ejercicio025 {
    public static void main(String arg[]){
        /*int tabla[] = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        for(int i=0; i<tabla.length; i++){
            System.out.println("TABLA DEL " + tabla[i]);
            for(int j=0; j<tabla.length; j++)
                System.out.println(tabla[j] + " * " + tabla[i] + " = " + tabla[j]*tabla[i]);
            System.out.println();
        }
        */
        for(int i=1; i<10; i++){
            System.out.println("TABLA DEL " + i);
            for(int j=1; j<=10; j++)
                System.out.println(j + " * " + i + " = " + j*i);
            System.out.println();
        }
    }
}
