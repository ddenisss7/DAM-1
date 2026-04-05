/*
 En una variable introducir un número de 3 cifras y mostrar por pantalla ese mismo número pero con letras. 
No tengáis en cuenta los números 11, 12, 13, 14, 15, que se lea diez y uno, diez y dos, diez y tres...
 */
package Primera;

public class Ejercicio099 {
    public static void main(String args[]) {
      
        String[][] valores = {
            {"", "uno", "dos", "tres", "cuatro", "cinco", "seis", "siete", "ocho", "nueve"},
            {"", "diez", "veinte", "treinta", "cuarenta", "cincuenta", "sesenta", "setenta", "ochenta", "noventa"},
            {"", "cien", "doscientos", "trescientos", "cuatrocientos", "quinientos", "seiscientos", "setecientos", "ochocientos", "novecientos"}
        };
        
        enLetras(valores, 181, 0);
        
    }    
    
    public static void enLetras(String[][] valores, int numero, int posicion){
        
        if(numero > 0){
            enLetras(valores, numero/10, posicion+1);
            System.out.print(valores[posicion   ][numero%10]);
        }
    
    }
}
