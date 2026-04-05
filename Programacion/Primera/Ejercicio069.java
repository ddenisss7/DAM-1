/*
Copiar el contendio de frase en cadena2, dos veces.
 */
package Primera;


public class Ejercicio069 {
     public static void main(String arg[]){
        char frase[] = {'H', 'o',' ', 'l', 'a', ',', ' ', 'c', 'a', 'm', 'p',' ', 'e', 'ó', 'n', 'b'};
        char cadena2[] = new char[150];
        
        //Copiar
        for(int i = 0; i < 2; i++){
               for(int j = 0; j < frase.length; j++){
                     cadena2[i * frase.length + j] = frase[j];
               }
        } 
        
        
        System.out.println(cadena2);
     }
}
