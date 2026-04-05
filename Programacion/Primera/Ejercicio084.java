/*
Dado un String, eliminar los en espacion en blanco, sin utilizar la funcion replace.
Utilizando la funcion indexOf y la funcion concat
 */
package Primera;


public class Ejercicio084 {
    public static void main(String[] args) {
        String frase = "En un lugar de la Mancha, de cuyo nombre no quiero acordarme";


        int posicion = frase.indexOf(" "); 
      

        while (posicion != -1) {
            
            frase = frase.substring(0, posicion).concat(frase.substring(posicion+1));
            posicion = frase.indexOf(" ");
            
          
        }

      
     
        System.out.println(frase);
    }
}

