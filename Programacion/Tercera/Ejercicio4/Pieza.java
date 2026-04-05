package Tercera.Ejercicio4;

import java.applet.Applet;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.Rectangle;

public class Pieza extends Rectangle{
    public static final int DIMENSION = 60;
    Image imagen;
    private boolean colocado = false;

    public Pieza(Image imagen) {
        super((int)(Math.random()*300 + 350), (int)(Math.random()*450), DIMENSION, DIMENSION);
        this.imagen = imagen;
    }

    public void paint(Graphics gg, Applet a){
        gg.drawImage(imagen, x, y, width, height, a);
    }

    public boolean isColocado() {
        return colocado;
    }

    public void setColocado(boolean colocado) {
        this.colocado = colocado;
    }
    
    public void mover(int x, int y) {
        this.x = x - (DIMENSION / 2);
        this.y = y - (DIMENSION / 2);
        
    }
    
}
