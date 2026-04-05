/*
Las palabras de frase están separadas por espacios en blanco.
Meter en frase2 las misma palabras que hay en frase pero en orden inverso
*/
package Primera;

public class Ejercicio073 {
    public static void main(String arg[]){
        char frase[] = {' ', 'H', 'o', 'l', 'a', ' ', 'c', 'a', 'm', 'p', 'e', 'ó', 'n'};
        char frase2[] = new char[150];
        
        int inicio = frase.length - 1;
        int fin = frase.length - 1;
        int pos = 0;
        
        while(inicio >= 0){
            
            while(frase[inicio] != ' ' )
                inicio--;
            
            
            for(int i =inicio; i <= fin; i++)
                frase2[pos++] = frase[i];

            
            inicio = fin = inicio -1;
            
        }
        
        System.out.println(frase2);
        
    }
}
