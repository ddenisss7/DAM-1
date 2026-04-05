package EXAMENDOSDENISBANNOV.Ejercicio1;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;


public class Cuadrado extends Rectangle {

    Color color;

    public Cuadrado(int x, int y, int width, int height, Color color) {
        super(x, y, width, height);
        this.color = color;
    }

    public void paint(Graphics g) {
        g.setColor(color);
        g.fillRect(x, y, width, height);
    }
}
