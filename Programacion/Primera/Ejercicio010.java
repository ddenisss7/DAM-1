public class Ejercicio010 {
    public static void main(String[] args) {
        int n = 5;  // número para calcular el factorial
        int factorial = 1;

        for (int i = 1; i <= n; i++) {
            factorial = factorial * i;
        }

        System.out.printf("El factorial de %d es: %d%n", n, factorial);
    }
}
