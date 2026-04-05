/*
Meter frase en cadena2 dos veces, la primera ordenada, la segunda en orden inverso
*/
package Primera;

public class Ejercicio071 {
    public static void main(String arg[]) {
        char frase[] = {'H', 'o',' ', 'l', 'a', ',', ' ', 'c', 'a', 'm', 'p',' ', 'e', 'ó', 'n', 'b'};
        char cadena2[] = new char[150];

        //frase ordenada
        for (int i = 0; i < frase.length; i++) {
            cadena2[i] = frase[i];
        }

         //frase en orden inverso 
        for (int i = 0; i < frase.length; i++) {
            cadena2[frase.length + i] = frase[frase.length - 1 - i];
        }

        
        System.out.println(cadena2);
    }
}
