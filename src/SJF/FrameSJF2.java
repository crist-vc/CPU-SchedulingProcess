/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package SJF;
import javax.swing.JFrame;
import java.util.ArrayList;
import FCFS.Nodo;
import java.awt.Color;
import FCFS.Nodo;
import java.awt.Graphics;
import java.awt.BorderLayout;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

/**
 *
 * @author lenovo
 */
public class FrameSJF2 extends JFrame{
    private ArrayList<Nodo> list;
    float MediaA;
    float MediaF;
    
    public FrameSJF2(){
        //variables del proceso
        int Hl, Ts, Tqs;
        ArrayList<Nodo> Temp = new ArrayList<>();
        int Ps = Integer.parseInt(JOptionPane.showInputDialog(null, 
                "Ingresa la cantidad de procesos:", "No. Procesos", 
                JOptionPane.QUESTION_MESSAGE));
        int NumPro = Ps;
        for(int ct=Ps+1; Ps != 0; Ps--){
            String mensaje = "Ingresar la hora de llegada del " 
                    + "Proceso No. "+(ct-Ps)+":";
            Hl = Integer.parseInt(JOptionPane.showInputDialog(null,mensaje, 
                    "Hora de llegada del Proceso:",
                    JOptionPane.QUESTION_MESSAGE));
            Ts = Integer.parseInt(JOptionPane.showInputDialog(null,"Y su " 
                    + "tiempo de servicio:","Tiempo Servicio del proceso",
                    JOptionPane.QUESTION_MESSAGE));
            Temp.add(new Nodo(Hl,Ts));
        }
        boolean on = true;
        ArrayList<Nodo> SJF = new ArrayList<>();
        ArrayList<Nodo> Temp2 = new ArrayList<>();
        //procesos con menor hora de llegada
        while(on){
            int mini = 1000000;
            if(!Temp.isEmpty()){
                int cont = 0, pos = 0;
                for(Nodo nodo : Temp){
                    if(nodo.getH_Ll() <= mini){
                        mini = nodo.getH_Ll();
                        pos = cont;
                    }
                    cont++;
                }
                Temp2.add(Temp.remove(pos));
            }
            else{on = false;}
        }
        for(Nodo nodo : Temp2){
            Temp.add(nodo);
        }
        on = true;
        int TSAcum = 0;
        int miniH = 1000000;
        while(on){
            int miniS = 1000000;
            int in = 0, LastS = 0;
            if(!Temp.isEmpty()){
                int cont = 0, pos = 0;
                for(Nodo nodo : Temp){
                    if(nodo.getH_Ll() <= miniH){
                        if(nodo.getT_S() <= miniS){
                            if(miniH == 1000000){
                                miniH = nodo.getH_Ll();
                            }
                            in++;
                            miniS = nodo.getT_S();
                            TSAcum += miniS;
                            if(in != 1){
                                TSAcum-=LastS;
                                in--;
                            }
                            LastS = miniS;
                            pos = cont;
                        }
                    }
                    cont++;
                }
                miniH = TSAcum;
                SJF.add(Temp.remove(pos));
            }
            else{on = false;}
        }
        int num = 1;
        for(Nodo nodo : Temp2){
            nodo.setNumP(num++);
        }
        int TimF = 0;
        float MediaTq = 0, Media = 0, T_nr, Time, Time2;
        for(int cont = 0; cont < SJF.size(); cont++){
            if(cont == 0){
                //Acumulacion de los tiempos de finalizacion
                TimF = SJF.get(0).getH_Ll() + SJF.get(cont).getT_S();
            }
            else{TimF = TimF + SJF.get(cont).getT_S();}
            SJF.get(cont).setT_F(TimF);
            SJF.get(cont).setT_R(TimF - SJF.get(cont).getH_Ll());
            T_nr = (float) SJF.get(cont).getT_R();
            SJF.get(cont).setT_NR(T_nr/SJF.get(cont).getT_S());
            Time = (float) SJF.get(cont).getT_R();
            MediaTq = MediaTq + Time;
            Time2 = (float) SJF.get(cont).getT_NR();
            Media = Media + Time2;
        }
        MediaA = MediaTq/NumPro;
        MediaF = Media/NumPro;
        list = SJF;
        
        setTitle("Algoritmos de Planificacion: SJF " + "Shortest-Job Firs");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 800, 600);
        
        int Ncol = NumPro+1;
        
        Object datos[][] = new Object[5][Ncol];
        //Matriz para los datos de los procesos
        for (int fil = 0; fil < 5; fil++) {
            switch (fil) {
                case 0:
                    datos[fil][0] = "Hora de Llegada: ";
                    break;
                case 1:
                    datos[fil][0] = "Tiempo de Espera: ";
                    break;
                case 2:
                    datos[fil][0] = "Tiempo Fzn: ";
                    break;
                case 3:
                    datos[fil][0] = "Tiempo de Retorno: ";
                    break;
                case 4:
                    datos[fil][0] = "Tiempo NR: ";
                    break;
            }
            int con = 0;
            for (int col = 1; col < Ncol; col++, con++) {
                switch (fil) {
                    case 0:
                        datos[fil][col] = Temp2.get(con).getH_Ll();
                        break;
                    case 1:
                        datos[fil][col] = Temp2.get(con).getT_S();
                        break;
                    case 2:
                        datos[fil][col] = Temp2.get(con).getT_F();
                        break;
                    case 3:
                        datos[fil][col] = Temp2.get(con).getT_R();
                        break;
                    case 4:
                        datos[fil][col] = Temp2.get(con).getT_NR();
                        break;
                }
            }
        }
        int in = 0;
        Object columnas[] = new Object[Ncol];
        for (int i = 0; i < Ncol; i++) {
            if (i == 0){columnas[i] = "Numero de Procesos: ";}
            else{
                columnas[i] = Temp2.get(in).getNumP();
                in++;
            }
        }
        
        JTable tbl = new JTable(datos, columnas);
        JScrollPane panel = new JScrollPane(tbl);
        getContentPane().add(panel, BorderLayout.CENTER);
        setVisible(true);
    }
    public void paint(Graphics g){
        super.paint(g);
        
        int sizelist = list.size();
        int size = list.get(sizelist - 1).getT_F();
        
        g.setColor(Color.BLACK);
        g.drawString("Media Tq:", 550, 160);
        String Tq = Float.toString(MediaA);
        g.drawString(Tq, 640, 160);
        
        g.drawString("Media Tq / Ts:", 550, 190);
        String Tqs = Float.toString(MediaF);
        g.drawString(Tq, 640, 190);

        //Dibujar Tabla
        g.drawString("SJF / Procesos:", 100, 200);
        int total = size * 22;
        g.drawLine(50, 249, (total + 50), 249);
        sizelist *= 22;
        g.drawLine(50, 250, 50, (sizelist + 250));
        
        //dibujar numeros de cuantum
        int lim = 21;
        for (int ps = 0; total > 0; total -= 22, ps++) {
            String proc = Integer.toString(ps);
            if(ps == 0) g.drawString(proc, 50, 248);
            else{
                g.drawString(proc, (lim + 50), 248);
                lim += 22;
            }
        }
        lim = 22;
        for (int ps = 1; sizelist > 0; sizelist -= 22, ps++) {
            String proc = Integer.toString(ps);
            if(ps == 1) g.drawString(proc, 41, 271);
            else{
                g.drawString(proc, 41, (lim + 271));
                lim += 22;
            }
        }
        
        int posY = 250, tfin = 0;
        int iniq, inip;
        
        for(Nodo nodo : list){
            if(nodo.getNumP() == 1){
                iniq = nodo.getH_Ll() * 22;
                inip = 0;
                tfin = nodo.getT_F();
            }
            else{
                iniq = tfin * 22;
                inip = (nodo.getNumP()-1) * 22;
                tfin = nodo.getT_F();
            }
            int TimS = nodo.getT_S();
            
            int R = (int) (Math.random()*256);
            int G = (int) (Math.random()*256);
            int B = (int) (Math.random()*256);
            
            Color randomColor = new Color(R, G, B);
            int posX = 50;
            g.setColor(randomColor);
            for(; TimS > 0;TimS--){
                detenerElTiempo();
                g.fillRect((posX+iniq), (posY+inip), 20, 20);
                posX += 22;
            }
        }
        
    }
    
    public static void detenerElTiempo(){
        try{
            Thread.sleep(500);
        }catch(InterruptedException e){
            
        }
    }
}
