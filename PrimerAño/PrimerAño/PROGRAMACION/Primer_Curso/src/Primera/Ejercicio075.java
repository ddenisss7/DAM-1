/*
 * Tenemos una cadena de caracteres cargada con palabras, cada una esta separada por un espacio de la siguiente.
 * Modificarla para que cada palabra quede con su primer y ultimo caracter en Mayusculas.
 */
package Primera;

/**
 *
 * @author usuario
 */
public class Ejercicio075 {
    public static void main(String arg[]){
        char frase[] = {'E','n',' ','u','n',' ','l','u','g','a','r',
            ' ','d','e',' ','l','a',' ','M','a','r','c','h','a',' '};
        
        int inicio, fin;
        inicio = fin = 0;
        for(int i = inicio; i < frase.length; i++){
            if(frase[i] == ' '){
                fin = i-1;
                if(i < frase.length -1)
                    inicio = i+1;
                frase[fin] = Character.toUpperCase(frase[fin]);
                frase[inicio] = Character.toUpperCase(frase[inicio]);
            }
        }
        System.out.println(frase);
        
        inicio = fin = 0;
        while(fin < frase.length){
            while(frase[fin] != ' ')
                fin++;
            frase[fin-1] = Character.toUpperCase(frase[fin-1]);
            frase[inicio] = Character.toUpperCase(frase[inicio]);
            fin = inicio = fin+1;
        }
        System.out.println(frase);
    }
}
