/*
Crear una nueva cadena de caracteres partiendo de una cadena ya existente que
contenga todos los caracteres de la cadena original, excepto las vocales.
 */
package Primera.EXAMEN_PROGRAMACION_DENISBANNOV;

public class Ejercicio04 {
    public static void main(String arg[]) {
       char frase[] = {'E', 'n', ' ', 'u', 'n', ' ', 'l', 'u', 'g', 'a', 'r', ' ', 'd', 'e', ' ', 'L', 'a', ' ', 'M', 'a',
'n', 'c', 'h', 'a'};
 
        int contador = 0;
        
        for(int i = 0; i < frase.length; i++){
            if(esVocal(frase[i]) == false){
                contador++;
            }
        }
        
        char frase2[] = new char[contador];
        int j = 0;
        
        for(int i = 0; i < frase.length; i++){
            if(esVocal(frase[i]) == false){
                frase2[j] = frase[i];
                j++;
            }
        }
        //mostrar
        for(int i = 0; i < frase2.length; i++){
            System.out.print("'" + frase2[i] + "'");
            if(i < frase2.length - 1){
                System.out.print(", ");
            }
        }
    }

    public static boolean esVocal(char caracter){
        if(caracter == 'a' || caracter == 'e' || caracter == 'i' || caracter == 'o' || caracter == 'u' || caracter == 'A' || caracter == 'E'
                || caracter == 'I' || caracter == 'O' || caracter == 'U'){
            return true;
        }
        return false;
    }
}