/*
 
 */
package Tercera.Ejercicio10;

import java.applet.Applet;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.Rectangle;

public class Pedal extends Rectangle{
    Image pedal;
    
    public Pedal(Image img, int posX){
        super(posX, 360, 45, 100);
        pedal = img;
    }
    
    public void paint(Graphics g, Applet e){
        g.drawImage(pedal, x, y, width, height, e);
    }
}
