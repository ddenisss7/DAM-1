/*
Crearemos un canvas par dibujar óvalos, rectangulos o lineas.
 */
package Segunda.Ejercicio08;

import java.awt.Event;
import java.awt.Frame;
import java.awt.Menu;
import java.awt.MenuBar;
import java.awt.MenuItem;

public class DibujarApp extends Frame{
    MiCanvas canvas;
    
    
    public static void main(String[] args){
        DibujarApp app = new DibujarApp();
    }

    public DibujarApp()  {
        super("Dibujar");

        setup();
        
        this.pack();
        this.setSize(400, 400);
        this.setVisible(true);

        
}

    
    private void setup(){
        MenuBar menuBar = new MenuBar();
        Menu menu1 = new Menu("Fichero");
        menu1.add(new MenuItem("Nuevo"));
        menu1.addSeparator();
        menu1.add(new MenuItem("Salir"));
        menuBar.add(menu1);
        Menu menu2 = new Menu("Dibujar");
        menu2.add(new MenuItem("Linea"));
        menu2.add(new MenuItem("Ovalo"));
        menu2.add(new MenuItem("Rectangulo"));
        menuBar.add(menu2);
        this.setMenuBar(menuBar);
        canvas = new MiCanvas(DosPuntos.LINEA);
        this.add("Center", canvas);
}

        public boolean handleEvent(Event ev){
        if(ev.id == Event.WINDOW_DESTROY){
            System.exit(0);
            return true;
        } else if(ev.id == Event.ACTION_EVENT){
            if(ev.target instanceof MenuItem){
                if(ev.arg.equals("Salir")){
                    System.exit(0);
                    return true;
                } else if(ev.arg.equals("Linea")){
                    canvas.setTipo(DosPuntos.LINEA);
                    return true;
                } else if(ev.arg.equals("Ovalo")){
                    canvas.setTipo(DosPuntos.OVALO);
                    return true;
                } else if(ev.arg.equals("Rectangulo")){
                    canvas.setTipo(DosPuntos.RECTANGULO);
                    return true;
            }
          }       
        }
        return false;
        
    }
    
}
