package Modelo;

public class Serpiente {
    private int[] posicionesX;
    private int[] posicionesY;
    private int longitud;
    private String direccion;

    public Serpiente() {
        this.posicionesX = new int[800];
        this.posicionesY = new int[800];
        posicionesX[0] = 300;
        posicionesX[1] = 280;
        posicionesX[2] = 260;
        posicionesX[3] = 240;
        posicionesX[4] = 220;

        posicionesY[0] = 400;
        posicionesY[1] = 400;
        posicionesY[2] = 400;
        posicionesY[3] = 400;
        posicionesY[4] = 400;

        this.longitud = 5;
        this.direccion = "Derecha";
    }
    public void crecer(){
        this.longitud += 1;
    }
    public void cambiarDireccion(String nuevaDireccion){
        if (this.direccion.equals("Derecha") && nuevaDireccion.equals("Izquierda")) {
            return;}
        if (this.direccion.equals("Izquierda") && nuevaDireccion.equals("Derecha")) {
            return;}
        if (this.direccion.equals("Abajo") && nuevaDireccion.equals("Arriba")) {
            return;}
        if (this.direccion.equals("Arriba") && nuevaDireccion.equals("Abajo")) {
        return;}
        this.direccion = nuevaDireccion;
    }

    public void mover(){
        for (int i = longitud - 1; i > 0; i--) {
            posicionesX[i] = posicionesX[i - 1];
            posicionesY[i] = posicionesY[i - 1];
        }
        switch (this.direccion) {
            case "Derecha"-> posicionesX[0] = posicionesX[0] + 20;
            case "Izquierda"-> posicionesX[0] = posicionesX[0] - 20;
            case "Abajo"-> posicionesY[0] = posicionesY[0] + 20;
            case "Arriba"-> posicionesY[0] = posicionesY[0] - 20;

        }
    }

    public int[] getPosicionesX() {
        return posicionesX;
    }

    public int[] getPosicionesY() {
        return posicionesY;
    }
    public int getCabezaY() {
        return posicionesY[0];
    }
    public int getCabezaX() {
        return posicionesX[0];
    }
    public int getLongitud() {
        return longitud;
    }
    public boolean colisionConCuerpo() {
        for (int i = 1; i < longitud; i++) {
            if (posicionesX[0] == posicionesX[i] && posicionesY[0] == posicionesY[i]) {
                return true;
            }
        }
        return false;
    }
}
