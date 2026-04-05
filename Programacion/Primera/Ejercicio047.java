/* 
1) Implementar un metodo que reciba el array bidimensional de salarios 
y nos devuelva un vector unidimensional de 6 enteros con los salarios acumulados por mes. 

2) Implementar un metodo al que además le pases el vector donde se tienen que guardar los acumulados
*/
package Primera;

public class Ejercicio047 {
    public static void main(String arg[]) {
        int salarios[][] = {
            {1456, 982, 1764, 2435, 3124, 2100},
            {2187, 876, 3091, 1852, 4999, 2800},
            {3430, 1675, 2983, 1204, 2345, 1900},
            {4120, 2567, 3789, 1423, 1890, 2500}
        };

        String empleados[] = {"Javier", "Antonio", "Isabel", "José"};
        String meses[] = {"Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio"};

        // Primer método
        int acumulados[] = ganancias(salarios);

        for (int i = 0; i < meses.length; i++) {
            System.out.printf("En el mes de %s se acumuló un total de %d\n", meses[i], acumulados[i]);
        }
        
        // Segundo método 
        int acumSemestre[] = {0, 0, 0, 0, 0, 0};
       ganancias2(salarios, acumSemestre);
        
        System.out.println("\nAcumulado con ganancias2:");
        for (int i = 0; i < meses.length; i++) {
            System.out.printf("En el mes de %s se acumuló un total de %d\n", meses[i], acumSemestre[i]);
        }
    }

    // Método que devuelve los salarios acumulados por mes
    public static int[] ganancias(int matriz[][]) { 
        int acumulados[] = {0, 0, 0, 0, 0, 0};

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                acumulados[j] += matriz[i][j];
            }
        }
        return acumulados;
    }
    
    // Versión alternativa que recibe también el vector acumulador
    public static int[] ganancias2(int matriz2[][], int acumSemestre2[]) { 
        for (int i = 0; i < matriz2.length; i++) {
            for (int j = 0; j < matriz2[i].length; j++) {
                acumSemestre2[j] += matriz2[i][j];
            }
        }
        return acumSemestre2;
    }
}
