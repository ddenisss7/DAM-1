package Segunda.Ejercicio04;

import java.util.Random;

public class Bombo {
    int bolas[];
    int numBolas;
    Random aleatorio;
    
    
    public Bombo(){
        bolas = new int[numBolas];
        for(int i=0; i < bolas.length; i++)
            bolas[i] = i+1;
        aleatorio = new Random();
       
    }
    
    public int Sacabola(){
        int numAleatorio = aleatorio.nextInt(numBolas);
        int bola = bolas[numAleatorio];
        bolas[numAleatorio] = bolas[numBolas - 1];
        numBolas--;
        return bola;
    }
    
}


