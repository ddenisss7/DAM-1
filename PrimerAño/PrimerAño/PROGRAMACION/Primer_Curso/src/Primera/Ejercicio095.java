/*
Sacar con recursividad el número clasificado por los diferentes strings: 
Ejemplo 256809
unidades- 9
decenas-0
centenas 8
etc...
 */
package Primera;

/**
 *
 * @author dmaic
 */
public class Ejercicio095 {
    public static void main(String[] args) {
        String medidas[] = {"Unidades", "Decenas", "Centenas", "Unidades de millar", "Decenas de millar", "Centenas de millar"};
        int numero = 256809;

        
        descomponerNumero(numero, medidas, 0);
    }

    
    public static void descomponerNumero(int numero, String[] medidas, int posicion) {
        if (numero == 0) {
            return; 
        }

        
        int resto = numero % 10;

        
        System.out.println(medidas[posicion] + " - " + resto);

        
        descomponerNumero(numero / 10, medidas, posicion + 1);
    }
}
