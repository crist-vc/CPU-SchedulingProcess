package RR;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author lenoo
 */
public class procesoRR {
    
    private char nameP;//process numbers
    private int A_T;//arrival time
    private int B_T;//burst time
    
    private int R_T;//remaining time
    private int RR_T;//turnaround time
    private int W_T;//waiting time
    
    public procesoRR(char nameP, int A_T, int B_T){
        this.nameP = nameP;
        this.A_T = A_T;
        this.B_T = B_T;
        this.R_T = B_T;
        this.RR_T = 0;
        this.W_T = 0;
    }
     

    public int getA_T() {
        return A_T;
    }

    public int getB_T() {
        return B_T;
    }

    public int getR_T() {
        return R_T;
    }

    public void setR_T(int R_T) {
        this.R_T = R_T;
    }

    public int getRR_T() {
        return RR_T;
    }

    public void setRR_T(int RR_T) {
        this.RR_T = RR_T;
    }

    public int getW_T() {
        return W_T;
    }

    public void setW_T(int W_T) {
        this.W_T = W_T;
    }

    public char getNameP() {
        return nameP;
    }

    public void setNameP(char nameP) {
        this.nameP = nameP;
    }
}
