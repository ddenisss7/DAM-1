/*
 * Numero de repeticiones de la cadena
 */
package Primera;

/**
 *
 * @author usuario
 */
public class Ejercicio064 {
    public static void main(String arg[]){
        char frase[] = {'E','n','n','n','n',' ','u','n','n','n','n',' ',
                        'l','u','g','a','r',' ','d','e',' ','l','a',' ',
                        'M','a','n','n','n','c','h','a'};
        char subcadena[] = {'n','n','n'};
        
        int cont = 0;
        for(int i= 0; i < frase.length - subcadena.length; i++){
            if(subcadena[0] == frase[i]){
                int j = 0;
                while(j < subcadena.length && subcadena[j] == frase[i+j]){ //i es la posicion y j el desplazamiento
                    j++;
                }
                if(j == subcadena.length)
                    cont++;
            }
        }
        
        System.out.println(cont);
    }
}
