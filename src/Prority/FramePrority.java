/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Priority;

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
public class FramePrority extends JLabel {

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

        //cálculo de las medias de tiempo de espera y retorno
        //creación del diagrama de Gantt
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(2, 1));
        JLabel titulo = new JLabel("Diagrama de Gantt", JLabel.CENTER);
        panel.add(titulo);
        JLabel etiquetas = new JLabel("", JLabel.CENTER);
        String[] etiquetas_procesos = new String[num_procesos];
        for (int i = 0; i < num_procesos; i++) {
            etiquetas_procesos[i] = "P" + (i + 1);
        }
        for (int i = 0; i < num_procesos; i++) {
            etiquetas.setText(etiquetas.getText() + "|     ");
            etiquetas.setText(etiquetas.getText() + etiquetas_procesos[i] + "     ");
        }
        etiquetas.setText(etiquetas.getText() + "|");
        panel.add(etiquetas);
        int[][] proceso_tiempo = new int[num_procesos][2];
        for (int i = 0; i < num_procesos; i++) {
            proceso_tiempo[i][0] = tiempo_llegada[i];
            proceso_tiempo[i][1] = tiempo_finalizacion[i];
        }
        Arrays.sort(proceso_tiempo, new Comparator<int[]>() {
            public int compare(final int[] entrada1, final int[] entrada2) {
                final int tiempo_inicio1 = entrada1[0];
                final int tiempo_inicio2 = entrada2[0];
                return Integer.compare(tiempo_inicio1, tiempo_inicio2);
            }
        });
        for (int i = 0; i < num_procesos; i++) {
            int inicio = proceso_tiempo[i][0];
            int fin = proceso_tiempo[i][1];
            panel.add(new JLabel("|     " + "P" + (i + 1) + "     "));
            for (int j = inicio; j < fin; j++) {
                panel.add(new JLabel("  ", JLabel.CENTER));
            }
            panel.add(new JLabel("|"));
        }

        //mostrar resultados y diagrama de Gantt
        JOptionPane.showMessageDialog(null, "El tiempo promedio de espera es: " + MediaA
                + "\nEl tiempo promedio de retorno es: " + MediaF, "Resultados",
                JOptionPane.INFORMATION_MESSAGE);
        JFrame f = new JFrame();
        f.add(panel);
        f.pack();
        f.setVisible(true);
    }
 //obtener el índice del proceso que debe ejecutarse en el tiempo actual
    private int obtenerProceso(int tiempo_actual, ArrayList<Priority> Priority){
        int indice_proceso = -1;
        int prioridad = -1;
        for(int i=0; i<Priority.size(); i++){
            Priority proceso = Priority.get(i);
            if(!proceso.isTerminado() && proceso.getH_Ll() <= tiempo_actual){
                if(proceso.getPrioridad() > prioridad){
                    indice_proceso = i;
                    prioridad = proceso.getPrioridad();
                }
            }
        }
        return indice_proceso;
    }


}
