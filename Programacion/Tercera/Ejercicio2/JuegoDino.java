/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Tercera.Ejercicio2;

import java.applet.Applet;
import java.awt.Color;
import java.awt.Event;
import java.awt.Graphics;
import java.awt.Image;
import java.util.ArrayList;

/**
 *
 * @author Denis
 */
public class JuegoDino  extends Applet implements Runnable{
    
    public static final int TIEMPO = 35; //para el sleep
    Thread animacion;
    Graphics noseve;
    Image imagen;
    Dinosaurio dinosaurio;
    ArrayList<Obstaculo> muros;
    int contador = 0;
    boolean termina = false;
    
    @Override
    public void init() {
    imagen = this.createImage(300, 300);
    noseve = imagen.getGraphics();
    dinosaurio = new Dinosaurio();
    muros = new ArrayList<Obstaculo>();
    muros.add(new Obstaculo());
    this.setSize(300,300);
    }

    @Override
    public void start() {
        animacion = new Thread(this);
        animacion.start(); //el que llama al metodo run()
        
    }
    
    public void update(Graphics g){
        paint(g);
    }
   
    
    public void paint(Graphics g){
        noseve.setColor(Color.BLACK);
        noseve.fillRect(0, 0, 300, 310);
        dinosaurio.paint(noseve);    
        
        for(int i = 0; i < muros.size(); i++)
            muros.get(i).paint(noseve); //para pintarlo
        
        g.drawImage(imagen, 0, 0, this);
    }
    
      @Override
    public void run() {
        do{
            dinosaurio.update();
            contador += TIEMPO;
            if (contador > 3000){ //columna cada 3 segundos
                muros.add(new Obstaculo());
                contador = 0; //cada dos segundas creara una columna
            }
            if(muros.get(0).rect1.x < 0 - Obstaculo.ANCHURA) //desaparecera para liberar la memoria
                muros.remove(0);
                
            for(int i = 0; i < muros.size(); i++)
                muros.get(i).update(); //para que se actualice (como es lista se hace con bucle)
            
            termina = dinosaurio.colision(muros.get(0));
            if(termina){
                repaint();
                animacion.stop();
            }
            repaint();
            try{
                Thread.sleep(TIEMPO); //velocidad a la que se mueven los objetos
            } catch(InterruptedException e){}
        } while(true);
    }
   
    public boolean keyDown(Event e, int tecla){
        if(tecla == 32){
            dinosaurio.setSalto(true);
            
        return true;
    }
        return false;
}
}

    


