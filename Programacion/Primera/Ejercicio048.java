/*
1) Implementar un metodo que reciva el array bidimensional de salarios y nos
devuelva un vector unidmensional de 6 enteros con los salarios acumulados por ejemplo
 */
package Primera;


public class Ejercicio048 {
    public static void main(String arg[]) {
        int salarios[][] = {
            {1456, 982, 1764, 2435, 3124, 2100},
            {2187, 876, 3091, 1852, 4999, 2800},
            {3430, 1675, 2983, 1204, 2345, 1900},
            {4120, 2567, 3789, 1423, 1890, 2500}
        };

        String empleados[] = {"Javier", "Antonio", "Isabel", "José"};

        // Primer método
        int acumulados[] = ganancias(salarios);

        for (int i = 0; i < empleados.length; i++) {
            System.out.printf("El empleado %s acumuló un total de %d\n", empleados[i], acumulados[i]);
        }

        // Segundo método
        int acumEmpleados[] = {0, 0, 0, 0};
        ganancias2(salarios, acumEmpleados);

        System.out.println("\nAcumulado con ganancias2:");
        for (int i = 0; i < empleados.length; i++) {
            System.out.printf("El empleado %s acumuló un total de %d\n", empleados[i], acumEmpleados[i]);
        }
    }

    // Método que devuelve los salarios acumulados por empleado
    public static int[] ganancias(int matriz[][]) { 
        int acumulados[] = {0, 0, 0, 0};

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                acumulados[i] += matriz[i][j];
            }
        }
        return acumulados;
    }

    // Versión alternativa que recibe también el vector acumulador
    public static int[] ganancias2(int matriz[][], int acumEmpleados[]) { 
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                acumEmpleados[i] += matriz[i][j];
            }
        }
        return acumEmpleados;
    }
}
