/*
 
 */
package Tercera.Ejercicio08;

public class MazoJuego extends Mazo{
    public static final int POSY = 200;
    
    public MazoJuego(int posX){
        super(posX, POSY, Carta.ANCHURA, Carta.ALTURA);
    }

    public boolean anadir(Carta carta){
        if(cartas.isEmpty() || (extraer().getColor() != carta.getColor()) && (carta.getValor()+1 == extraer().getValor())){
            cartas.add(carta);
            recolocar();
            return true;
        }
        return false;
    }
    
    public void recolocar(){
        if(cartas.size() == 1)
            extraer().update(x, y);
        else
            extraer().update(x, extraer().y + 30);
    }
}
