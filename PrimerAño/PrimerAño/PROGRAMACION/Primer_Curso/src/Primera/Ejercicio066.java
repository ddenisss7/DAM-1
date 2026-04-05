/*
 * Modifiicar la frase de manera que cada paabra desplace sus letras una posicion a la derecha
 * y la ultima letra se coloque en la primera posicion.
 */
package Primera;

import java.util.Scanner;

/**
 *
 * @author usuario
 */
public class Ejercicio066 {
    public static void main(String arg[]){
        char frase[] = {'E','n',' ','u','n',' ','l','u','g','a','r',
            ' ','d','e',' ','l','a',' ','M','a','n','c','h','a',' '};
        int inicio = 0,fin = 0;
        /*
        System.out.println("Print D to right or I to left");
        Scanner Sr = new Scanner(System.in);
        String letra = Sr.nextLine();
        */
        while(fin < frase.length){
            while(frase[fin] != ' ')
                fin++;
            //if(letra == "I")
            despIzquierda(frase, fin, inicio);
            //else if(letra == "D")
            despDerecha(frase, fin, inicio);

            inicio = fin = fin+1;
        }
        System.out.println(frase);
    }        
    private static void despDerecha(char[] frase, int fin, int inicio) {
        char aux;
        aux = frase[fin-1];
        for(int i=fin-1; i > inicio; i--)
            frase[i] = frase[i-1];
        frase[inicio] = aux;
    }
    //desplazar todos a la izquierda y la primera letra al final
    private static void despIzquierda(char[] frase, int fin, int inicio) {
        char aux;
        aux = frase[inicio];
        for(int i=inicio+1; i < fin; i++)
            frase[i-1] = frase[i];
        frase[fin-1] = aux;
    }
}
