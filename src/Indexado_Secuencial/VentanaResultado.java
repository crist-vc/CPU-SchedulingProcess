/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Indexado_Secuencial;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class VentanaResultado extends JFrame {
    private JTable tablaResultados;
    private DefaultTableModel tableModel;

    public VentanaResultado(Object[][] data, String[] columnNames) {
        setTitle("Resultado de búsqueda");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(600, 400);
        setLocationRelativeTo(null);

        tableModel = new DefaultTableModel(data, columnNames);
        tablaResultados = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(tablaResultados);

        getContentPane().add(scrollPane);
    }
}
