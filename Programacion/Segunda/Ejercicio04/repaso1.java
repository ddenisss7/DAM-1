import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;

public class Cuadro extends Rectangle {
    Color color;

    public Cuadro(int x, int y, int width, int height, Color color) {
        super(x, y, width, height);
        this.color = color;
    }

    public void paint(Graphics g) {
        g.setColor(color);
        g.fillRect(x, y, width, height);
        // Opcional: dibujar un borde negro para que se distingan
        g.setColor(Color.BLACK);
        g.drawRect(x, y, width, height);
    }
}