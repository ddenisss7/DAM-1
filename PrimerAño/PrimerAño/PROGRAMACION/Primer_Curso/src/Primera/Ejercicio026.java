/*
 * Tratamiento de tablas
 */
package Primera;

/**
 *
 * @author usuario
 */
public class Ejercicio026 {
    public static void main(String arg[]){
        int tabla[/*fila*/][/*columna*/] = {{10, 20, 30, 40}, //tabla.lentgh = 3 
                         {50, 60, 70, 80},
                         {90, 100, 110, 120}};
        for(int i=0; i <tabla.length; i++){
            for(int j=0; j <=tabla.length; j++)
                System.out.printf("%d ", tabla[i][j]);
            System.out.println();
        }    
    }
}
