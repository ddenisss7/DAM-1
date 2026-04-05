package Primera;

public class Ejercicio051 {
    public static void main(String[] args) {
        int a = 5;
        int b = 2;

        // Calcular combinaciones usando la función factorial
        int resultado = factorial(a) / (factorial(b) * factorial(a - b));

        System.out.printf("C(%d, %d) = %d%n", a, b, resultado);
    }

    // Función factorial
    public static int factorial(int numero) {
        int i = 1; // se inicia en 1, no en 0
        for (int j = 1; j <= numero; j++) {
            i = i * j;
        }
        return i;
    }
}
