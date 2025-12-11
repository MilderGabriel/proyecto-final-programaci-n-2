package Modelo;

import java.awt.*;
import java.util.Timer;
import java.util.TimerTask;

public class ManzanaDorada extends Comida{
    private Timer timerAparicion;
    private Timer timerDesaparicion;
    private static final int DESAPARICION = 3000;
    private static final int PROBABILIDAD = 70;
    private int tiempoRestante;

    public  ManzanaDorada() {
        super(new Color(255,215,0), 500);
        this.activa = false;
        this.tiempoRestante = 10;
    }

    @Override
    public void iniciarComportamiento() {
        timerAparicion = new Timer();
        timerAparicion.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                if(!activa) {
                    tiempoRestante--;
                    if (tiempoRestante <= 0) {
                        intentarAparicion();
                        tiempoRestante = 10;
                    }
                }
            }
        }, 1000, 1000);
    }


    @Override
    public void detenerComportamiento() {
        if (timerAparicion != null) {
            timerAparicion.cancel();
            timerAparicion = null;
        }
        if (timerDesaparicion != null) {
            timerDesaparicion.cancel();
            timerDesaparicion = null;
        }
    }

    public void intentarAparicion() {
        if(!activa){
            int probabilidad = random.nextInt(100);
            if(probabilidad < PROBABILIDAD){
                generarPosicion();
                activa = true;
                timerDesaparicion = new Timer();
                timerDesaparicion.schedule(new TimerTask() {
                    @Override
                    public void run() {
                        activa = false;
                        tiempoRestante = 10;
                    }
                }, DESAPARICION);
            }
            else {
                tiempoRestante = 10;
            }
        }
    }
    public int getTiempoRestante() {
        return tiempoRestante;
    }
}
