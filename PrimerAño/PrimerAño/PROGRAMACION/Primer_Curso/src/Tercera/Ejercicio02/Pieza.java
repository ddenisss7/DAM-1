/*

 */
package Tercera.Ejercicio02;

import java.applet.Applet;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.Rectangle;

public class Pieza extends Rectangle {
    public static final int DIMENSION = 60;
    Image imagen;
    int posicion;
    boolean bloqueada = false;
    
    public Pieza(Image img, int pos){
        super((int)(Math.random()*300) + 350, (int)(Math.random()*450), DIMENSION, DIMENSION);
        imagen = img;
        posicion = pos;
        
    }
    
    public void paint(Graphics g, Applet puzzle){
        g.drawImage(imagen, x, y, puzzle);
    }
    
    public boolean isBloqueada(){
        return bloqueada;
    }
    
    public void setBloqueada(boolean bloq){
        this.bloqueada = bloq;
    }
    
    public void ajustar(int posX, int posY){
        x = posX;
        y = posY;
    }
    
    public void mover(int posX, int posY){
        x = posX - (DIMENSION / 2);
        y = posY - (DIMENSION / 2);
    }
}
