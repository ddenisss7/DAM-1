/*
 
 */
package Tercera.Ejercicio08;

import java.applet.Applet;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.Rectangle;

public class Carta extends Rectangle{
    public static final int ANCHURA = 100;
    public static final int ALTURA = 150;    
    public static final int ROJO = 1;
    public static final int NEGRO = 2;
    public static final int PICAS = 1;
    public static final int ROMBOS = 2;
    public static final int CORAZONES = 3;
    public static final int TREBOLES = 4;

    Image imagen;
    private int valor;
    private int color;
    private int palo;
    
    public Carta(Image img, int val,int c, int p){
        super(-200, -200, ANCHURA, ALTURA);
        imagen = img;
        valor = val;
        color = c;
        palo = p;
    }
    
    public int getValor() {
        return valor;
    }

    public int getColor() {
        return color;
    }

    public int getPalo() {
        return palo;
    }
    
    public void update(int posX, int posY){
        x = posX;
        y = posY;
    }
    
    public void paint(Graphics g, Applet bj){
        g.drawImage(imagen, x, y, width, height, bj);
    }
}
