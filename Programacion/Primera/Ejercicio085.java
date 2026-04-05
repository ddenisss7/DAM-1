/*
Modificar frase, de manera que sus palabras (se separan por un espacio en blanco)
queden ordenadas alfabeticamente.
*/
package Primera;

public class Ejercicio085 {
    public static void main(String[] args) {
        String frase = "5Cinco 6Seis 2Dos 4Cuatro 1Uno 3Tres";
        String vector[];
        
        // Contar
        int cont = 1; // empezamos en 1 porque siempre hay al menos una palabra
        int posicion = frase.indexOf(" ");
        
        while (posicion != -1) {
            cont++;
            posicion = frase.indexOf(" ", posicion + 1);
        }
        
        vector = new String[cont];
        
        // Cargar el vector con las palabras
        int inicio = 0;
        int fin = frase.indexOf(" ");
        
        for (int i = 0; i < vector.length - 1; i++) {
            vector[i] = frase.substring(inicio, fin);
            inicio = fin + 1;
            fin = frase.indexOf(" ", inicio);
        }
        // Cargar la última palabra
        vector[vector.length - 1] = frase.substring(inicio);
        
        // Ordenar los elementos del vector
        String inter;
        for (int contador = 0; contador < vector.length - 1; contador++) {
            for (int i = 0; i < vector.length - 1 - contador; i++) {
                if (vector[i].compareTo(vector[i + 1]) > 0) {
                    inter = vector[i];
                    vector[i] = vector[i + 1];
                    vector[i + 1] = inter;
                }
            }
        }
        
        // Cargar frase con los elementos del vector
        frase = "";
        for (int i = 0; i < vector.length; i++) {
            frase = frase.concat(vector[i]);
            if (i < vector.length - 1) {
                frase = frase.concat(" "); // agregar espacio entre palabras
            }
        }
        
        System.out.println(frase);
    }
}
