package Modelo;

import java.awt.*;
import java.util.Timer;
import java.util.TimerTask;

public class ManzanaVerde extends Comida{
    private Timer timer;
    private static final int DURACION_M_VERDE = 5000;

    public  ManzanaVerde() {
        super(new Color(0,255,0),-50);
    }

    @Override
    public void iniciarComportamiento() {
        timer = new Timer();
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                activa = false;
                regenerarDenuevo();
            }
        }, DURACION_M_VERDE);
    }

    @Override
    public void detenerComportamiento() {
        if(timer != null){
            timer.cancel();
            timer = null;
        }
    }

    public void regenerar(){
        detenerComportamiento();
        generarPosicion();
        activa = true;
        iniciarComportamiento();
    }

    private void regenerarDenuevo(){
        Timer timerRegeneracion = new Timer();
        timerRegeneracion.schedule(new TimerTask() {
            @Override
            public void run() {
                regenerar();
            }
        },2000);
    }
}
