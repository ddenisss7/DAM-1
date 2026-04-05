/*
 
 */
package Tercera.Ejercicio10;

import java.applet.Applet;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.Rectangle;

public class Coche extends Rectangle{
    Image coche;
    Image luces;
    boolean encendidas;
    
    public Coche(Image img, Image lc){
        super(15, 280, 310, 270);
        coche = img;
        luces = lc;
        encendidas = false;
    }
    
    public void encenderLuces(){
        encendidas = !encendidas;
    }
    
    public void paint(Graphics g, Applet e){
        g.drawImage(coche, x, y, width, height, e);
        
        if(encendidas)
            g.drawImage(luces, x+width-39, y+108, 70, 50, e);
    }
}
