/*
 
 */
package Tercera.Ejercicio09;

import java.applet.Applet;
import java.awt.Color;
import java.awt.Event;
import java.awt.Graphics;
import java.awt.Image;
import java.util.ArrayList;

public class Snake extends Applet implements Runnable{
    public static final int TIEMPO = 300;
    Serpiente serpiente;
    Thread animacion;
    Image imagen;
    Graphics noseve;
    Image imgCasilla;
    Image imgManzana;
    int contador = 0;
    ArrayList<Eslabon> manzanas;

    public void init() {
        imagen = this.createImage(840, 700);
        noseve = imagen.getGraphics();
        
        imgCasilla = getImage(getCodeBase(), "Tercera/Ejercicio09/casilla.png");
        
        serpiente = new Serpiente(imgCasilla);
        
        imgManzana = getImage(getCodeBase(), "Tercera/Ejercicio09/manzana.png");
        
        manzanas = new ArrayList<Eslabon>();
        
        this.setSize(840, 700);
    }
    
    public void start(){
        animacion = new Thread(this);
        animacion.start();
    }
    
    public void update(Graphics g) {
        paint(g);
    }
    
    public void paint(Graphics g){
        noseve.setColor(Color.white);
        noseve.fillRect(0, 0, 840, 700);
        
        for(Eslabon manzana : manzanas)
            manzana.paint(noseve, this);
        
        serpiente.paint(noseve, this);

        g.drawImage(imagen, 0, 0, this);
    }
    
    public boolean keyDown(Event e, int tecla){
        serpiente.mover(tecla);
        return true;
    }  
    
    public void run(){
        do{
            contador += TIEMPO;
            if (contador >= 5000){
                manzanas.add(new Eslabon(imgManzana, (int)(Math.random()*840+(Eslabon.TAM))+Eslabon.TAM, (int)(Math.random()*700-(Eslabon.TAM))+Eslabon.TAM, 0));
                contador = 0;
            }
            
            for(Eslabon manzana : manzanas)
                if(serpiente.primerEslabon().intersects(manzana)){
                    serpiente.anadir(imgCasilla);
                    manzanas.remove(manzana);
                    break;
                }
            
            serpiente.update();
            repaint();
            
            try{
                Thread.sleep(TIEMPO);
            }catch(InterruptedException e){}
        }while(true);
    }
}
