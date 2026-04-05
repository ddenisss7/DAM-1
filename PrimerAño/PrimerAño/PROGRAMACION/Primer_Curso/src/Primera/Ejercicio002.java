/*
 * Mostrar el mayor numero de 2 numeros
 */
package Primera;

/**
 *
 * @author usuario
 */
public class Ejercicio002 {
    public static void main(String arg[]){
        int x = 44;
        int y = 65;
        
        //Se puede poner sin llaves si y solo si solo hay una respuesta
        //Si hay mas de una respuesta tras el if() hya que usar llaves
        if(x > y){
            System.out.println("El mayor es " + x);
            System.out.println("El mayor es " + x);
        }else{
            System.out.println("El mayor es " + y);
        }
    }
}
