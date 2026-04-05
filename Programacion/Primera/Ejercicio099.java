/*
a) Mostrar de cada asignatura el numero de suspensos;
b) Mostrar por pantalla la nota media de las calificaciones suspendidas
c) Muestra los nombres de los alumnos cuya media de calificaciones sea superior a 5
 */
package Primera;

public class Ejercicio099 {
    public static void main(String[] arg) {
        String[] asignaturas = {"Programacion", "Marcas", "Entornos", "Bases Datos"};
        String[] alumnos = {"Alumno1", "Alumno2", "Alumno3", "Alumno4", "Alumno5"};
        int[][] notas = {
            {3, 4, 5, 9}, 
            {4, 5, 7, 10}, 
            {2, 7, 10, 8},
            {5, 3, 6, 7},
            {4, 2, 5, 8}
        };

        // a) Suspensos por asignatura
        for (int i = 0; i < asignaturas.length; i++) {
            int suspensos = 0;

            for (int j = 0; j < alumnos.length; j++) {
                if (notas[j][i] < 5) {
                    suspensos++;
                }
            }

            System.out.printf("En la asignatura %s, han suspendido %d\n", asignaturas[i], suspensos);
        }

        // b) Media de todas las calificaciones suspendidas
        double sumaSuspensos = 0;
        int contadorSuspensos = 0;

        for (int i = 0; i < notas.length; i++) {
            for (int j = 0; j < asignaturas.length; j++) {
                if (notas[i][j] < 5) {
                    sumaSuspensos += notas[i][j];
                    contadorSuspensos++;
                }
            }
        }

        System.out.printf("La nota media de las calificaciones suspendidas es %.2f\n",
                          sumaSuspensos / contadorSuspensos);

        // c) Alumnos cuya media > 5
        System.out.println("\nAlumnos con media superior a 5:");

        for (int i = 0; i < alumnos.length; i++) {
            double suma = 0;

            for (int j = 0; j < asignaturas.length; j++) {
                suma += notas[i][j];
            }

            double media = suma / asignaturas.length;

            if (media > 5) {
                System.out.println(alumnos[i] + " con media = " + media);
            }
        }
    }
}
