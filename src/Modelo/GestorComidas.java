package Modelo;

import java.util.ArrayList;
import java.util.List;

public class GestorComidas {
    private ArrayList<ManzanaRoja> manzanaRojas;
    private ManzanaVerde manzanaVerde;
    private ManzanaDorada manzanaDorada;

    public  GestorComidas() {
        manzanaRojas = new ArrayList<>();
        for(int i = 0; i < 3; i++){
            manzanaRojas.add(new ManzanaRoja());
        }
        manzanaVerde = new ManzanaVerde();
        manzanaVerde.iniciarComportamiento();
        manzanaDorada = new ManzanaDorada();
        manzanaDorada.iniciarComportamiento();
    }
    public Comida verificarColision(int x, int y){
        for(ManzanaRoja manzana : manzanaRojas){
            if(manzana.verificaPosicion(x,y)){
                return manzana;
            }
        }
        if(manzanaDorada.verificaPosicion(x,y)){
            return manzanaDorada;
        }
        if(manzanaVerde.verificaPosicion(x,y)){
            return manzanaVerde;
        }
        return null;
    }

    public void procesarComida(Comida comida){
        if(comida instanceof ManzanaRoja){
            ((ManzanaRoja) comida).generarPosicion();
        } else if (comida instanceof ManzanaVerde) {
            ((ManzanaVerde) comida).regenerar();
        } else if (comida instanceof ManzanaDorada) {
            comida.setActiva(false);
        }
    }

    public List<Comida> obtenerComidasActivas(){
        List<Comida> comidas = new ArrayList<>();
        comidas.addAll(manzanaRojas);
        if(manzanaVerde.isActiva()){
            comidas.add(manzanaVerde);
        }
        if(manzanaDorada.isActiva()){
            comidas.add(manzanaDorada);
        }
        return comidas;
    }
    public void detenerTodos(){
        manzanaVerde.detenerComportamiento();
        manzanaDorada.detenerComportamiento();
    }
    public int getTiempoManzanaDorada(){
        return manzanaDorada.getTiempoRestante();
    }
}
