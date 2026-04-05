/*
 
 */
package Tercera.Ejercicio10;

import java.applet.Applet;
import java.awt.Color;
import java.awt.Event;
import java.awt.Graphics;
import java.awt.Image;
import java.util.ArrayList;

public class Juego extends Applet implements Runnable{
    public static final int NUMFOT= 5;
    Thread animacion;
    Image imagen;
    Graphics noseve;
    Image imgFondo;
    Fondo fondo;   
    Image imgCoche;
    Coche coche;
    Image fotogramas[];
    Rueda rueda;
    Image imgPedales[];
    Pedal pedales[];
    int velocidad = 70;
    Image imgLuces;

    public void init() {
        imagen = this.createImage(840, 500);
        noseve = imagen.getGraphics();
        
        imgFondo = getImage(getCodeBase(), "Tercera/Ejercicio10/imgsCoche/fondo.jpg");
        fondo = new Fondo (imgFondo, this);
        
        imgLuces = getImage(getCodeBase(), "Tercera/Ejercicio10/imgsCoche/lightBeam.png");
        imgCoche = getImage(getCodeBase(), "Tercera/Ejercicio10/imgsCoche/mercedes.png");
        coche = new Coche (imgCoche, imgLuces);
        
        fotogramas = new Image[NUMFOT];
        for(int i=0; i < NUMFOT; i++)
            fotogramas[i] = getImage(getCodeBase(), "Tercera/Ejercicio10/imgsCoche/rueda" +(i+1) + ".gif");
        
        rueda = new Rueda(fotogramas, 73);
        
        imgPedales = new Image[2];
        for(int i=0; i < imgPedales.length; i++)
            imgPedales[i] = getImage(getCodeBase(), "Tercera/Ejercicio10/imgsCoche/pedal" +(i+1) + ".png");
        
        pedales = new Pedal[2];
        for(int i=0; i < pedales.length; i++)
            pedales[i] = new Pedal(imgPedales[i], 395+(i*70));
 
        this.setSize(840, 500);
    }
    
    public void start(){
        animacion = new Thread(this);
        animacion.start();
    }
    
    public void update(Graphics g) {
        paint(g);
    }
    
    public void paint(Graphics g){
        fondo.paint(noseve);
        
        coche.paint(noseve, this);
        rueda.paint(noseve, this);
        
        for(int i=0; i < pedales.length; i++)
            pedales[i].paint(noseve, this);
        
        g.drawImage(imagen, 0, 0, this);
    }
    
    public void run(){
        do{
            
            rueda.update();
            
            fondo.update();
            
            repaint();
            
            try{
                Thread.sleep(velocidad);
            }catch(InterruptedException e){}
        }while(true);
    }
    
    public boolean mouseDown(Event ev, int x, int y){
        while(pedales[1].contains(x, y) && velocidad > 0){
            
        }
        
        while(pedales[0].contains(x, y))
            velocidad += 1;
        
        if(coche.contains(x, y))
            coche.encenderLuces();

        return true;
    }
}
