/*
 * Mostrar el dia que vendio mas entradas y cuantas fueron
 * .. menos ..
 */
package Primera;

/**
 *
 * @author usuario
 */
public class Ejercicio032 {
    public static void main(String arg[]){
        int salas[/*sala*/][/*espectadores*/] = {{10, 20, 30, 40, 50, 200, 180},{50, 60, 70, 80, 80, 300, 198},{90, 100, 110, 120, 130, 150, 120}};
        String dias[] = {"Lunes", "Martes", "Miercoles", "Jueves", "Viernes", "Sabado", "Domingo"};
        //String es una clase, sus elementos son objetos en vez de  elementos.
        int total_dia[] = {0, 0, 0, 0, 0, 0, 0};
        int dia_m = 0, dia_M = 0;
        for(int i=0; i <salas.length; i++){
            for(int j=0; j < salas[i].length; j++)
                total_dia[j]+=salas[i][j];
        }
        for(int i=0; i <total_dia.length; i++){
            if(total_dia[i]>total_dia[dia_M]){
                dia_M=i;
            }
            if(total_dia[i]<total_dia[dia_m]){
                dia_m=i;
            }
        }
        System.out.println("Mas ventas en "+dias[dia_M]+": "+total_dia[dia_M]);
        System.out.println("Menos ventas en "+dias[dia_m]+": "+total_dia[dia_m]);
    }
}
