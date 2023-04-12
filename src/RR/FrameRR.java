/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package RR;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import java.util.*;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author lenoo
 */
public class FrameRR extends JFrame {

    public ArrayList<procesoRR> RR = new ArrayList();
    private List<Character> letrasDisponibles;
    int totalRR_T = 0;
    int totalW_T = 0;
    int totalB_T = 0;
    int A_T, B_T, Ps, quantum, numPro;

    public FrameRR() {
        JTable tabla;
        DefaultTableModel modelo;
        ArrayList<procesoRR> listaProcesos = new ArrayList<>();
        letrasDisponibles = new ArrayList<>();
        for (char letra = 'A'; letra <= 'Z'; letra++) {
            letrasDisponibles.add(letra);
        }
        numPro = Integer.parseInt(JOptionPane.showInputDialog(null,
                "Ingresa la cantidad de procesos:", "No. Procesos",
                JOptionPane.QUESTION_MESSAGE));
        quantum = Integer.parseInt(JOptionPane.showInputDialog(null,
                "Ingresa el tamaño del quantum:", "Tamaño Quantum",
                JOptionPane.QUESTION_MESSAGE));
        Ps = numPro;
        for (int i = 0; i < Ps; i++) {
            int j = i + 1;
            A_T = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingresa la hora de llegada del "
                    + "Proceso No. " + j + ":",
                    "Hora de llegada del Proceso:",
                    JOptionPane.QUESTION_MESSAGE));
            B_T = Integer.parseInt(JOptionPane.showInputDialog(null, "Y su burst time:",
                    "Burst time", JOptionPane.QUESTION_MESSAGE));
            listaProcesos.add(new procesoRR(obtenerLetraDisponible(), A_T, B_T));
        }
        for (procesoRR elemento : listaProcesos) {
            totalB_T += elemento.getB_T();
        }

        ArrayList<procesoRR> resultados = listaProcesos;
        RR = listaProcesos;

        // Ordenar la lista de procesos por tiempo de llegada
        Collections.sort(resultados, new Comparator<procesoRR>() {
            public int compare(procesoRR p1, procesoRR p2) {
                return Integer.compare(p1.getA_T(), p2.getA_T());
            }
        });

        int tiempoActual = 0;
        Queue<procesoRR> colaProcesos = new LinkedList<>();
        int numProcesos = resultados.size();
        int i = 0;

        while (!colaProcesos.isEmpty() || i < numProcesos) {
            // Agregar a la cola los procesos que llegan en este momento
            while (i < numProcesos && resultados.get(i).getA_T() <= tiempoActual) {
                colaProcesos.add(resultados.get(i));
                i++;
            }
            // Si la cola está vacía, avanzar el tiempo
            if (colaProcesos.isEmpty()) {
                tiempoActual = resultados.get(i).getA_T();
            } else {
                procesoRR procesoActual = colaProcesos.poll();
                // Ejecutar el proceso durante el quantum
                if (procesoActual.getR_T() > quantum) {
                    procesoActual.setR_T(procesoActual.getR_T() - quantum);
                    colaProcesos.add(procesoActual);
                    tiempoActual += quantum;
                } else {
                    tiempoActual += procesoActual.getR_T();
                    procesoActual.setR_T(0);
                    procesoActual.setRR_T(tiempoActual - procesoActual.getA_T());
                    procesoActual.setW_T(procesoActual.getRR_T() - procesoActual.getB_T());
                }
            }
        }

        modelo = new DefaultTableModel();
        tabla = new JTable(modelo);

        modelo.addColumn("Proceso");
        modelo.addColumn("Tiempo llegada");
        modelo.addColumn("Burst time");
        modelo.addColumn("Quantum");
        modelo.addColumn("Waiting time");

        // Llenar la tabla con los resultados de la lista de procesos
        for (procesoRR proceso : resultados) {
            Object[] fila = new Object[5];
            fila[0] = proceso.getNameP();
            fila[1] = proceso.getA_T();
            fila[2] = proceso.getB_T();
            fila[3] = quantum;
            fila[4] = proceso.getW_T();
            modelo.addRow(fila);
        }

        // Agregar la tabla a un JScrollPane y añadirlo al frame
        //JScrollPane scrollPane = new JScrollPane(tabla);
        //add(scrollPane);
        //setVisible(true);
        tabla.setBounds(1, 1, 800, 150);
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS)); // colocar elementos de forma vertical
        //ganttEstatico
        /*BufferedImage staticGanttImage = createStaticGanttImage(resultados, totalB_T);
        JLabel staticGanttLabel = new JLabel();
        staticGanttLabel.setIcon(new javax.swing.ImageIcon(staticGanttImage));
        staticGanttLabel.setBounds(GANTT_X_OFFSET, GANTT_Y_OFFSET, staticGanttImage.getWidth(), staticGanttImage.getHeight());

        // Crear diagrama de Gantt dinámico
        BufferedImage dynamicGanttImage = createDynamicGanttImage(listaProcesos, resultados, totalB_T);
        JLabel ganttLabel = new JLabel();
        ganttLabel.setIcon(new javax.swing.ImageIcon(dynamicGanttImage));
        ganttLabel.setBounds(GANTT_X_OFFSET, GANTT_Y_OFFSET, dynamicGanttImage.getWidth(), dynamicGanttImage.getHeight());
        // Agregar la tabla al panel*/
        panel.add(new JScrollPane(tabla));
        // Agregar el diagrama de Gantt al panel
        //panel.add(staticGanttLabel);
        //panel.add(ganttLabel);
        // Agregar el panel al contenedor principal
        //getContentPane().add(panel, BorderLayout.CENTER);
        // Mostrar la ventana
        add(panel);
        setTitle("Algoritmo de Planificacion: RR " + "Round Robin");
        //setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 800, 700);
        setLocationRelativeTo(null);
        setVisible(true);
        pack();
    }

    public Character obtenerLetraDisponible() {
        if (letrasDisponibles.isEmpty()) {
            return null;
        }
        Character letra = letrasDisponibles.get(0);
        letrasDisponibles.remove(0);
        return letra;
    }

    /*public void paint(Graphics g) {
        super.paint(g);

        int totalSize = totalB_T;
        int maxInterval = (totalSize / quantum) + 1;

        g.setColor(Color.BLACK);
        g.drawString("Diagrama de Gantt", 80, 250);

        // dibujar tabla
        int separa = quantum;
        g.drawString("Proceso", 80, 270);
        for (int i = 1; i <= maxInterval; i++) {
            g.drawString("Q" + separa, 80 + (i - 1) * quantum * 10, 280);
            g.drawLine(50 + (i - 1) * quantum * 10, 90, 50 + (i - 1) * quantum * 10, 300);
            separa += separa;
        }

        int y = 100;
        for (procesoRR nodo : RR) {
            int burstTime = nodo.getB_T();
            int x = 50;
            g.drawString("P" + nodo.getNameP(), x, y - 20);
            for (int i = 1; i <= maxInterval && burstTime > 0; i++) {
                int width = Math.min(burstTime, quantum);
                burstTime -= width;
                Color color = getRandomColor();
                g.setColor(color);
                g.fillRect(x, y, width * 10, 20);
                x += width * 10;
            }
            y += 40;
        }
    }

    private Color getRandomColor() {
        int R = (int) (Math.random() * 256);
        int G = (int) (Math.random() * 256);
        int B = (int) (Math.random() * 256);
        return new Color(R, G, B);
    }*/

   /* public static BufferedImage createStaticGanttImage(ArrayList<procesoRR> resultados, int tiempoTotal) {
        int height = 100;
        int width = 800;
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        Graphics2D g2d = image.createGraphics();

        // Pintar fondo blanco
        g2d.setColor(Color.WHITE);
        g2d.fillRect(0, 0, width, height);

        // Pintar barras
        int separacion = width / resultados.size();
        int x = 0;
        Random random = new Random();
        for (procesoRR r : resultados) {
            int y = r.getA_T();
            int w = 750 / resultados.size();
            int h = 140;
            g2d.setColor(new Color(random.nextInt(256), random.nextInt(256), random.nextInt(256)));
            g2d.fillRect(x, y, w, h);

            // Escribir nombre del proceso
            String s = String.valueOf(r.getNameP());
            g2d.setColor(Color.BLACK);
            g2d.drawString(s, x, y + 10);
            x += separacion;
        }
        // Dibujar el eje horizontal
        g2d.drawLine(0, 20, width - 1, 20);
        g2d.drawLine(0, 50, width - 1, 50);
        g2d.drawString("0", 0, 15);
        g2d.drawString(Integer.toString(tiempoTotal), width - 20, 15);

        // Dibujar líneas del tiempo
        g2d.setColor(Color.BLACK);
        for (int i2 = 0; i2 <= width; i2 += separacion) {
            g2d.drawLine(i2, 0, i2, separacion);
        }

        g2d.dispose();
        return image;
    }

    private static BufferedImage createDynamicGanttImage(ArrayList<procesoRR> listaProcesos, ArrayList<procesoRR> resultados, int tiempoTotal) {
        int ancho = 800;
        int alto = 100;
        BufferedImage image = new BufferedImage(ancho, alto, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = image.createGraphics();

        // Obtener los tiempos de inicio y fin de cada proceso
        HashMap<Character, Integer> inicioProcesos = new HashMap<>();
        HashMap<Character, Integer> finProcesos = new HashMap<>();
        for (procesoRR r : resultados) {
            char idProceso = r.getNameP();
            if (!inicioProcesos.containsKey(idProceso)) {
                inicioProcesos.put(idProceso, r.getA_T());
            }
            finProcesos.put(idProceso, tiempoTotal);
        }

        // Dibujar el eje horizontal
        g.drawLine(0, 20, ancho - 1, 20);
        g.drawLine(0, 50, ancho - 1, 50);
        g.drawString("0", 0, 15);
        g.drawString(Integer.toString(tiempoTotal), ancho - 20, 15);

        // Dibujar los bloques de tiempo para cada proceso
        int separacion = ancho / resultados.size();
        int x = 0;
        int y = 20;
        Random random = new Random();
        for (procesoRR p : listaProcesos) {
            char idProceso = p.getNameP();
            int tiempoInicio = inicioProcesos.get(idProceso);
            int tiempoFin = finProcesos.get(idProceso);
            int tiempoEjecucion = tiempoFin - tiempoInicio;
            Color color = new Color(random.nextInt(256), random.nextInt(256), random.nextInt(256));
            g.setColor(color);
            g.fillRect(x, y, tiempoEjecucion, 50);
            g.setColor(Color.BLACK);
            g.drawRect(x, y, tiempoEjecucion, 30);
            String s = String.valueOf(p.getNameP());
            g.drawString(s, x, y + 20);
            x += separacion;
        }

        // Dibujar las líneas verticales para marcar los tiempos de cada proceso
        for (procesoRR r : resultados) {
            char idProceso = r.getNameP();
            int tiempoInicio = inicioProcesos.get(idProceso);
            int tiempoFin = finProcesos.get(idProceso);
            int xInicio = x + tiempoInicio;
            int xFin = x + tiempoFin;
            int yInicio = 20;
            int yFin = 50;
            g.drawLine(xInicio, yInicio, xInicio, yFin);
            g.drawLine(xFin, yInicio, xFin, yFin);
            g.drawString(Integer.toString(tiempoInicio), xInicio, yFin + 15);
            g.drawString(Integer.toString(tiempoFin), xFin, yFin + 15);
        }

        return image;
    }

    public static BufferedImage createGanttImage(ArrayList<procesoRR> listaProcesos, int quantum, int tiempoEjecucion) {
        // Obtener el número total de bloques del Gantt
        int numBloques = tiempoEjecucion / quantum;
        if (tiempoEjecucion % quantum != 0) {
            numBloques++;
        }

        // Obtener la altura y ancho de la imagen del Gantt
        int altura = 400;
        int ancho = 1200;

        // Crear la imagen del Gantt
        BufferedImage image = new BufferedImage(ancho, altura, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = image.createGraphics();

        // Definir colores aleatorios para cada proceso
        Random rand = new Random();
        Color[] colores = new Color[listaProcesos.size()];
        for (int i = 0; i < colores.length; i++) {
            colores[i] = new Color(rand.nextInt(256), rand.nextInt(256), rand.nextInt(256));
        }

        // Dibujar el Gantt
        g.setColor(Color.WHITE);
        g.fillRect(0, 0, ancho, altura);
        g.setColor(Color.BLACK);
        g.drawRect(0, 0, ancho - 1, altura - 1);
        g.drawString("Diagrama Gantt", 5, 15);
        g.drawString("Quantum: " + quantum, 5, 30);

        int y = 40;
        for (int i = 0; i < listaProcesos.size(); i++) {
            procesoRR proceso = listaProcesos.get(i);
            g.setColor(colores[i]);
            g.drawString("P" + proceso.getNameP(), 5, y + 15);
            int x = 80;
            int blockSize = 30;
            for (int j = 0; j < proceso.getB_T(); j += quantum) {
                int anchoBloque = Math.min(quantum, proceso.getB_T() - j);
                g.fillRect(x, y, anchoBloque * blockSize / quantum, 20);
                g.setColor(Color.BLACK);
                g.drawRect(x, y, anchoBloque * blockSize / quantum, 20);
                x += blockSize;
            }
            y += 30;
        }

        g.dispose();
        return image;
    }*/

    public void paint(Graphics g) {
        super.paint(g);
        // Dibujar tabla
        int y = 50;
        int width = 50, height = 30;
        int tiempoTotal = 0;
        for (procesoRR proceso : RR) {
            tiempoTotal = Math.max(tiempoTotal, proceso.getRR_T() + proceso.getA_T());
            y += height;
        }
        // Dibujar diagrama de Gantt
        y += height * 2;
        int anchoTotal = 780;
        int anchoCelda = anchoTotal / tiempoTotal;
        int x = 10;
        y += 30;
        for (procesoRR proceso : RR) {
            Color colorProceso = new Color((int) (Math.random() * 0x1000000));
            g.setColor(colorProceso);
            int tiempoProceso = proceso.getRR_T();
            int tiempoInicio = proceso.getA_T();
            int tiempoFin = tiempoInicio + tiempoProceso;
            g.fillRect(x + tiempoInicio * anchoCelda, y, tiempoProceso * anchoCelda, height / 2);
            g.setColor(Color.BLACK);
            g.drawString(String.valueOf(proceso.getNameP()), x + tiempoInicio * anchoCelda, y + height / 2);
            for (int i = tiempoInicio; i <= tiempoFin; i++) {
                g.drawLine(x + i * anchoCelda, y, x + i * anchoCelda, y + height / 2);
            }
        }
    }

    public static void main(String[] args) {
        FrameRR ventana = new FrameRR();
        ventana.setVisible(true);
        ventana.setBounds(100, 100, 800, 600);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    }
}
