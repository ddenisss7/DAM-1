/*
 * Invertir orden de palabras
 */
package Primera;

/**
 *
 * @author usuario
 */
public class Ejercicio072 {
    public static void main(String arg[]){
        char frase[] = {' ','E','n',' ','u','n',' ','l','u','g','a','r',
            ' ','d','e',' ','l','a',' ','M','a','n','c','h','a'};
        int num = 2;
        char frase2[] = new char[num*frase.length];
        
        
        System.out.println(frase2);
        for(int i = 0; i<frase.length; i++)
                frase2[frase.length-i] = frase[i];
        //System.out.println(frase2);
        
        char aux;
        int lp = 0; // letras de la palabra (cuenta el espacio)
        
        for(int i= 0; i < frase2.length; i++){
            lp++;
            if(frase2[i] == ' '){
                int x = 1; //actualiza el final de palabra, evita sobrecambios
                for(int j = i-lp+1; j < i-x; j++){                    
                    aux = frase2[j];
                    frase2[j] = frase2[i-x];
                    frase2[i-x] = aux;
                    x++;
                }
                lp = 0;
            }
        }
        System.out.println(frase2);
        //otra solucion
        int inicio, fin;
        inicio = fin = frase.length-1;
        int pos = 0; // indice frase2[];
        while(inicio > 0){
            while(frase[inicio] != ' ')
                inicio--;
            for(int j = inicio; j<=fin; j++)
                frase2[pos++] = frase[j];
            fin = inicio = inicio-1;
        }
        
        System.out.println(frase2);
    }
}
