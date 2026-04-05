/*
Obtener el valor mayor y menor de un vector
 */
package Primera;


public class Ejercicio016 {
     public static void main(String arg[]){
            int datos[] = {-17, -33, -400, -95, -170};
            int mayor = datos[0];
            int menor = datos[0];
            
            for(int i = 0; i < datos.length; i++ ){
                if(datos[i] > mayor)
                    mayor = datos[i];
                if(datos[i] < menor)
                    menor = datos[i];
                    
            }
             System.out.printf("El mayor es %d\n y el menor es %d\n", mayor, menor);
             
             int datosDos[] = {17, 33, 400, 95, 170};
             int posmax = 0;
             int posMin = 0;
             for( int i = 0; i < datosDos.length; i++){
                  if(datosDos[i] > datosDos[posmax])
                     posmax = i;
                   
                     
                 if(datosDos[i] < datosDos[posMin])
                     posMin = i;
                    
             }
              System.out.printf("El mayor es %d\n y el menor es %d\n", posmax, posMin);
                
     }           
}
