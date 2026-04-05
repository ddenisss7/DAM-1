/*
 * invertir palabras
 */
package Primera;

/**
 *
 * @author usuario
 */
public class Ejercicio065 {
     public static void main(String arg[]){
        char frase1[] = {'E','n',' ','u','n',' ','l','u','g','a','r',
            ' ','d','e',' ','l','a',' ','M','a','n','c','h','a',' '};
        
        char frase2[] = {'E','n',' ','u','n',' ','l','u','g','a','r',
            ' ','d','e',' ','l','a',' ','M','a','n','c','h','a',' '};
        
        System.out.println(frase1);
        char aux;
        int lp = 0; // letras de la palabra (cuenta el espacio)
        
        for(int i= 0; i < frase1.length; i++){
            lp++;
            if(frase1[i] == ' '){
                int x = 1; //actualiza el final de palabra, evita sobrecambios
                for(int j = i-lp+1; j < i-x; j++){                    
                    aux = frase1[j];
                    frase1[j] = frase1[i-x];
                    frase1[i-x] = aux;
                    x++;
                }
                lp = 0;
            }
        }
        
        
        //Metodo de CLASE
        int inicio, fin;
        inicio = fin = 0;
        char intercambio;
        
        while(fin < frase2.length){
            while(frase2[fin] != ' ')
                fin++;
            for(int i=inicio; i <= (fin-inicio)/2; i++){
                intercambio = frase2[inicio];
                frase2[inicio] = frase2[fin-(i+1)];
                frase2[fin-(i+1)] = intercambio;
                inicio++;
            }
            inicio = fin = fin+1;
        }
        
        System.out.println(frase1);
        System.out.println(frase2);
    }
}
