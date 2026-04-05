import java.applet.Applet;
import java.awt.Color;
import java.awt.Event;
import java.awt.Graphics;
import java.awt.Image;
import java.util.ArrayList;

public class JuegoBolas extends Applet implements Runnable {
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

        for (int i = circulos.size() - 1; i >= 0; i--) {
            Circulo c = circulos.get(i);
            
            if (c.contains(x, y)) {
                circulos.remove(i);
                
                int nuevoDiametro = c.width / 2;
                if (nuevoDiametro > 5) { 
                    circulos.add(new Circulo(c.x, c.y, nuevoDiametro));
                    circulos.add(new Circulo(c.x, c.y, nuevoDiametro));
                }
                break;
            }
        }
        return true;
    }
}