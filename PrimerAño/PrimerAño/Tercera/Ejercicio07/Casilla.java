/*

 */
package Tercera.Ejercicio07;

import java.applet.Applet;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.Rectangle;

public class Casilla extends Rectangle{
    public static final int DIM = 100;
    private Image donut;
    private Image reverso;
    private boolean descubierta;
    
    public Casilla(Image rev, Image dot, int posX, int posY){
        super(posX, posY, DIM, DIM);
        reverso = rev;
        donut = dot;
        descubierta = false;
    }

    public Image getDonut() {
        return donut;
    }

    public void setDonut(Image donut) {
        this.donut = donut;
    }

    public Image getReverso() {
        return reverso;
    }

    public void setReverso(Image reverso) {
        this.reverso = reverso;
    }

    public boolean isDescubierta() {
        return descubierta;
    }

    public void setDescubierta(boolean tapada) {
        this.descubierta = tapada;
    }
    
    public void paint(Graphics g, Applet mem){            
        if(descubierta)
            g.drawImage(donut, x, y, width, height, mem);
        else
            g.drawImage(reverso, x, y, width, height, mem);
        g.setColor(Color.black);
        g.drawRect(x, y, width, height);
    }
}
