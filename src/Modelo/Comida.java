package Modelo;

import java.awt.*;
import java.util.Random;

public abstract class Comida {
    protected int posicionX;
    protected int posicionY;
    protected Color color;
    protected int puntos;
    protected boolean activa;
    protected Random random;

    public Comida(Color color, int puntos){
        this.color = color;
        this.puntos = puntos;
        this.activa = true;
        this.random = new Random();
        generarPosicion();

    }
    public void generarPosicion(){
        this.posicionX = random.nextInt((28)+ 2)* 20;
        this.posicionY = random.nextInt((34)+ 4) * 20;
    }

    public abstract void iniciarComportamiento();
    public abstract void detenerComportamiento();

    public int getPosicionX() {
        return posicionX;
    }

    public int getPosicionY() {
        return posicionY;
    }

    public Color getColor() {
        return color;
    }

    public int getPuntos() {
        return puntos;
    }

    public boolean isActiva() {
        return activa;
    }

    public void setActiva(boolean activa) {
        this.activa = activa;
    }

    public boolean verificaPosicion(int x, int y){
        return activa && posicionX == x && posicionY == y;
    }
}

