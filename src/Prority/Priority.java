/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Prority;

/**
 *
 * @author gg452
 */
public class Priority {

    private int NumP;

    public int getNumP() {
        return NumP;
    }

    public void setNumP(int NumP) {
        this.NumP = NumP;
    }
    private int H_Ll; //hora de llegada
    private int TiempoServicio; //tiempo de servicio
    private int TiempoEjecucion; //tiempo ya ejecutado
    private boolean Ejecutado; //indica si el proceso ya fue ejecutado completamente
    private boolean Terminado; //indica si el proceso ya terminó
    private int Prioridad; //prioridad del proceso
    private float T_NR;
    private int T_R;

    public int getT_R() {
        return T_R;
    }

    public void setT_R(int T_R) {
        this.T_R = T_R;
    }

    public float getT_NR() {
        return T_NR;
    }

    public void setT_NR(float T_NR) {
        this.T_NR = T_NR;
    }

    //constructor del nodo
    public Priority(int h_ll, int ts) {
        this.H_Ll = h_ll;
        this.TiempoServicio = ts;
        this.TiempoEjecucion = 0;
        this.Ejecutado = false;
        this.Terminado = false;
        this.Prioridad = (int) Math.floor(Math.random() * 10); //asignar randomicamente una prioridad del 0 al 9
    }

    public int getH_Ll() {
        return H_Ll;
    }

    public int getTiempoServicio() {
        return TiempoServicio;
    }

    public int getTiempoEjecucion() {
        return TiempoEjecucion;
    }

    public void setTiempoEjecucion(int tiempoEjecucion) {
        TiempoEjecucion = tiempoEjecucion;
    }

    public boolean isEjecutado() {
        return Ejecutado;
    }

    public void setEjecutado(boolean Ejecutado) {
        this.Ejecutado = Ejecutado;
    }

    public boolean isTerminado() {
        return Terminado;
    }

    public void setTerminado(boolean Terminado) {
        this.Terminado = Terminado;
    }

    public int getPrioridad() {
        return Prioridad;
    }
}
