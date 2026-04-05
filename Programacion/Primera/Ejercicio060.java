/*
Implementar una funcion que convierta los caracteres de una cadena a mayusculas
 */
package Primera;


public class Ejercicio060 {
    public static void main(String arg[]){
        char frase[] = {'H', 'o',' ', 'l', 'a', ',', ' ', 'c', 'a', 'm', 'p',' ', 'e', 'ó', 'n', 'b'};
    

        mayus(frase);

        System.out.println(frase); 
    }

    public static void mayus(char frase[]){
        for(int i = 0; i < frase.length; i++){
            frase[i] = Character.toUpperCase(frase[i]);
        }
    
    }
}
