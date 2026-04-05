/*
Implementar un metodo que cargue en "fraseMod" el contenido de
"frase", sustituyendo los espacios en blanco por una 'X'.
 */
package Primera;

public class Ejercicio059 {
    public static void main(String arg[]){
        char frase[] = {'H', 'o',' ', 'l', 'a', ',', ' ', 'c', 'a', 'm', 'p',' ', 'e', 'ó', 'n', 'b'};
        char fraseMod[] = new char[50]; 

        sustituir(frase, fraseMod);

        System.out.println(fraseMod); 
    }

    public static void sustituir(char frase[], char fraseMod[]){
        for(int i = 0; i < frase.length; i++){
            if(frase[i] == ' '){
                fraseMod[i] = 'X';
            } else {
                fraseMod[i] = frase[i];
            }
        }
    }
}
