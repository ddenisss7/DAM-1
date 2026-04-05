package EXAMENNDOSDENISBANNOV.Ejercicio2;

import java.applet.Applet;
import java.awt.Color;
import java.awt.Event;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.Rectangle;
import java.util.ArrayList;

public class JuegoBola extends Applet implements Runnable {
        Thread animacion;
    Graphics noseve;
    Image imagen;
    ArrayList<Circulo> circulos;

    @Override
    public void init() {
        this.setSize(300, 300);
        imagen = this.createImage(300, 300);
        noseve = imagen.getGraphics();
        
        circulos = new ArrayList<Circulo>();
        circulos.add(new Circulo(50, 50, 200));
    }

    @Override
    public void start() {
        animacion = new Thread(this);
        animacion.start();
    }

    public void update(Graphics g) {
        paint(g);
    }

    public void paint(Graphics g) {
        noseve.setColor(Color.BLACK);
        noseve.fillRect(0, 0, 300, 300);

        for (int i = 0; i < circulos.size(); i++) {
            circulos.get(i).paint(noseve);
        }

        g.drawImage(imagen, 0, 0, this);
    }

    @Override
    public void run() {
        do {
            for (int i = 0; i < circulos.size(); i++) {
                circulos.get(i).update();
            }
            
            repaint();
            try {
                Thread.sleep(30); 
            } catch (InterruptedException e) {}
        } while (true);
    }

    @Override
    public boolean mouseDown(Event ev, int x, int y) {
        Rectangle raton = new Rectangle(x, y, 1, 1);

        for (int i = 0; i < circulos.size(); i++) {
            if (circulos.get(i).intersects(raton)) {
                int nuevoDiametro = circulos.get(i).width / 2;
                int viejaX = circulos.get(i).x;
                int viejaY = circulos.get(i).y;
                
                circulos.remove(i); 
                
                if (nuevoDiametro > 5) { 
                    circulos.add(new Circulo(viejaX, viejaY, nuevoDiametro));
                    circulos.add(new Circulo(viejaX, viejaY, nuevoDiametro));
                }
                break; 
            }
        }
        return true;
    }
}
