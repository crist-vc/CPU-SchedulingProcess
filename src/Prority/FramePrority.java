/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Prority;

import Prority.Priority;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;

/**
 *
 * @author gg452
 */
public class FramePrority extends JFrame {

    private ArrayList<Priority> list;
    float MediaA;
    float MediaF;

    public FramePrority() {
        //variables del proceso
        int Hl, Ts, Pr;
        ArrayList<Priority> Temp;
        Temp = new ArrayList<>();
        int Ps = Integer.parseInt(JOptionPane.showInputDialog(null,
                "Ingresa la cantidad de procesos:", "No. Procesos",
                JOptionPane.QUESTION_MESSAGE));
        int NumPro = Ps;
        for (int ct = Ps + 1; Ps != 0; Ps--) {
            String mensaje = "Ingresar la hora de llegada del "
                    + "Proceso No. " + (ct - Ps) + ":";
            Hl = Integer.parseInt(JOptionPane.showInputDialog(null, mensaje,
                    "Hora de llegada del Proceso:",
                    JOptionPane.QUESTION_MESSAGE));
            Ts = Integer.parseInt(JOptionPane.showInputDialog(
                    null, "Tiempo de servicio:", "Tiempo Servicio del proceso",
                    JOptionPane.QUESTION_MESSAGE));
            Pr = Integer.parseInt(JOptionPane.showInputDialog(null, "Y su "
                    + "Prioridad:", "Prioridad ",
                    JOptionPane.QUESTION_MESSAGE));
            Temp.add(new Priority(Hl, Ts));
        }
        boolean on = true;
        ArrayList<Priority> Priority = new ArrayList<>();
        while (on) {
            int mini = 1000000;
            if (!Temp.isEmpty()) {
                int cont = 0, pos = 0;
                for (Priority nodo : Temp) {
                    if (nodo.getH_Ll() <= mini) {
                        mini = nodo.getH_Ll();
                        pos = cont++;
                    } else {
                        cont++;
                    }
                }
                Priority.add(Temp.remove(pos));
            } else {
                on = false;
            }
        }
        //algoritmo de prioridad
        list = Priority;
        int tiempo_total = 0;
        int num_procesos = Priority.size();
        int[] tiempo_respuesta = new int[num_procesos];
        int[] tiempo_finalizacion = new int[num_procesos];
        int[] tiempo_espera = new int[num_procesos];
        int[] tiempo_servicio = new int[num_procesos];
        int[] tiempo_llegada = new int[num_procesos];
        int[] tiempo_retorno = new int[num_procesos];

        //cálculo del tiempo total de ejecución
        for (int i = 0; i < num_procesos; i++) {
            tiempo_total += Priority.get(i).getTiempoServicio();
            tiempo_servicio[i] = Priority.get(i).getTiempoServicio();
            tiempo_llegada[i] = Priority.get(i).getH_Ll();
        }
        //cálculo del tiempo de respuesta
        int tiempo_ejecucion = 0;
        for (int i = 0; i < num_procesos; i++) {
            tiempo_respuesta[i] = tiempo_ejecucion - Priority.get(i).getH_Ll();
            if (tiempo_respuesta[i] < 0) {
                tiempo_ejecucion += Math.abs(tiempo_respuesta[i]);
                tiempo_respuesta[i] = 0;
            }
            tiempo_espera[i] = tiempo_respuesta[i];
        }

        //cálculo del tiempo de finalización y retorno
        int tiempo_proceso = 0;
        while (tiempo_proceso < tiempo_total) {
            int indice_proceso = obtenerProceso(tiempo_proceso, Priority);
            if (indice_proceso == -1) { //no hay procesos disponibles en el tiempo actual
                tiempo_proceso += 1;
            } else {
                Priority proceso = Priority.get(indice_proceso);
                proceso.setEjecutado(true);
                int tiempo_restante = proceso.getTiempoServicio() - proceso.getTiempoEjecucion();
                int tiempo_ejecutado = Math.min(tiempo_restante, num_procesos);
                tiempo_proceso += tiempo_ejecutado;
                proceso.setTiempoEjecucion(proceso.getTiempoEjecucion() + tiempo_ejecutado);
                if (proceso.getTiempoServicio() == proceso.getTiempoEjecucion()) {
                    proceso.setTerminado(true);
                    tiempo_finalizacion[indice_proceso] = tiempo_proceso;
                    tiempo_retorno[indice_proceso] = tiempo_finalizacion[indice_proceso] - proceso.getH_Ll();
                }
            }
        }
        int TimF = 0, num = 1;
        float MediaTq = 0, Media = 0, T_nr, Time, Time2;
        for (int cont = 0; cont < Priority.size(); cont++) {
            Priority.get(cont).setNumP(num++);
            if (cont == 0) {
                //Acumulacion de los tiempos de finalizacion
                TimF = Priority.get(0).getH_Ll() + TimF + Priority.get(cont).getTiempoServicio();
            } else {
                TimF = TimF + Priority.get(cont).getTiempoServicio();
            }
            Priority.get(cont).setTiempoEjecucion(TimF);
            Priority.get(cont).setTiempoEjecucion(TimF - Priority.get(cont).getH_Ll());
            T_nr = (float) Priority.get(cont).getPrioridad();
            Priority.get(cont).setT_NR(T_nr / Priority.get(cont).getTiempoServicio());
            Time = (float) Priority.get(cont).getT_R();
            MediaTq = MediaTq + Time;
            Time2 = (float) Priority.get(cont).getT_NR();
            Media = Media + Time2;
        }
        MediaA = MediaTq / NumPro;
        MediaF = Media / NumPro;
        list = Priority;

        setTitle("Algoritmos de Planificacion: Priority " + "Prioridad");
        //setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 800, 600);

        int Ncol = NumPro + 1;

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
                    datos[fil][0] = "Prioridad: ";
                    break;
            }
            int con = 0;
            for (int col = 1; col < Ncol; col++, con++) {
                switch (fil) {
                    case 0:
                        datos[fil][col] = Priority.get(con).getH_Ll();
                        break;
                    case 1:
                        datos[fil][col] = Priority.get(con).getTiempoServicio();
                        break;
                    case 2:
                        datos[fil][col] = Priority.get(con).getTiempoEjecucion();
                        break;
                    case 3:
                        datos[fil][col] = Priority.get(con).getT_R();
                        break;
                    case 4:
                        datos[fil][col] = Priority.get(con).getPrioridad();
                        break;
                }
            }
        }

        int in = 0;
        Object columnas[] = new Object[Ncol];
        for (int i = 0; i < Ncol; i++) {
            if (i == 0) {
                columnas[i] = "Numero de Procesos: ";
            } else {
                columnas[i] = Priority.get(in).getNumP();
                in++;
            }
        }

        JTable tbl = new JTable(datos, columnas);
        JScrollPane panel = new JScrollPane(tbl);
        getContentPane().add(panel, BorderLayout.CENTER);
        setVisible(true);
    }
    //obtener el índice del proceso que debe ejecutarse en el tiempo actual
 @Override
    public void paint(Graphics g){
        super.paint(g);
        
        int sizelist = list.size();
        int size = list.get(sizelist - 1).getTiempoEjecucion();
        
        /*g.setColor(Color.BLACK);
        g.drawString("Media Tq:", 550, 160);
        String Tq = Float.toString(MediaA);
        g.drawString(Tq, 640, 160);
        
        g.drawString("Media Tq / Ts:", 550, 190);
        String Tqs = Float.toString(MediaF);
        g.drawString(Tq, 640, 190);*/

        //Dibujar Tabla
        g.drawString("Priority / Procesos:", 100, 200);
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
        
        for(Priority nodo : list){
            if(nodo.getNumP() == 1){
                iniq = nodo.getH_Ll() * 22;
                inip = 0;
                tfin = nodo.getTiempoEjecucion();
            }
            else{
                iniq = tfin * 22;
                inip = (nodo.getNumP()-1) * 22;
                tfin = nodo.getTiempoEjecucion();
            }
            int TimS = nodo.getTiempoServicio();
            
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
    private int obtenerProceso(int tiempo_actual, ArrayList<Priority> Priority) {
        int indice_proceso = -1;
        int prioridad = -1;
        for (int i = 0; i < Priority.size(); i++) {
            Priority proceso = Priority.get(i);
            if (!proceso.isTerminado() && proceso.getH_Ll() <= tiempo_actual) {
                if (proceso.getPrioridad() > prioridad) {
                    indice_proceso = i;
                    prioridad = proceso.getPrioridad();
                }
            }
        }
        return indice_proceso;
    }

}
