package Segunda.Ejercicio13;



import java.applet.Applet;
import java.awt.Color;
import java.awt.Event;
import java.awt.Graphics;
import java.awt.Image;
import java.util.ArrayList;



public class Flappy extends Applet implements Runnable{

    public static final int TIEMPO = 35; //para el sleep
    Thread animacion;
    Graphics noseve;
    Image imagen;
    Pajaro pajaro;
    ArrayList<Columna> columnas; //Lista para que haya un número indeterminado de columnas
    int contador = 0;
    boolean termina = false;
    
    @Override
    
    public void init() {
      
        imagen = this.createImage(300, 300);
        noseve = imagen.getGraphics();
        pajaro = new Pajaro();
        columnas = new ArrayList<Columna>();
        columnas.add(new Columna());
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
        pajaro.paint(noseve);
        
        if(termina)noseve.drawString("GAME OVER", 120, 140); //si no continua (si choca) 

        
        for(int i = 0; i < columnas.size(); i++)
            columnas.get(i).paint(noseve); //para pintarlo
            
        
        g.drawImage(imagen, 0, 0, this);    
    }
    
      @Override
    public void run() {
        do{ 
            pajaro.update(); //para que actualice su posicion
            contador += TIEMPO;
            if (contador > 3000){ //columna cada 3 segundos
                columnas.add(new Columna());
                contador = 0; //cada dos segundas creara una columna
            }
            if(columnas.get(0).rect1.x < 0 - Columna.ANCHURA) //desaparecera para liberar la memoria
                columnas.remove(0);
                
            for(int i = 0; i < columnas.size(); i++)
                columnas.get(i).update(); //para que se actualice (como es lista se hace con bucle)
            
            termina = pajaro.colision(columnas.get(0));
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
            pajaro.saltar();
        }
        return true;
    }
}

    

