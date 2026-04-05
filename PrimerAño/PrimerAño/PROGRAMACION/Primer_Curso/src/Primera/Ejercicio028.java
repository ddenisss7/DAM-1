/*
 * Mostrar (sin modificar tabla) la multiplicacion de los elementos 1 con 1, 2 con 2 y 3 con 3. Multiplicacion por pares.
 */
package Primera;

/**
 *
 * @author usuario
 */
public class Ejercicio028 {
    public static void main(String arg[]){
        int tabla[/*fila*/][/*columna*/] = {{10, 20, -30, -40},{50, 60, -70, 80},{90, 100, -110, -120}};
        int v1[] = {2, 4, 6}; //v1.length = tabla.lentgh;
        for(int i=0; i <tabla.length; i++){
            for(int j=0; j <tabla[i].length; j++)
                System.out.printf("%d ", tabla[i][j]*v1[i]);
            System.out.println();
        }    
    }
}
