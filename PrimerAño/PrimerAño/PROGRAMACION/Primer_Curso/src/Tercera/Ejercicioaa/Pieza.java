public class Pieza {
    private int valor;
    private int x, y;
    private int origenX, origenY;
    private boolean activa;

    public Pieza(int valor, int x, int y) {
        this.valor = valor;
        this.x = x;
        this.y = y;
        this.origenX = x;
        this.origenY = y;
        this.activa = true;
    }

    public int getValor() {
        return valor;
    }

    public void aumentar() {
        if (valor < 10) {
            valor++;
        }
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public void setX(int x) { this.x = x; }
    public void setY(int y) { this.y = y; }

    public void moverA(int nx, int ny) {
        x = nx;
        y = ny;
    }

    public void volverAOrigen() {
        x = origenX;
        y = origenY;
    }

    public boolean estaActiva() {
        return activa;
    }

    public void desactivar() {
        activa = false;
    }
}