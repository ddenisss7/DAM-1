/*
 Mostrar por pantalla el resutado de multiplicar cada elemento del
vecetor datos por cada uno de los elementos del vector multiplos
 */
package Primera;

/**
 *
 * @author Denis
 */
public class Ejercicio027 {
    public static void main (String arg[]){
        int datos[] = {120, 20, 30, 40, 50};
        int multiplos[] = {3, 5, 7};
        
        for(int x=0; x<datos.length; x++){
            for(int i=0; i<multiplos.length; i++)
                System.out.printf(" %d -", multiplos[i] * datos[x]);
            System.out.println();
            
        }
    }
}
