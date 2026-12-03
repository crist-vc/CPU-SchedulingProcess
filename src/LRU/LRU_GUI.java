/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package LRU;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

public class LRU_GUI {
    private JFrame frame;
    private JTextField framesField;
    private JTextField referenceField;
    private JTextArea outputArea;
    private JButton runButton;

    public static void main(String[] args) {
        LRU_GUI window = new LRU_GUI();
        window.initialize();
    }

    private void runLRU() {
        int frames, pointer = 0, hit = 0, fault = 0, ref_len;
        Boolean isFull = false;
        String buffer[];
        ArrayList<String> stack = new ArrayList<>();
        String reference[];
        String mem_layout[][];

        // Obtenemos los valores de los campos
        frames = Integer.parseInt(framesField.getText());
        reference = referenceField.getText().split(",");
        ref_len = reference.length;

        mem_layout = new String[ref_len][frames];
        buffer = new String[frames];
        for (int j = 0; j < frames; j++) {
            buffer[j] = "-";
        }

        outputArea.setText("");

        for (int i = 0; i < ref_len; i++) {
            if (stack.contains(reference[i])) {
                stack.remove(stack.indexOf(reference[i]));
            }
            stack.add(reference[i]);
            int search = -1;
            for (int j = 0; j < frames; j++) {
                if (buffer[j].equals(reference[i])) {
                    search = j;
                    hit++;
                    break;
                }
            }
            if (search == -1) {
                if (isFull) {
                    int min_loc = ref_len;
                    for (int j = 0; j < frames; j++) {
                        if (stack.contains(buffer[j])) {
                            int temp = stack.indexOf(buffer[j]);
                            if (temp < min_loc) {
                                min_loc = temp;
                                pointer = j;
                            }
                        }
                    }
                }
                buffer[pointer] = reference[i];
                fault++;
                pointer++;
                if (pointer == frames) {
                    pointer = 0;
                    isFull = true;
                }
            }
            for (int j = 0; j < frames; j++) {
                mem_layout[i][j] = buffer[j];
            }
        }

        // Creamos una cadena con la matriz de memoria para mostrarla en la interfaz
        StringBuilder memLayoutStr = new StringBuilder();
        for (int i = 0; i < frames; i++) {
            for (int j = 0; j < ref_len; j++) {
                memLayoutStr.append(String.format("%3s ", mem_layout[j][i]));
            }
            memLayoutStr.append("\n");
        }

        // Mostramos los resultados en la interfaz
        outputArea.append("El número de aciertos: " + hit + "\n");
        outputArea.append("Proporción de aciertos: " + (float) ((float) hit / ref_len) + "\n");
        outputArea.append("El número de fallas: " + fault + "\n");
        outputArea.append("\nDiseño de memoria:\n" + memLayoutStr.toString());
    }

    public void initialize() {
        // Crear la interfaz
        frame = new JFrame();
        frame.setBounds(100, 100, 500, 400);
        frame.setTitle("Akgoritmo de reemplazo de pagina LRU");

        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new GridLayout(3, 2));

        // Campo para ingresar el número de frames
        JLabel framesLabel = new JLabel("NUMERO DE MARCOS");
        framesField = new JTextField();
        inputPanel.add(framesLabel);
        inputPanel.add(framesField);

        // Campo para ingresar la cadena de referencia
        JLabel referenceLabel = new JLabel("Cadena de referencia (separa con coma):");
        referenceField = new JTextField();
        inputPanel.add(referenceLabel);
        inputPanel.add(referenceField);
        // Botón para ejecutar el algoritmo
        runButton = new JButton("Run");
        runButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                runLRU();
            }
        });
        inputPanel.add(new JLabel());
        inputPanel.add(runButton);

        // Área de texto para mostrar los resultados
        outputArea = new JTextArea();
        outputArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(outputArea);

        // Agregar componentes al frame
        Container contentPane = frame.getContentPane();
        contentPane.setLayout(new BorderLayout());
        contentPane.add(inputPanel, BorderLayout.NORTH);
        contentPane.add(scrollPane, BorderLayout.CENTER);

        frame.setVisible(true);
    }
}
