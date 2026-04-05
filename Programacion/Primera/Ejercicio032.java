/*
Mostrar por pantalla el dia en el que se vendieron mas entradas y cuantas se vendieron
y el dia en el que se vendieron menos entradas y cuantas
 */
package Primera;

public class Ejercicio032 {
    public static void main(String arg[]) {
        int salas[][] = {
            {10, 20, 30, 40, 45, 80, 0},
            {50, 60, 70, 80, 85, 74, 64},
            {655, 100, 110, 120, 125, 477},
            {56, 100, 123, 120, 125, 477},         
            {42, 100, 110, 432, 125, 354},         
            {652, 423, 123, 256, 644, 312}, 
            {452, 100, 525, 120, 542, 477}, 
            // Lunes, Martes, Miércoles...
        };

        
        double entradas[] = {0, 0, 0, 0, 0, 0, 0};

        String dias[] = {"Lunes", "Martes", "Miercoles", "Jueves", "Viernes", "Sabado", "Domingo"};

        // Calcular el total de entradas por día
        for (int i = 0; i < salas.length; i++) {
            for (int j = 0; j < salas[i].length; j++) {
                entradas[i] += salas[i][j];
            }
        }

    
        double mayor = entradas[0];
        double menor = entradas[0];
        int diaMayor = 0;
        int diaMenor = 0;

    
        for (int i = 1; i < entradas.length; i++) {
            if (entradas[i] > mayor) {
                mayor = entradas[i];
                diaMayor = i;
            }
            if (entradas[i] < menor) {
                menor = entradas[i];
                diaMenor = i;
            }
        }

        // Mostrar resultados
        System.out.printf(
            "El día que más se vendió fue %s, se vendieron %.0f. El día que menos se vendió fue %s, se vendieron %.0f.",
            dias[diaMayor], mayor, dias[diaMenor], menor
        );
    }
}

