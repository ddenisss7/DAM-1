/*
Modificar la frase de manera que cada palabra desplace sus letras
una posicion a la izquierda y la primera letra se coloque en la 
ultima posicion de las palabras
*/
package Primera;

public class Ejercicio067 {
    public static void main(String arg[]){
        char frase[] = {
            'E','n','Y','u','n',' ','l','u','g','a','r',' ',
            'd','e',' ','l','a',' ','m','a','n','c','h','a',' '
        };

        int fin = 0;
        int inicio = 0;

        while(fin < frase.length){
            
            while(frase[fin] != ' ')
                fin++;

         
            desplazarIzquierda(frase, inicio, fin);

          //siguiente palabra
            inicio = fin = fin + 1;
        }

        System.out.println(frase);  
    }

    private static void desplazarIzquierda(char[] frase, int inicio, int fin) {
        char primera = frase[inicio];

        // letras a la izquierda
        for(int i = inicio; i < fin - 1; i++){
            frase[i] = frase[i + 1];
        }

      
        frase[fin - 1] = primera;
    }
}
