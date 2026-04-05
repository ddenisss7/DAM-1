/*
Implementar un metodo recursivo que reciba un numero entero y devuelva la suma de sus digitos
 */
package Primera;


public class Ejercicio101 {
    
    public static void main(String arg[]){
        System.out.println(sumarDigitos(181));
        
    }
    
 
    
    public static int sumarDigitos (int numero){
        
        if(numero == 0){
            return numero;
        } else {
            return sumarDigitos(numero / 10) + (numero % 10);
        }
            
    }
        
        
    }


