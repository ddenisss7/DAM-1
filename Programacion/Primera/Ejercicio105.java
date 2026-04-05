/*
Las palabras estan separadas por espacios en blanco, hay que meter palabra despues de cada espacio
 */
package Primera;


public class Ejercicio105 {
    public static void main (String arg[]){
           String original = "El sol brilla porque el sol es brillante";
           String palabra = "sol";
           int inicio = 0, fin = 0;
           
            int posicion = original.indexOf(" ");
        
            while(posicion != -1){
                original = original.substring(0, posicion + 1).concat(palabra).concat(original.substring(posicion + 1));
                posicion = original.indexOf(" ", posicion + palabra.length() + 1);
            }
            
            System.out.printf("%s", original);
    }
}
