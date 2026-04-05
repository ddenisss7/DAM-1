/*
Modificar la frase de manera que cada palabra desplace sus letras
una posicion a la derecha y la ultima letra se coloque en la 
primera posicion de las palabras
 */
package Primera;

public class Ejercicio066 {
    public static void main(String arg[]){
         char frase[] = {
            'E','n','Y','u','n',' ','l','u','g','a','r',' ','d','e',' ','l','a',' ','m','a','n','c','h','a',' '
        };
        
        int fin = 0;
        int inicio = 0;
        
        
        while(fin < frase.length){
                while(frase[fin] != ' ')
                    fin++;
                
                desplazarDerecha(frase, fin, inicio);
                
                inicio = fin = fin + 1;
        
        }
        System.out.println(frase);
                
        
   
    }

    private static void desplazarDerecha(char[] frase, int fin, int inicio) {
        char ultima = frase[fin - 1];
        
        for(int i = fin - 1; i > inicio; i--){
            frase[i] = frase[i - 1];
        }
        frase[inicio] = ultima;
    }
}
