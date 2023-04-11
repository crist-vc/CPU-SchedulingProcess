/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package RR;

import java.awt.Color;
import java.awt.Graphics;
import java.util.ArrayList;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class DiagramaDeGantt extends JPanel {

    private ArrayList<procesoRR> listaProcesos;
    private int tiempoTotal;
    private int anchoVentana = 80;
    private int altoVentana = 70;
    private Color[] colores = {Color.RED, Color.BLUE, Color.GREEN, Color.YELLOW, Color.MAGENTA, Color.ORANGE};
    private int indiceColor = 0;

    public DiagramaDeGantt(ArrayList<procesoRR> listaProcesos) {
        this.listaProcesos = listaProcesos;
        tiempoTotal = calcularTiempoTotal();
    }

    private int calcularTiempoTotal() {
        int tiempoTotal = 0;
        for (procesoRR proceso : listaProcesos) {
            tiempoTotal += proceso.getB_T();
        }
        return tiempoTotal;
    }

    public void dibujarDiagrama() {
        JFrame frame = new JFrame("Diagrama de Gantt");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(anchoVentana, altoVentana);
        frame.add(this);
        frame.setVisible(true);
    }

    @Override
    public void paint(Graphics g) {
        super.paint(g);

        int x = 0;
        int y = 50;
        int anchoCelda = anchoVentana / tiempoTotal;
        int alturaCelda = altoVentana - 100;

        for (procesoRR proceso : listaProcesos) {
            Color color = colores[indiceColor % colores.length];
            indiceColor++;

            g.setColor(color);
            g.fillRect(x, y, proceso.getB_T() * anchoCelda, alturaCelda);

            g.setColor(Color.BLACK);
            g.drawString("P" + proceso.getNameP(), x + 5, y + alturaCelda / 2);

            x += proceso.getB_T() * anchoCelda;
        }
    }
}
