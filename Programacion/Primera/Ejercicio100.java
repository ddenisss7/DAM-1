/*
Tienes que poner por escrito en nombre de un numero de hasta 3 cifras
 */
package Primera;


public class Ejercicio100 {
    
        public static String[][] valores = {{"", " y uno", " y dos", " y tres", " y cuatro", " y cinco", " y seis", " y siete", " y ocho", " y nueve"},
                              {"", " diez", " veinte", " treinta", " cuarenta", " cincuenta", " sesenta", " setenta", " ochenta", " noventa"},
                              {"", "Ciento", "Doscientos", "Trescientos", "Cuatrocientos", "Quinientos", "Seiscientos", "Setecientos", "ochocientos", "Novecientos"}};
                
    public static void main(String arg[]){
        ensenarNumero(181, 0);
        
    }
    
 
    
    public static void ensenarNumero(int numero, int posicion){
        
        
           if(numero > 0){
                
            ensenarNumero(numero/10, posicion+1);
            System.out.printf("%s ", valores[posicion][numero % 10]);
        }
        
        
    }
}

