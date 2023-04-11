/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FCFS;

/**
 *
 * @author lenovo
 */
public class Nodo {
    
    private int NumP;//numero de proceso
    private int H_Ll;//arrival time
    private int T_S;//service time
    
    private int T_F;//tiempo fzn
    private int T_R;//tiempo de retorno
    private float T_NR;//tiempo nr

    public Nodo(int H_Ll, int T_S) {
        this.H_Ll = H_Ll;
        this.T_S = T_S;
    }

    public void setNumP(int NumP) {
        this.NumP = NumP;
    }

    public void setT_F(int T_F) {
        this.T_F = T_F;
    }

    public void setT_R(int T_R) {
        this.T_R = T_R;
    }

    public void setT_NR(float T_NR) {
        this.T_NR = T_NR;
    }

    public int getNumP() {
        return NumP;
    }

    public int getT_F() {
        return T_F;
    }

    public int getT_R() {
        return T_R;
    }

    public float getT_NR() {
        return T_NR;
    }

    public int getH_Ll() {
        return H_Ll;
    }

    public int getT_S() {
        return T_S;
    }
    
    
}
