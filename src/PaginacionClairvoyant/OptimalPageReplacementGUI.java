/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package PaginacionClairvoyant;


/**
 *
 * @author MASTER
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Arrays;

public class OptimalPageReplacementGUI extends JFrame implements ActionListener {
    private JTextField frameSizeField;
    private JTextField chainSizeField;
    private JTextField referenceStringField;
    private JTextArea outputArea;

    public OptimalPageReplacementGUI() {
        setTitle("Optimal Page Replacement");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel inputPanel = new JPanel(new GridLayout(4, 2));
        inputPanel.add(new JLabel("Número de marcos:"));
        frameSizeField = new JTextField();
        inputPanel.add(frameSizeField);
        inputPanel.add(new JLabel("Tamaño de la cadena:"));
        chainSizeField = new JTextField();
        inputPanel.add(chainSizeField);
        inputPanel.add(new JLabel("Cadena de referencia separada por comas:"));
        referenceStringField = new JTextField();
        inputPanel.add(referenceStringField);
        JButton runButton = new JButton("Calcular");
        runButton.addActionListener(this);
        inputPanel.add(runButton);

        outputArea = new JTextArea();
        outputArea.setEditable(false);

        add(inputPanel, BorderLayout.NORTH);
        add(new JScrollPane(outputArea), BorderLayout.CENTER);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getActionCommand().equals("Calcular")) {
            int frameSize = Integer.parseInt(frameSizeField.getText());
            int chainSize = Integer.parseInt(chainSizeField.getText());
            String referenceString = referenceStringField.getText();

            String[] referenceArray = referenceString.split(",");

            if (frameSize >= chainSize) {
                outputArea.setText("El tamaño del frame debe ser menor al tamaño de la cadena.");
                return;
            }

            String[] frames = new String[frameSize];
            int faults = 0;

            for (int i = 0; i < frameSize; i++) {
                frames[i] = "";
            }

            StringBuilder outputBuilder = new StringBuilder();

            for (int i = 0; i < chainSize; i++) {
                String reference = referenceArray[i];

                if (!isPagePresent(frames, reference)) {
                    faults++;
                    int victim = findOptimalVictim(frames, referenceArray, i);
                    frames[victim] = reference;
                }

                outputBuilder.append(Arrays.toString(frames)).append("\n");
            }

            outputBuilder.append("Número de fallos de página: ").append(faults);
            outputArea.setText(outputBuilder.toString());
        }
    }

    private boolean isPagePresent(String[] frames, String reference) {
        for (String frame : frames) {
            if (frame.equals(reference)) {
                return true;
            }
        }
        return false;
    }

    private int findOptimalVictim(String[] frames, String[] referenceArray, int currentIndex) {
        int victim = -1;
        int farthestIndex = currentIndex;

        for (int i = 0; i < frames.length; i++) {
            String frame = frames[i];
            boolean found = false;

            for (int j = currentIndex + 1; j < referenceArray.length; j++) {
                if (referenceArray[j].equals(frame)) {
                    found = true;
                    if (j > farthestIndex) {
                        farthestIndex = j;
                        victim = i;
                    }
                    break;
                }
            }

            if (!found) {
                return i;
            }
        }

        if (victim == -1) {
            return 0;
        }

        return victim;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            OptimalPageReplacementGUI gui = new OptimalPageReplacementGUI();
            gui.setVisible(true);
        });
    }
}
