package Secuencial;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Secuencial extends JFrame {

    private DefaultTableModel tableModel;
    private JTable table;
    private JTextField idField, nombreField, apellidoField, edadField, calleField, cpField, emailField;
    private JButton agregarButton, modificarButton, eliminarButton;

    public Secuencial() {
        // Configuración del JFrame
        setTitle("Inserción de Datos");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Crear el modelo de la tabla
        tableModel = new DefaultTableModel();
        tableModel.addColumn("ID");
        tableModel.addColumn("Nombre");
        tableModel.addColumn("Apellido");
        tableModel.addColumn("Edad");
        tableModel.addColumn("Calle");
        tableModel.addColumn("CP");
        tableModel.addColumn("Email");

        // Crear el JTable con el modelo
        table = new JTable(tableModel);

        // Crear componentes
        idField = new JTextField(10);
        nombreField = new JTextField(10);
        apellidoField = new JTextField(10);
        edadField = new JTextField(5);
        calleField = new JTextField(15);
        cpField = new JTextField(5);
        emailField = new JTextField(35);
        agregarButton = new JButton("Agregar");
        modificarButton = new JButton("Modificar");
        eliminarButton = new JButton("Eliminar");

        // Crear panel de formulario con GridBagLayout
        JPanel formularioPanel = new JPanel(new GridBagLayout());
        formularioPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Configurar GridBagConstraints para los componentes del formulario
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(5, 5, 5, 5);

        // Agregar componentes al panel de formulario
        formularioPanel.add(new JLabel("ID:"), gbc);
        gbc.gridx++;
        formularioPanel.add(idField, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        formularioPanel.add(new JLabel("Nombre:"), gbc);
        gbc.gridx++;
        formularioPanel.add(nombreField, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        formularioPanel.add(new JLabel("Apellido:"), gbc);
        gbc.gridx++;
        formularioPanel.add(apellidoField, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        formularioPanel.add(new JLabel("Edad:"), gbc);
        gbc.gridx++;
        formularioPanel.add(edadField, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        formularioPanel.add(new JLabel("Calle:"), gbc);
        gbc.gridx++;
        formularioPanel.add(calleField, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        formularioPanel.add(new JLabel("CP:"), gbc);
        gbc.gridx++;
        formularioPanel.add(cpField, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        formularioPanel.add(new JLabel("Email:"), gbc);
        gbc.gridx++;
        formularioPanel.add(emailField, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        gbc.gridwidth = 2;
        formularioPanel.add(agregarButton, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        formularioPanel.add(modificarButton, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        formularioPanel.add(eliminarButton, gbc);

        // Agregar paneles al JFrame
        setLayout(new BorderLayout());
        add(formularioPanel, BorderLayout.WEST);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // Manejador de eventos para el botón "Agregar"
        agregarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                agregarDatos();
            }
        });

        // Manejador de eventos para el botón "Modificar"
        modificarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                modificarDatos();
            }
        });

        // Manejador de eventos para el botón "Eliminar"
        eliminarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                eliminarDatos();
            }
        });

        // Deshabilitar los botones de modificar y eliminar al inicio
        modificarButton.setEnabled(false);
        eliminarButton.setEnabled(false);

        // Manejador de eventos para la selección de una fila en la tabla
        table.getSelectionModel().addListSelectionListener(e -> {
            if (table.getSelectedRow() != -1) {
                // Habilitar los botones de modificar y eliminar cuando se selecciona una fila
                modificarButton.setEnabled(true);
                eliminarButton.setEnabled(true);

                // Obtener los datos de la fila seleccionada y mostrarlos en el formulario
                int selectedRow = table.getSelectedRow();
                idField.setText(table.getValueAt(selectedRow, 0).toString());
                nombreField.setText(table.getValueAt(selectedRow, 1).toString());
                apellidoField.setText(table.getValueAt(selectedRow, 2).toString());
                edadField.setText(table.getValueAt(selectedRow, 3).toString());
                calleField.setText(table.getValueAt(selectedRow, 4).toString());
                cpField.setText(table.getValueAt(selectedRow, 5).toString());
                emailField.setText(table.getValueAt(selectedRow, 6).toString());
            } else {
                // Deshabilitar los botones de modificar y eliminar cuando no hay filas seleccionadas
                modificarButton.setEnabled(false);
                eliminarButton.setEnabled(false);
            }
        });

        // Leer el archivo y cargar los datos en la tabla
        String filePath = "C:\\Users\\gg452\\OneDrive\\Escritorio\\Sistemas Operativos\\Archivos\\Secuencial.txt";

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] rowData = line.split(",");
                tableModel.addRow(rowData);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    private boolean existeID(String id) {
        for (int i = 0; i < tableModel.getRowCount(); i++) {
            String existingID = tableModel.getValueAt(i, 0).toString();
            if (existingID.equals(id)) {
                return true; // La ID ya existe
            }
        }
        return false; // La ID no existe
    }

    // Método para agregar datos a la tabla
    private void agregarDatos() {
        String id = idField.getText();
        String nombre = nombreField.getText();
        String apellido = apellidoField.getText();
        String edad = edadField.getText();
        String calle = calleField.getText();
        String cp = cpField.getText();
        String email = emailField.getText();

        if (existeID(id)) {
            JOptionPane.showMessageDialog(this, "La ID ya existe.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String[] rowData = {id, nombre, apellido, edad, calle, cp, email};
        tableModel.addRow(rowData);

        // Limpiar campos de texto después de agregar los datos
        limpiarCampos();

        // Guardar los datos en el archivo
        guardarDatosEnArchivo();
    }

    // Método para modificar datos en la tabla
    private void modificarDatos() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow != -1) {
            String id = idField.getText();
            String nombre = nombreField.getText();
            String apellido = apellidoField.getText();
            String edad = edadField.getText();
            String calle = calleField.getText();
            String cp = cpField.getText();
            String email = emailField.getText();

            tableModel.setValueAt(id, selectedRow, 0);
            tableModel.setValueAt(nombre, selectedRow, 1);
            tableModel.setValueAt(apellido, selectedRow, 2);
            tableModel.setValueAt(edad, selectedRow, 3);
            tableModel.setValueAt(calle, selectedRow, 4);
            tableModel.setValueAt(cp, selectedRow, 5);
            tableModel.setValueAt(email, selectedRow, 6);

            // Limpiar campos de texto después de modificar los datos
            limpiarCampos();

            // Guardar los datos en el archivo
            guardarDatosEnArchivo();
        }
    }

    // Método para eliminar datos de la tabla en base a la ID
    private void eliminarDatos() {
        String id = idField.getText();

        for (int i = 0; i < tableModel.getRowCount(); i++) {
            String existingID = tableModel.getValueAt(i, 0).toString();
            if (existingID.equals(id)) {
                tableModel.removeRow(i);

                // Limpiar campos de texto después de eliminar los datos
                limpiarCampos();

                // Guardar los datos en el archivo
                guardarDatosEnArchivo();

                return; // Terminar el bucle una vez que se haya encontrado y eliminado la fila
            }
        }

        // Mostrar mensaje si no se encontró la ID
        JOptionPane.showMessageDialog(this, "No se encontró la ID especificada.", "Error", JOptionPane.ERROR_MESSAGE);
    }


    // Método para limpiar los campos de texto
    private void limpiarCampos() {
        idField.setText("");
        nombreField.setText("");
        apellidoField.setText("");
        edadField.setText("");
        calleField.setText("");
        cpField.setText("");
        emailField.setText("");
    }

    // Método para guardar los datos en el archivo
    private void guardarDatosEnArchivo() {
        String filePath = "C:\\Users\\gg452\\OneDrive\\Escritorio\\Sistemas Operativos\\Archivos\\Secuencial.txt";

        try (FileWriter writer = new FileWriter(filePath)) {
            for (int i = 0; i < tableModel.getRowCount(); i++) {
                for (int j = 0; j < tableModel.getColumnCount(); j++) {
                    writer.write(tableModel.getValueAt(i, j).toString());
                    if (j < tableModel.getColumnCount() - 1) {
                        writer.write(",");
                    }
                }
                writer.write("\n");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                Secuencial frame = new Secuencial();
                frame.setVisible(true);
            }
        });
    }
}
