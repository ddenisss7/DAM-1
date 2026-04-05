package EXAMENDOSDENISBANNOV.Ejercicio1;


import java.applet.Applet;
import java.awt.Color;
import java.awt.Event;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.Rectangle;
import java.util.ArrayList;

public class Juego extends Applet implements Runnable {
    Thread Animacion;
    Graphics noseve;
    Image imagen;
    ArrayList<Cuadrado> cuadros;
    int segundos = 0;
    boolean acabado = false;

    Color[] colores = {Color.RED, Color.BLUE, Color.GREEN, Color.YELLOW, Color.MAGENTA, 
                       Color.CYAN, Color.ORANGE, Color.PINK, Color.LIGHT_GRAY, Color.DARK_GRAY};

    @Override
    public void init() {
        this.setSize(400, 400); 
        imagen = this.createImage(400, 400);
        noseve = imagen.getGraphics();
        
        cuadros = new ArrayList<Cuadrado>();
        
        int ancho = 30;
        int alto = 30;
        for (int i = 0; i < 10; i++) { 
            for (int j = 0; j < 10; j++) { 
                cuadros.add(new Cuadrado(j * ancho + 10, i * alto + 50, ancho, alto, colores[j]));
            }
        }
    }

    @Override
    public void start() {
        Animacion = new Thread(this);
        Animacion.start();
    }

    public void update(Graphics g) {
        paint(g);
    }

    public void paint(Graphics g) {
        noseve.setColor(Color.WHITE);
        noseve.fillRect(0, 0, 400, 400);

        if (cuadros.size() ==  0) {
            acabado = true;
            noseve.setColor(Color.RED);
            noseve.drawString("GAME OVER", 100, 200);
        } else {
            for (int i = 0; i < cuadros.size(); i++) {
                cuadros.get(i).paint(noseve);
            }
            noseve.drawString("Contador: " + segundos + " s", 10, 10);
        }

        g.drawImage(imagen, 0, 0, this);
    }

    @Override
    public void run() {
        int segundos = 0;
        do {
            if (acabado == false) {
                segundos++; 
            }
            repaint();
            try {
                Thread.sleep(1000); 
            } catch (InterruptedException e) {}
        } while (true);
    }

   @Override
    public boolean mouseDown(Event ev, int x, int y) {
        if (acabado == false) {
            Rectangle raton = new Rectangle(x, y, 1, 1); 
            
            for (int i = 0; i < cuadros.size(); i++) {
                if (cuadros.get(i).intersects(raton)) {
                    cuadros.remove(i);
                    repaint();
                    break; 
                }
            }
        }
        return true;
    }
}
