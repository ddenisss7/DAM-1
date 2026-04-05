/*
Invertir el contenido de los elementos
 */
package Primera;


public class Ejercicio017 {
      public static void main(String arg[]){
        int datos[] = {14, 12, 15, 100, 21, 17};
        int aux = 1;
        
        System.out.println("Contenido original: ");
        for(int contador = 0; contador < datos.length; contador++){
            System.out.printf("%d\n", datos[contador]);
            
        }
        
        System.out.println("Contenido Inverso: ");
         for(int contador = 0; contador < datos.length / 2 ; contador++){ //Dividido porque solo queremos la mitad de las interacciones (3 cambios)
            aux = datos[contador];
            
             // datos.length = 6 → datos.length - 1 = 5 (última posición)
            // Fórmula: datos[i] ↔ datos[datos.length - 1 - i]
            // Esto hace que cada elemento se intercambie con su "espejo" desde el final
            
            datos[contador] = datos[datos.length - 1 - contador]; 
            datos[datos.length - 1 - contador] = aux; // Ponemos el valor guardado al final
           
            
            
        }
         
         for(int contador = 0; contador < datos.length; contador++){
            System.out.printf("%d\n", datos[contador]);
        }
         
      }
}
