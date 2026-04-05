/*
 if inmediato:
    valor sobre el que influye la condicion = (condicion)? instrucción si se cumple: instrucción si no se cumple 
 */
package Tercera.Ejercicio03;

import java.applet.Applet;
import java.awt.Graphics;
import java.awt.Image;

public class Carta {
    public static final int ANCHURA = 100;
    public static final int ALTURA = 150;
    private int posX, posY;
    Image imagen;
    int valor;
    
    public Carta(Image img, int val){
        imagen = img;
        /*valor = val;
        if (val > 10) valor = 10;*/
        valor = (val > 10)? 10: val;
    }
    
    public void paint(Graphics g, Applet bj){
        g.drawImage(imagen, posX, posY, ANCHURA, ALTURA, bj);
    }

    public int getPosX() {
        return posX;
    }

    public void setPosX(int posX) {
        this.posX = posX;
    }

    public int getPosY() {
        return posY;
    }

    public void setPosY(int posY) {
        this.posY = posY;
    }
}
