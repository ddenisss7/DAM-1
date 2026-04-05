/*
Implentar una funcion que sume los elemntos de un vector
unidimensional de enteros y devuelva un entereo con la suma.

Desde el programa principal llamaremos a esta funcion una vez
por cada empleado y mostraremos por pantalla su nombre y su salario total
*/
package Primera;

public class Ejercicio052repaso{
    public static void main(String arg[]){
        int salarios[][] = {
            {1456, 982, 1764, 2435, 3124},
            {2187, 876, 3091, 1852, 4999},
            {3430, 1675, 2983, 1204, 2345},
            {4120, 2567, 3789, 1423, 1890}
        };

        String empleados[] = {"Juan", "María", "Pedro", "Ana"};
        
        int resultado[] = funcion(salarios);
        
        for(int i = 0; i < empleados.length; i++){
            System.out.printf("%s tiene un salario de %d € ", empleados[i], resultado[i]);
           System.out.println("");
        }
        
    }
    
    public static int[] funcion(int vector[][]){
        int totalFila[] = { 0, 0, 0, 0};
        
        for(int i = 0; i < vector.length; i++){
            int total = 0;
            for(int j = 0; j < vector[i].length; j++){
                total += vector[i][j];
            }
            totalFila[i] += total;
            
        }
        return totalFila;
    
}
    
}
    