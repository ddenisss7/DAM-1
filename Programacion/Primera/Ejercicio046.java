/*
Implementar un metodo que reciba un array bidimensional de enteros y
devuelva la suma de todos sus elementos
 */
package Primera;

/**
 *
 * @author Denis
 */
public class Ejercicio046 {
    public static void main(String arg[]){
        int salarios[][] = {
              {1456, 982, 1764, 2435, 3124},
              {2187, 876, 3091, 1852, 4999},
              {3430, 1675, 2983, 1204, 2345},
              {4120, 2567, 3789, 1423, 1890}
        };
        
        System.out.printf("El total de salarios pagados es de %d\n ", suma(salarios));
    }
    
    
    public static int suma(int matriz[][]){
        int acumulador = 0; 
        for(int i=0; i < matriz.length; i++){
            for(int j=0; j < matriz[i].length; j++){
                acumulador += matriz[i][j];
            }
        }
        return acumulador;
    }
}
