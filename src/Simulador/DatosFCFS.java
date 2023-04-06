package Simulador;

public class DatosFCFS {
    private int Process;
    private int Arribe;
    private int Burst;

    public DatosFCFS(int Process, int Arribe, int Burst) {
        this.Process = Process;
        this.Arribe = Arribe;
        this.Burst = Burst;
    }

    public int getProcess() {
        return Process;
    }

    public void setProcess(int Process) {
        this.Process = Process;
    }

    public int getArribe() {
        return Arribe;
    }

    public void setArribe(int Arribe) {
        this.Arribe = Arribe;
    }

    public int getBurst() {
        return Burst;
    }

    public void setBurst(int Burst) {
        this.Burst = Burst;
    }
    
    
}
