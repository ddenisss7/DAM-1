/*
 * Mayor y menor
 */
package Primera;

/**
 *
 * @author usuario
 */
public class Ejercicio016 {
    public static void main(String arg[]){
        int datos[] = {17, -33, 4, 95, -170};
        int mayor = datos[0], menor = datos[0];
        for(int i=0; i<datos.length; i++)
            System.out.println("dato " + i + " = " + datos[i]);
        
        System.out.println();
        
        // Utilizando datos
        for(int i=1; i<datos.length; i++){
            if(datos[i] > mayor)
                mayor = datos[i];
            if(datos[i] < menor)
                menor = datos[i];
        }        
        System.out.println("El mayor es " + mayor + " y el menor " + menor);
        
        // Sin utilizar posiciones
        int posMayor = 0, posMenor = 0;
        for(int i=1; i<datos.length; i++){
            if(datos[i] > datos[posMayor])
                    posMayor = i;
            if(datos[i] < datos[posMenor])
                posMenor = i;
        }    
        System.out.println("El mayor es " + datos[posMayor] + " en la posición " + posMayor + 
                            " y el menor " + datos[posMenor] + " en la posición " + posMenor);
        System.out.printf("El mayor es %d en la posición %d y el menor %d en la posición %d.\n",
                            datos[posMayor], posMayor, datos[posMenor], posMenor);
    }
}
