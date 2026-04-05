/*
 
 */
package Tercera.Ejercicio10;

import java.applet.Applet;
import java.awt.Graphics;
import java.awt.Image;

public class Rueda {
    public static final int TAM = 50;
    private Image imagenes[];
    int indice = 0;
    int posX;
    
    public Rueda(Image imagenes[], int x) {
        this.imagenes = imagenes;
        posX = x;
    }

    public Image[] getImagenes() {
        return imagenes;
    }

    public void setImagenes(Image[] imagenes) {
        this.imagenes = imagenes;
    }
    
    public void paint(Graphics g, Applet e){
        g.drawImage(imagenes[indice], posX, 420, TAM, TAM, e);
        g.drawImage(imagenes[indice], posX+152, 420, TAM, TAM, e);
    }
    
    public void update(){
        indice = (indice + 1) % imagenes.length;     
    }
}
