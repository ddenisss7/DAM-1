package Tercera.Ejercicio4;
import java.applet.Applet;
import java.awt.Color;
import java.awt.Event;
import java.awt.Graphics;
import java.awt.Image;

public class Puzzle extends Applet{
    
    public static final int FILAS = 3;
    Graphics noseve;
    Image imagen;
    public static final int PIEZAS = 25;
    Image imagenes[];
    Pieza piezas[]; 
    Pieza actual;
    
    

    @Override
    public void init() {
        piezas = new Pieza[PIEZAS];
        imagenes = new Image[PIEZAS];
        for(int i = 0; i < PIEZAS; i++){
            imagenes[i] = getImage(getCodeBase(), "Tercera/Ejercicio4/ImagenesPuzzle/" + (i+1) + ".png");
            piezas[i] = new Pieza(imagenes[i]);
        }
        imagen = this.createImage(700, 500);
        noseve = imagen.getGraphics();
        this.setSize(300, 300);
        
    }


    public void update(Graphics g){
        paint(g);
    }
    

    public void paint(Graphics g){
        noseve.setColor(Color.BLACK);
        noseve.fillRect(0, 0 , 700, 500);
        for(int i = 0; i < PIEZAS; i++)
            piezas[i].paint(noseve, this);
            
        
        
        g.drawImage(imagen, 0, 0, this);
    }

    public boolean mouseDown(Event e, int x, int y){
        for(int i = 0; i < PIEZAS; i++)
            if(piezas[i].contains(x, y))
                actual = piezas[i];
        return true;
    }
    
    public boolean mouseDrag(Event e, int x, int y){
        if (actual != null)
            actual.mover(x, y);
        repaint();
        return true;
    }
    
    public boolean mouseUp(Event e, int x, int y){
        actual =  null;
        return true; 
    }
   
}

