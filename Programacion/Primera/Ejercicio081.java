/*
Funcion replace
Funcion indexOf
 */
package Primera;


public class Ejercicio081 {
       public static void main(String arg[]) {
        String frase = "En un lugar de la Mancha, de cuyo nombre no quiero acordarme";
        
        //devuelve la frase modifica, pero no modifica la misma frase, hace falta meter el valor a frase
        frase = frase.replace('a', 'X');
        
        
        frase = frase.replace("lugXr", "sitio");
        
        
        System.out.printf("%s", frase);
        
        
        
        frase.indexOf("quiero"); //me devolvera el lugar por donde empiece, por cierto, solo devuelva la primera ocurrencia que encuentre
        
        //tambien se puede poner que busque a partir de la posicion "X"
        
        frase.indexOf("no", 20);
        
        int pos = frase.indexOf("quiero");
        System.out.println("\nLa palabra 'quiero' está en la posición: " + pos);

       }
}
