/*
 * Numero mayor independientemente de su signo
 */
package Primera;

/**
 *
 * @author usuario
 */
public class Ejercicio015 {
    public static void main(String arg[]){
        int datos[] = {17, -33, 4, 95, -170};
        int mayor = datos[0];
        int pos = 0;
        for(int i=0; i<datos.length; i++)
            System.out.println("dato " + i + " = " + datos[i]);
        
        System.out.println();
        
        // Utilizando "mayor"
        for(int i=1; i<datos.length; i++)
            if(datos[i] > mayor){
                    mayor=datos[i];
                    pos = i;
            }        
        System.out.println("El mayor es " + mayor + " en la posición " + pos);
        
        // Sin utilizar "mayor"
        int posMayor = 0;
        for(int i=1; i<datos.length; i++)
            if(datos[i] > datos[posMayor])
                    posMayor = i;        
        System.out.println("El mayor es " + datos[posMayor] + " en la posición " + posMayor);
    }
}
