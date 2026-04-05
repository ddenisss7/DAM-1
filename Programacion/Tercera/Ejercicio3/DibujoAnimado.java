package Tercera.Ejercicio3;

import java.applet.Applet;
import java.awt.Graphics;
import java.awt.Image;

public class DibujoAnimado {
    private Image imagenes[];
    int indice = 0;
    
    public DibujoAnimado(Image[] imagenes) {
        this.imagenes = imagenes;
    }

    public void setImagenes(Image[] imagenes) {
        this.imagenes = imagenes;
    }
    
    
    public void paint(Graphics g, Applet a){
        g.drawImage(imagenes[indice], 0, 0, 200, 250, a);
    }
    
    public void update(){
        indice = (indice + 1) % imagenes.length;
    }
    
    
    
}
