/*
1- Organizar la información para que quede registrada
2-Mostrar por pantalla cuántos alumnos suspendieron por cada asignatura
3-Realizar la media de las notas menores a 5
4-Mostrar por pantalla los nombres de los alumnos que obtuvieron una media superior a 5
 */
package Primera;

/**
 *
 * @author dmaic
 */
public class Ejercicio098 {
    public static void main(String args[]) {
        String asignatura[] = {"Programación", "Marcas", "Entornos", "Base Datos"};
        int notas[][] = {
            {3, 4, 8, 9},
            {4, 5, 7, 10},
            {2, 7, 10, 8},
            {5, 3, 6, 7},
            {4, 2, 5, 8}
        };
        String alumnos[] = {"Alumno1", "Alumno2", "Alumno3", "Alumno4", "Alumno5"};
        
        //2-Mostrar por pantalla cuántos alumnos suspendieron por cada asignatura
        
        int susProgram = 0;
        int susMarcas = 0;
        int susEntornos = 0;
        int susBases = 0;
        
        for (int fila = 0; fila < alumnos.length; fila++) {
            if (notas[fila][0] < 5) {
                susProgram++;
            }
            if (notas[fila][1] < 5) {
                susMarcas++;
            }
            if (notas[fila][2] < 5) {
                susEntornos++;
            }
            if (notas[fila][3] < 5) {
                susBases++;
            }
        }
        System.out.println("Total suspensos programación " + susProgram);
        System.out.println("Total suspensos Marcas " + susMarcas);
        System.out.println("Total suspensos Entornos " + susEntornos);
        System.out.println("Total suspensos Bases " + susBases);
        
        //3-Realizar la media de las notas menores a 5
        
        double media = 0;
        int acum = 0;
        int totalSuspensos = 0;
        for(int fila = 0; fila < alumnos.length; fila++){
            for(int columna = 0; columna < asignatura.length; columna++){
                if(notas[fila][columna] <= 5){
                    acum += notas[fila][columna];
                    totalSuspensos++;
                }
            }
        }
        media = acum/totalSuspensos;
        System.out.printf("La media de las notas menores a 5 es: %.2f%n", media);
        System.out.println(" ");
        
        
        //4-Mostrar por pantalla los nombres de los alumnos que obtuvieron una media superior a 5
        
        for (int fila = 0; fila < alumnos.length; fila++) {
            int sumaNotas = 0;
            for (int columna = 0; columna < asignatura.length; columna++) {
                sumaNotas += notas[fila][columna];
            }
            double mediaAlumno = (double) sumaNotas / asignatura.length; 
            if (mediaAlumno > 5) {
                System.out.println(alumnos[fila] + " con media: " + mediaAlumno);
            }
        }
        
    }
}

