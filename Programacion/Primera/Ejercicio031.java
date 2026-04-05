/*
Mostrar por pantalla cuantos euros he recaudado y al final 
mostrar el total de euros ganados
 */
package Primera;


public class Ejercicio031 {
     public static void main(String arg[]) {
                  
        int kilos[][] = {
            {10, 20, 30, 40, 45},
            {50, 60, 70, 80, 85},
            {90, 100, 110, 120, 125} };
        
        String productos[] = {"Naranjas", "Manzanas", "Peras"};
        double precios[] = {1.5, 2.1, 0.83};
        int acumFilas[] = {0, 0, 0};
        double preciosDOS = 0;
      
        
        for(int i=0; i< kilos.length; i++){
           for(int j=0; j< kilos[i].length; j++){
               acumFilas[i] += kilos[i][j];
                 
               
           }
             precios[i] = precios[i] * acumFilas[i];
             preciosDOS += precios[i];
        }
        
        
          
         System.out.println("Fruteria:");
        for (int i = 0; i < acumFilas.length; i++) {

            System.out.printf("Se vendió %d kilos de  %s, y se ha ganado %.2f €," ,acumFilas[i],  productos[i], precios[i]);
            System.out.println();
        }
        System.out.printf("EL TOTAL DE TODO ES %.2f €", preciosDOS);
     }
       
}
