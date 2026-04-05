package Segunda.Ejercicio08;

import java.awt.Canvas;
import java.awt.GraphicsConfiguration;
import java.awt.Event;
import java.awt.Graphics;
import java.util.ArrayList;


public class MiCanvas extends Canvas{
    private int tipo;
    DosPuntos actual;
    ArrayList<DosPuntos> lista;

    public MiCanvas(int tipo) {
        super();
        lista = new ArrayList<DosPuntos>();
        this.tipo = tipo;
    }

    public int getTipo() {
        return tipo;
    }

    public void setTipo(int tipo) {
        this.tipo = tipo;
    }

    @Override
    public void paint(Graphics grphcs) {
        for(int i = 0; i < lista.size() ; i++)
            lista.get(i).dibujar(grphcs);
        if(actual != null)
            actual.dibujar(grphcs);
    }
    
    public boolean mouseDown(Event ev, int x, int y){
        actual = new DosPuntos(x, y, tipo);
        return true;
    }
    
    public boolean mouseDrag(Event ev, int x, int y){
        if(actual != null){
            actual.finX = x;
            actual.finY = y;
            repaint();
        }
        return true;
    }
    
    public boolean mouseUp(Event ev, int x, int y){
        lista.add(actual);
        actual = null;
        return true;
    }
    
}
