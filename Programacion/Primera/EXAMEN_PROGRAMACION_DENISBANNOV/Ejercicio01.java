/*
Dado un vector de 10 enteros, que contiene sólo valores entre 1 y 5, mostrar por
pantalla cuántas veces aparece cada número dentro del vector.

 */
package Primera.EXAMEN_PROGRAMACION_DENISBANNOV;

public class Ejercicio01 {
    public static void main(String[] args) {
        int vector[] = {3, 3, 4, 1, 3, 1, 5, 3, 5, 1};
        int contadorUno = 0;
        int contadorDos = 0;
        int contadorTres = 0;
        int contadorCuatro = 0;
        int contadorCinco = 0;
     
        
        for(int i = 0; i<vector.length; i++){
            
            if(vector[i] == 1){
                contadorUno++;
            }
            
            if(vector[i] == 2){
                contadorDos++;
            }
            
            if(vector[i] == 3){
                contadorTres++;
            }
            
            if(vector[i] == 4){
                contadorCuatro++;
            }
            
            if(vector[i] == 5){
                contadorCinco++;
            }
            
        }
        
        System.out.printf("El 1 sale %d veces", contadorUno);
        System.out.println("");
        System.out.printf("El 2 sale %d veces", contadorDos);
        System.out.println("");
        System.out.printf("El 3 sale %d veces", contadorTres);
        System.out.println("");
        System.out.printf("El 4 sale %d veces", contadorCuatro);
        System.out.println("");
        System.out.printf("El 5 sale %d veces", contadorCinco);
        
    }
}
