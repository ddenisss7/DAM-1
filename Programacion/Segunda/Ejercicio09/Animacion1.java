package Segunda.Ejercicio09;

import java.awt.Event;
import java.awt.Frame;
import java.awt.Graphics;

public class Animacion1 extends Frame implements Runnable{
    Thread animacion;
    String frames[] = {"*", "**", "***", "****", "*****", "****", "***", "**", "*"};
    int actual = 0;
    public static void main(String[] args){
        Animacion1 app = new Animacion1();
    }

    public Animacion1()  {
        super("Animacion sencilla");

        
        this.pack();
        this.setSize(400, 400);
        this.setVisible(true);
        
        animacion = new Thread(this);
        animacion.start();
    }
    
    public void paint(Graphics g){
        g.drawString(frames[actual], 80, 100);
    }
    
    @Override
    public void run() {
        do{
            actual = (actual + 1) % frames.length;
            repaint();
            
            try{
            Thread.sleep(100);
            } catch(InterruptedException e){}
        } while(true);
    }
    

        public boolean handleEvent(Event ev){
        if(ev.id == Event.WINDOW_DESTROY){
            System.exit(0);
            return true;
       
        }
        return false;
        
        }

   
    
}
