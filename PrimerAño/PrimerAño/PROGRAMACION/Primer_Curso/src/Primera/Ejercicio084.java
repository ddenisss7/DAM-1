/*
 * Separar las palabras en el vector y ordenarlo - modificar frase
 */
package Primera;

/**
 *
 * @author usuario
 */
public class Ejercicio084 {
    
    public static void burbuja_ordena(String v[]){
        String aux;
        for(int i= 0; i < v.length-1; i++)
            for(int j=v.length-1; j > i; j--)
                if(v[j].compareTo(v[j-1]) < 0){
                    aux=v[j-1];
                    v[j-1]=v[j];
                    v[j]=aux;
                }
    }
    
    public static void main(String arg[]){
        String frase = "5Cinco 6Seis 2Dos 4Cuatro 1Uno 3Tres ";
        //Contar espacios
        int palabras = 0;
        for(int i = 0; i < frase.length(); i++)
            if(frase.charAt(i) == ' ')
                palabras++;
        String vector[] = new String[palabras];
        
        //Cargar vector
        int fin = frase.indexOf(' ');
        int inicio = 0;
        int k = 0;
        while(fin != -1){
            vector[k++] = frase.substring(inicio, fin); //inicio incluido y fin excluido
            inicio = fin+1;            
            fin = frase.indexOf(' ', inicio);
        }
        //Ordenar
            burbuja_ordena(vector);
        
        //Concatenar vector en frase
        frase = "";
        for(int i = 0; i < vector.length; i++)
            frase = frase.concat(vector[i] + " ");
        System.out.println(frase);
    }
}
