import java.applet.Applet;
import java.awt.Color;
import java.awt.Event;
import java.awt.Graphics;
import java.awt.Image;
import java.util.ArrayList;

public class JuegoGrid extends Applet implements Runnable {
    Thread tiempoHilo;
    Graphics noseve;
    Image imagen;
    ArrayList<Cuadro> cuadros;
    int segundos = 0;
    boolean gameOver = false;

    // Array de 10 colores para las 10 columnas
    Color[] colores = {Color.RED, Color.BLUE, Color.GREEN, Color.YELLOW, Color.MAGENTA, 
                       Color.CYAN, Color.ORANGE, Color.PINK, Color.LIGHT_GRAY, Color.DARK_GRAY};

    @Override
    public void init() {
        this.setSize(400, 400); // Tamaño ventana
        imagen = this.createImage(400, 400);
        noseve = imagen.getGraphics();
        
        cuadros = new ArrayList<Cuadro>();
        
        // Crear el grid de 10x10
        int ancho = 30;
        int alto = 30;
        for (int i = 0; i < 10; i++) { // Filas
            for (int j = 0; j < 10; j++) { // Columnas
                // Cada columna (j) tiene un color distinto
                cuadros.add(new Cuadro(j * ancho + 10, i * alto + 50, ancho, alto, colores[j]));
            }
        }
    }

    @Override
    public void start() {
        tiempoHilo = new Thread(this);
        tiempoHilo.start();
    }

    public void update(Graphics g) {
        paint(g);
    }

    public void paint(Graphics g) {
        // Limpiar fondo
        noseve.setColor(Color.WHITE);
        noseve.fillRect(0, 0, 400, 400);

        // Si ya no hay cuadros, GAME OVER
        if (cuadros.isEmpty()) {
            gameOver = true;
            noseve.setColor(Color.RED);
            noseve.drawString("GAME OVER - Tiempo: " + segundos + " segundos", 100, 200);
        } else {
            // Dibujar cuadros
            for (int i = 0; i < cuadros.size(); i++) {
                cuadros.get(i).paint(noseve);
            }
            // Dibujar contador
            noseve.setColor(Color.BLACK);
            noseve.drawString("Tiempo: " + segundos + " s", 10, 20);
        }

        g.drawImage(imagen, 0, 0, this);
    }

    @Override
    public void run() {
        do {
            if (!gameOver) {
                segundos++; // Suma un segundo
            }
            repaint();
            try {
                Thread.sleep(1000); // Pausa de 1 segundo (1000 milisegundos)
            } catch (InterruptedException e) {}
        } while (true);
    }

    // Capturar clicks del ratón
    @Override
    public boolean mouseDown(Event ev, int x, int y) {
        if (!gameOver) {
            // Recorremos la lista para ver qué cuadro hemos tocado
            for (int i = 0; i < cuadros.size(); i++) {
                // El método .contains(x,y) de Rectangle comprueba si el click está dentro
                if (cuadros.get(i).contains(x, y)) {
                    cuadros.remove(i);
                    repaint();
                    break; // Salimos del bucle para no borrar varios a la vez
                }
            }
        }
        return true;
    }
}