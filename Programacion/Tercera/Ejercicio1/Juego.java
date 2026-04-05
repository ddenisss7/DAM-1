package Tercera.Ejercicio1;

import java.applet.Applet; 
import java.awt.Color; 
import java.awt.Event; 
import java.awt.Graphics; 
import java.awt.Image; 
import java.util.ArrayList; 

public class Juego extends Applet implements Runnable { 
    public static final int TIEMPO = 35; 
    Thread animacion; 
    Image imagen; 
    Graphics noseve; 
    Gun gun; 
    ArrayList<Bala> balas; 
    ArrayList<Nave> naves;  
    
    boolean continua = true; 
    int contador = 0; 
    
    @Override
    public void init(){  
        imagen = this.createImage(300, 300); 
        noseve = imagen.getGraphics(); 
        gun = new Gun(); 
        balas = new ArrayList<Bala>(); 
        naves = new ArrayList<Nave>(); 
        for(int i = 0; i < 10; i++) 
            naves.add(new Nave()); 
        
        this.setSize(300,300); 
    }
       
    @Override
    public void update(Graphics g){ 
        paint(g); 
    }
    
    @Override
    public void start(){ 
        animacion = new Thread(this); 
        animacion.start(); 
    }
    
    @Override
    public void paint(Graphics g){ 
        noseve.setColor(Color.BLACK); 
        noseve.fillRect(0, 0, 300, 300); 
        gun.dibujar(noseve); 
        for(Bala bala : balas) 
            bala.paint(noseve); 
        
        for(Nave nave : naves) 
            nave.paint(noseve); 
        
        if(!continua) noseve.drawString("GAME OVER", 120, 140); 
        g.drawImage(imagen, 0, 0, this); 
    }
    
    @Override
    public void run(){ 
        do{ 
            contador += TIEMPO; 
            if(contador >= 3000){ 
                contador = 0; 
                naves.add(new Nave()); 
            }
            for(Bala bala : balas) 
                bala.update(naves);
             
            for(Nave nave : naves) 
                nave.update(); 
            
            boolean salir = false; 
            for(Bala bala : balas){ 
                for(Nave nave : naves)
                    if(bala.intersects(nave)){ 
                        naves.remove(nave); 
                        salir = true; 
                        break; 
                    }
                if(salir){ 
                    balas.remove(bala); 
                    break; 
                }
            }
            
            if(!continua){ 
                repaint(); 
                animacion.stop(); 
            }
            repaint(); 
            try{ 
                Thread.sleep(TIEMPO); 
            }catch(InterruptedException e){}  
        }while(true); 
    }
    
    @Override
    public boolean mouseMove(Event e, int x, int y){ 
        gun.actualizar(x); 
        return true;  
    }
    
    @Override
    public boolean mouseDown(Event e, int x, int y){ 
        balas.add(new Bala(x)); 
        return true; 
    }
}