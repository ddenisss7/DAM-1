/*
Función charAt
mostrar por pantalla cuantas "a" hay en frases
 */
package Primera;


public class Ejercicio082 {
    public static void main(String arg[]) {
        String frase = "En un lugar de la Mancha, de cuyo nombre no quiero acordarme";
        char cadena[] = new char[150];
        int contador = 0;
        
        for(int i = 0; i < frase.length(); i++){
            cadena[i] = frase.charAt(i);
        }
        
        for (int i = 0; i < frase.length(); i++) {
                if (cadena[i] == 'a') {
                   contador++;
                }
        }
        
        System.out.printf("Cantidad de 'a': %d ", contador);
        
    }    
}
