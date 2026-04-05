/*
Las palabras estan separadas por un espacio en blanco
Invertir el orden de cada palabra
*/
package Primera;

public class Ejercicio065 {
    public static void main(String arg[]){
        char frase[] = {
            'E','n','Y','u','n',' ','l','u','g','a','r',' ',
            'd','e',' ','l','a',' ','m','a','n','c','h','a',' '
        };

        int fin = 0;
        int inicio = 0;
        char intercambio;

        while(fin < frase.length){
            // avanzar hasta el final de la palabra
            while(frase[fin] != ' ')
                fin++;

            // invertir la palabra
            for(int i = 0; i < ((fin - inicio) / 2); i++){
                intercambio = frase[inicio + i];
                frase[inicio + i] = frase[fin - 1 - i];
                frase[fin - 1 - i] = intercambio;
            }

            // pasar a la siguiente palabra
            inicio = fin = fin + 1;
        }

        System.out.println(frase);
    }
}
