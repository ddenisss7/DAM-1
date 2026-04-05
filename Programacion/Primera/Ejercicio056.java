/*
Implementar un metodo que devuellva un vector en el que se hayan acumulado
ñps kilos de cada producto

Desde el programa principal mostrad, de cada producto, su nombre 
y el numero de kilos
 */
package Primera;

/**
 *
 * @author Denis
 */
public class Ejercicio056 {
    public static void main(String arg[]){
        int kilos[][] = {{5, 4, 3, 5, 2, 23, 21},
                        {15, 24, 3, 7, 8, 23, 12}
                            };
        
        
        String productos[] = {"Peras", "Manzanas"};
        
        int acumularDOS[][] = acumularKilos(kilos);
        
         for(int i = 0; i < kilos.length; i++){
                 System.out.printf("Se han vendido %d kilos de %s ", acumularDOS[i][0], productos[i]);        
            System.out.println("");
         }
    }
   public static int[][] acumularKilos(int matriz[][]) {
    int acumularDOS[][] = new int[matriz.length][1];

    for(int i = 0; i < matriz.length; i++){
        int suma = 0;
        for(int j = 0; j < matriz[i].length; j++){
            suma += matriz[i][j]; 
        }
        acumularDOS[i][0] = suma; 
    }

    return acumularDOS;
}

}
