package Modelo;

public class Juego {
    private Serpiente serpiente;
    private GestorComidas gestorComidas;
    private Decoracion decoracion;
    private int puntuacion;
    private boolean juego_activo;

    public Juego(){
        serpiente = new Serpiente();
        gestorComidas = new GestorComidas();
        decoracion = new Decoracion(10);
        puntuacion = 0;
        juego_activo = true;
    }

    public void actualizar(){
        if(!juego_activo)return;
        serpiente.mover();
        comer();
        chocar();
    }

    private void comer(){
        Comida comidaDevorada = gestorComidas.verificarColision(serpiente.getCabezaX(), serpiente.getCabezaY());
        if(comidaDevorada != null) {
            int puntosGanados = comidaDevorada.getPuntos();
            puntuacion += puntosGanados;
            if(puntuacion < 0){
                juego_activo = false;
            }
            if (puntosGanados > 0) {
                serpiente.crecer();
            }
            gestorComidas.procesarComida(comidaDevorada);
        }
    }
    private void chocar(){
        if(serpiente.getCabezaX() < 0 ||
                serpiente.getCabezaY() < 0 ||
                serpiente.getCabezaX() >= 580 ||
                serpiente.getCabezaY() >= 760){
            juego_activo = false;
            detenerJuego();
        }
        if(serpiente.colisionConCuerpo()){
            juego_activo = false;
            detenerJuego();
        }
    }

    public void detenerJuego(){
        gestorComidas.detenerTodos();
    }

    public Serpiente getSerpiente() {
        return serpiente;
    }

    public GestorComidas getGestorComidas() {
        return gestorComidas;
    }

    public Decoracion getDecoracion() {
        return decoracion;
    }

    public int getPuntuacion() {
        return puntuacion;
    }

    public boolean isJuegoActivo() {
        return juego_activo;
    }

    public void cambiarSerpiente(String direccion){
        serpiente.cambiarDireccion(direccion);
    }

    public int getTiempoManzanaDorada() {
        return gestorComidas.getTiempoManzanaDorada();
    }
}
