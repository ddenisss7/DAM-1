/*
Mostrar por pantalla, de cada producto, los kilos que se han
vendido en total
 */
package Primera;

public class Ejercicio030 {
    public static void main(String arg[]) {
                // Definimos una tabla de 3 filas y 4 columnas
        int kilos[][] = {
            {10, 20, 30, 40, 45},
            {50, 60, 70, 80, 85},
            {90, 100, 110, 120, 125} };
        
        String productos[] = {"Naranjas", "Manzanas", "Peras"};
        
        int acumFilas[] = {0, 0, 0};
        
        for(int i=0; i < kilos.length; i++){
            for(int j=0; j < kilos[i].length; j++){
                
                acumFilas[i] += kilos[i][j];
                
            }
                
        }
        
        // Imprimir
        System.out.println("Fruteria:");
        for (int i = 0; i < acumFilas.length; i++) {
             // Imprime el total de la fila i
            System.out.printf("Se vendió %d kilos de  %s, " ,acumFilas[i],  productos[i]);
            System.out.println();
        }
       
            
   }
        
}


