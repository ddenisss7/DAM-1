package com.salesianos.ed;

public class OperacionesDenis {
    public static void main(String[] args) {
        //Operaciones aritméticas
        int numeroUnoCambiado = 40;
		int b = 20;
        System.out.println("Suma: " + (numeroUnoCambiado + b));
        System.out.println("Resta: " + (numeroUnoCambiado - b));
        int c = (numeroUnoCambiado * b);
        System.out.println("Multiplicación: " + c);
        System.out.println("División: " + (numeroUnoCambiado / b));
        c = (numeroUnoCambiado % b);
        System.out.println("Módulo: " + c);

        // Librería Math
        double x = 25.0;
        double y; 
        System.out.println("Raíz cuadrada de " + x + ": " + Math.sqrt(x));
        y = Math.pow(x, 2);
        System.out.println("Potencia: " + x + "^2 = " + y);
        System.out.println("Número aleatorio entre 0 y 1: " + Math.random());

        // Arrays
        int[] numeros = {41, 12, 33, 94, 5};
        System.out.println("Elementos del array:");
        for (int num : numeros) {
            System.out.print(num + " ");
        }
        System.out.println();

        // Bucle for
        System.out.println("Bucle for:");
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Índice " + i + ": " + numeros[i]);
        }

        // Bucle while
        System.out.println("Bucle while:");
        int i = 0;
        while (i < numeros.length) {
            System.out.println("Índice " + i + ": " + numeros[i]);
            i++;
        }

        // Bucle do-while
        System.out.println("Bucle do-while:");
        i = 0;
        do {
            System.out.println("Índice " + i + ": " + numeros[i]);
            i++;
        } while (i < numeros.length);

        // Administración de strings
        String cadena = "Hola Mundo";
        System.out.println("String original: " + cadena);
        System.out.println("Longitud de la string: " + cadena.length());
        System.out.println("String en mayúsculas: " + cadena.toUpperCase());
        System.out.println("String en minúsculas: " + cadena.toLowerCase());
        System.out.println("Subcadena (0-4): " + cadena.substring(0, 4));
        System.out.println("Reemplazar 'Mundo' con 'Java': " + cadena.replace("Mundo", "Java"));

        // Intercambio de letras
        String cadenaIntercambiada = intercambiarLetras(cadena, 'a', 'o');
        System.out.println("String con letras intercambiadas: " + cadenaIntercambiada);
    }

    // Método para intercambiar letras en una string
    public static String intercambiarLetras(String str, char a, char b) {
        char[] charArray = str.toCharArray();
        for (int i = 0; i < charArray.length; i++) {
            if (charArray[i] == a) {
                charArray[i] = b;
            } else if (charArray[i] == b) {
                charArray[i] = a;
            }
        }
        return new String(charArray);
    }
}