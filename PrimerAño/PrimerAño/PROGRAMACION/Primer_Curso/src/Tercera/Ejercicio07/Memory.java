package Tercera.Ejercicio07; // Paquete donde se encuentra el juego

import java.applet.Applet;     // Para crear la applet
import java.awt.Color;         // Para definir colores
import java.awt.Event;         // Para detectar clics del ratón
import java.awt.Graphics;      // Para pintar en pantalla
import java.awt.Image;         // Para manejar imágenes

public class Memory extends Applet implements Runnable {
    public static final int TIEMPO = 1000; // Tiempo entre chequeos (1 segundo)
    public static final int NUMDONUTS = 8; // Número de tipos de imágenes (pares de donuts)
    public static final int TAM = 4;       // Tamaño del tablero (4x4)

    Image imagen;            // Imagen de fondo para doble buffer
    Graphics noseve;         // Objeto gráfico para dibujar en buffer
    Image imagenes[];        // Array de imágenes de donuts
    Image reverso;           // Imagen del reverso de cada carta
    Casilla casillas[][];    // Matriz del tablero de casillas
    Casilla cuno, cdos;      // Casillas que el jugador ha seleccionado
    int cuentaSegundos = 0;  // Contador de tiempo
    int temporal = 0;        // Momento en que se seleccionó la segunda carta
    Thread animacion;        // Hilo de animación

    public void init() {
        imagen = this.createImage(420, 420);          // Crea imagen para el buffer
        noseve = imagen.getGraphics();                // Obtiene el contexto gráfico

        reverso = getImage(getCodeBase(), "Tercera/Ejercicio07/donutsMatch/reverso.png");

        imagenes = new Image[NUMDONUTS];              // Inicializa el array de imágenes
        for (int i = 0; i < NUMDONUTS; i++)
            imagenes[i] = getImage(getCodeBase(), "Tercera/Ejercicio07/donutsMatch/img" + (i+1) + ".png");

        casillas = new Casilla[TAM][TAM];             // Inicializa la matriz de casillas

        for (int i = 0; i < TAM; i++)
            for (int j = 0; j < TAM; j++)
                // Asigna imagen en orden y posición a cada casilla
                casillas[i][j] = new Casilla(reverso, imagenes[((i*TAM)+j) % (TAM*2)], 10 + (j * Casilla.DIM), 10 + (i * Casilla.DIM));

        desordenar();         // Baraja las casillas
        this.setSize(420, 420); // Establece el tamaño de la applet
    }

    // Método para barajar las imágenes de las casillas
    private void desordenar() {
        for (int i = 0; i < 25; i++) {
            int aleatorio1 = (int)(Math.random() * (TAM*TAM));
            int aleatorio2 = (int)(Math.random() * (TAM*TAM));

            // Intercambia las imágenes de las casillas aleatorias
            Image auxiliar = casillas[aleatorio1 / TAM][aleatorio1 % TAM].getDonut();
            casillas[aleatorio1 / TAM][aleatorio1 % TAM].setDonut(casillas[aleatorio2 / TAM][aleatorio2 % TAM].getDonut());
            casillas[aleatorio2 / TAM][aleatorio2 % TAM].setDonut(auxiliar);
        }
    }

    public void update(Graphics g) {
        paint(g);
    }

    public void start() {
        animacion = new Thread(this); // Crea y arranca el hilo
        animacion.start();
    }

    public void paint(Graphics g) {
        noseve.setColor(Color.BLACK);     // Color de fondo
        noseve.fillRect(0, 0, 420, 420);  // Dibuja fondo

        for (int i = 0; i < TAM; i++)
            for (int j = 0; j < TAM; j++)
                casillas[i][j].paint(noseve, this); // Dibuja cada casilla

        g.drawImage(imagen, 0, 0, this); // Muestra el buffer en pantalla
    }

    // Devuelve cuántas casillas han sido seleccionadas
    public int cuantos() {
        int num = 0;
        if (cuno != null) num++;
        if (cdos != null) num++;
        return num;
    }

    // Maneja los clics del ratón
    public boolean mouseDown(Event ev, int x, int y) {
        for (int i = 0; i < TAM; i++)
            for (int j = 0; j < TAM; j++)
                if (casillas[i][j].contains(x, y)) {
                    casillas[i][j].setDescubierta(true); // Muestra la imagen

                    switch (cuantos()) {
                        case 0:
                            cuno = casillas[i][j]; // Primera selección
                            break;
                        case 1:
                            cdos = casillas[i][j]; // Segunda selección
                            if (cuno.getDonut() == cdos.getDonut()) {
                                cuno = cdos = null; // Son iguales, se mantienen
                            } else {
                                temporal = cuentaSegundos; // Marca cuándo se seleccionaron para ocultarlas después
                            }
                    }

                    repaint();
                }
        return true;
    }

    // Hilo que controla el tiempo para ocultar casillas si no coinciden
    public void run() {
        do {
            cuentaSegundos++; // Avanza el reloj

            // Espera 3 "segundos" antes de ocultar si no coinciden
            if ((temporal != 0) && (cuentaSegundos - temporal == 3)) {
                cuno.setDescubierta(false);
                cdos.setDescubierta(false);
                cuno = cdos = null;
                repaint();
            }

            try {
                Thread.sleep(TIEMPO); // Espera un segundo entre cada ciclo
            } catch (InterruptedException e) {}
        } while (true); // Bucle infinito del juego
    }
}
