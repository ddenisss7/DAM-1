import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;

public class Circulo extends Rectangle {
    int velX, velY;
    Color color;

    public Circulo(int x, int y, int diametro) {
        super(x, y, diametro, diametro); 
        
        do {
            velX = (int) (Math.random() * 9) - 4;
            velY = (int) (Math.random() * 9) - 4;
        } while (velX == 0 && velY == 0);

        color = new Color((int)(Math.random()*256), (int)(Math.random()*256), (int)(Math.random()*256));
    }

    public void update() {
        x += velX;
        y += velY;

        if (x <= 0 || x >= (300 - width)) velX = -velX;
        if (y <= 0 || y >= (300 - height)) velY = -velY;
    }

    public void paint(Graphics g) {
        g.setColor(color);
        g.fillOval(x, y, width, height); 
    }
}