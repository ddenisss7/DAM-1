/*
a) Declaracion y manipulacion de vectores

b) Modificar el contenido de cada elemento del vector
multiplicandolo por dos y mostrar como queda el vecotr
 */
package Primera;

public class Ejercicio014 {
    public static void main(String arg[]) {
        int datos[] = {17, 33, 400, 95, 170};
        
        System.out.println("Vector original:");
        for (int i = 0; i < datos.length; i++) {
            System.out.printf("datos[%d] = %d\n", i, datos[i]);
        }
        
        for (int i = 0; i < datos.length; i++) {
            datos[i] = datos[i] * 2;
        }
        
        System.out.println("\nVector modificado:");
        for (int i = 0; i < datos.length; i++) {
            System.out.printf("datos[%d] = %d\n", i, datos[i]);
        }
    }
}
