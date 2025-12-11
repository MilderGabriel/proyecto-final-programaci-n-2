package Controlador;
import Modelo.Juego;
import Vista.JPanelSerpiente;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class ControladorJuego extends KeyAdapter implements ActionListener {
    private Juego juego;
    private JPanelSerpiente panel_serpiente;
    private GameListener gameListener;
    private Timer timer;
    private static final int VELOCIDAD = 100;


    public void setGameListener(GameListener gameListener) {
        this.gameListener = gameListener;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(juego.isJuegoActivo()){
            juego.actualizar();
            actualizarVista();
        } else {
            timer.stop();
            if(gameListener != null) {
            gameListener.onGameOver(juego.getPuntuacion());}
        }
    }

    public ControladorJuego(Juego juego, JPanelSerpiente panel_serpiente) {
        this.juego = juego;
        this.panel_serpiente = panel_serpiente;
        timer = new Timer(VELOCIDAD, this);
    }
    public void iniciar(){
        timer.start();
    }

    public void actualizarVista(){
        panel_serpiente.setSerpiente(
                juego.getSerpiente().getPosicionesX(),
                juego.getSerpiente().getPosicionesY(),
                juego.getSerpiente().getLongitud()
        );
        panel_serpiente.setComidas(
                juego.getGestorComidas().obtenerComidasActivas()
        );
        panel_serpiente.setDecoracion(
                juego.getDecoracion().getPosicionX(),
                juego.getDecoracion().getPosicionY(),
                juego.getDecoracion().getTipoDecoracion(),
                juego.getDecoracion().getCantidad()
        );
        panel_serpiente.setPuntaje(juego.getPuntuacion());
        panel_serpiente.setTiempoManzanaDorada(juego.getTiempoManzanaDorada());
    }
    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();
        switch (key) {
            case KeyEvent.VK_UP:
                juego.cambiarSerpiente("Arriba");
                break;
            case KeyEvent.VK_DOWN:
                juego.cambiarSerpiente("Abajo");
                break;
            case KeyEvent.VK_LEFT:
                juego.cambiarSerpiente("Izquierda");
                break;
            case KeyEvent.VK_RIGHT:
                juego.cambiarSerpiente("Derecha");
                break;
        }
    }
    public void detener(){
        timer.stop();
    }
    public void reiniciarJuego(){
        this.juego = new Juego();
    }
}
