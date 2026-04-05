/*
Dado un String y una palabra especifica, implementa un programa que busque
todas las aparaciones de la palabra en el String y la oulte con asteriscos.
Tambien deberá mostrar las posiciones en las que que ha aparecido la palabra dentro del string
 */
package Primera;


public class Ejercicio104 {
       public static void main (String arg[]){
           String original = "El sol brilla porque el sol es brillante";
           String palabra = "sol";
           String sustituta = "";
           String posiciones = "La palabra " .concat(palabra).concat(" ha aparecido en las posiciones : ");
           
           
        for(int i = 0; i < original.length(); i++){
            sustituta = sustituta.concat("*");
        }
        
        int posicion = original.indexOf(palabra);
        
        while(posicion != -1){
            posiciones = posiciones.concat("" + posicion).concat(", ");
            original = original.substring(0, posicion).concat(sustituta).concat(original.substring(posicion + palabra.length()));
            posicion = original.indexOf(palabra, posicion);
        }
           
        System.out.printf("La frase queda %s\n", original);
        System.out.println(posiciones);
        
       }
}
