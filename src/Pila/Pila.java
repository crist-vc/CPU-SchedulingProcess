package Pila;

//import SJF.Persona;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.util.Stack;

public class Pila extends JFrame {

    private Stack<Persona> pila;
    private JTextField idField, nombreField, apellidoField, edadField, calleField, cpField, emailField;
    private JButton agregarButton, eliminarButton, modificarButton;
    private JTextArea tablaArea;
    private String archivoRuta = "C:\\Users\\gg452\\OneDrive\\Escritorio\\Sistemas Operativos\\Archivos\\Pila.txt";

    public Pila() {
        pila = new Stack<>();

        // Configuración del JFrame
        setTitle("Tabla de Personas (Pila)");
        setSize(800, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Crear componentes
        idField = new JTextField(10);
        nombreField = new JTextField(10);
        apellidoField = new JTextField(10);
        edadField = new JTextField(5);
        calleField = new JTextField(15);
        cpField = new JTextField(5);
        emailField = new JTextField(20);
        agregarButton = new JButton("Agregar");
        eliminarButton = new JButton("Eliminar");
        modificarButton = new JButton("Modificar");
        tablaArea = new JTextArea();
        tablaArea.setEditable(false);
        tablaArea.setFont(new Font("Monospaced", Font.PLAIN, 12));

        // Crear paneles
        JPanel formularioPanel = new JPanel(new GridLayout(8, 2, 10, 10));
        formularioPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JPanel tablaPanel = new JPanel(new BorderLayout());
        tablaPanel.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));

        // Agregar componentes al panel de formulario
        formularioPanel.add(new JLabel("ID:"));
        formularioPanel.add(idField);
        formularioPanel.add(new JLabel("Nombre:"));
        formularioPanel.add(nombreField);
        formularioPanel.add(new JLabel("Apellido:"));
        formularioPanel.add(apellidoField);
        formularioPanel.add(new JLabel("Edad:"));
        formularioPanel.add(edadField);
        formularioPanel.add(new JLabel("Calle:"));
        formularioPanel.add(calleField);
        formularioPanel.add(new JLabel("CP:"));
        formularioPanel.add(cpField);
        formularioPanel.add(new JLabel("Email:"));
        formularioPanel.add(emailField);
        formularioPanel.add(eliminarButton);
        formularioPanel.add(modificarButton);

        // Agregar componentes al panel de tabla
        JScrollPane scrollPane = new JScrollPane(tablaArea);
        tablaPanel.add(scrollPane, BorderLayout.CENTER);
        tablaPanel.add(agregarButton, BorderLayout.SOUTH);

        // Agregar paneles al JFrame
        setLayout(new GridLayout(1, 2));
        add(formularioPanel);
        add(tablaPanel);

        // Manejador de eventos para el botón "Agregar"
        agregarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                agregarPersona();
            }
        });

        // Manejador de eventos para el botón "Eliminar"
        eliminarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                eliminarPersona();
            }
        });

        // Manejador de eventos para el botón "Modificar"
        modificarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                modificarPersona();
            }
        });

        // Cargar datos desde el archivo al iniciar la aplicación
        cargarDatosDesdeArchivo(archivoRuta);
    }

    private void agregarPersona() {
        int id = Integer.parseInt(idField.getText());
        String nombre = nombreField.getText();
        String apellido = apellidoField.getText();
        int edad = Integer.parseInt(edadField.getText());
        String calle = calleField.getText();
        int cp = Integer.parseInt(cpField.getText());
        String email = emailField.getText();

        // Verificar si el ID ya existe en la pila
        boolean idRepetido = false;
        for (Persona persona : pila) {
            if (persona.getId() == id) {
                idRepetido = true;
                break;
            }
        }

        if (idRepetido) {
            JOptionPane.showMessageDialog(this, "El ID ingresado ya existe. Por favor, ingrese un ID diferente.");
        } else {
            Persona persona = new Persona(id, nombre, apellido, edad, calle, cp, email);
            pila.push(persona);
            tablaArea.append("ID: " + id + "\n");
            tablaArea.append("Nombre: " + nombre + "\n");
            tablaArea.append("Apellido: " + apellido + "\n");
            tablaArea.append("Edad: " + edad + "\n");
            tablaArea.append("Calle: " + calle + "\n");
            tablaArea.append("CP: " + cp + "\n");
            tablaArea.append("Email: " + email + "\n\n");

            guardarDatosEnArchivo(archivoRuta);

            // Limpiar los campos después de agregar una persona
            limpiarFormulario();
        }
    }

    private void eliminarPersona() {
        int id = Integer.parseInt(idField.getText());

        boolean encontrado = false;
        Stack<Persona> tempStack = new Stack<>();

        while (!pila.isEmpty()) {
            Persona persona = pila.pop();
            if (persona.getId() != id) {
                tempStack.push(persona);
            } else {
                encontrado = true;
                JOptionPane.showMessageDialog(this, "Se eliminó la persona con ID: " + persona.getId());
            }
        }

        // Restaurar las personas no eliminadas a la pila
        while (!tempStack.isEmpty()) {
            pila.push(tempStack.pop());
        }

        limpiarFormulario();
        actualizarTabla();

        if (encontrado) {
            guardarDatosEnArchivo(archivoRuta);
        } else {
            JOptionPane.showMessageDialog(this, "No se encontró ninguna persona con el ID especificado.");
        }
    }

    private void modificarPersona() {
        int id = Integer.parseInt(idField.getText());

        boolean encontrado = false;

        for (int i = 0; i < pila.size(); i++) {
            Persona persona = pila.get(i);
            if (persona.getId() == id) {
                encontrado = true;
                persona.setNombre(nombreField.getText());
                persona.setApellido(apellidoField.getText());
                persona.setEdad(Integer.parseInt(edadField.getText()));
                persona.setCalle(calleField.getText());
                persona.setCp(Integer.parseInt(cpField.getText()));
                persona.setEmail(emailField.getText());

                // Actualizar datos en el JTextArea
                actualizarTabla();

                JOptionPane.showMessageDialog(this, "Se modificaron los datos de la persona con ID: " + persona.getId());
            }
        }

        if (!encontrado) {
            JOptionPane.showMessageDialog(this, "No se encontró ninguna persona con el ID especificado.");
        }
    }


    private void actualizarTabla() {
        tablaArea.setText("");
        for (Persona persona : pila) {
            tablaArea.append("ID: " + persona.getId() + "\n");
            tablaArea.append("Nombre: " + persona.getNombre() + "\n");
            tablaArea.append("Apellido: " + persona.getApellido() + "\n");
            tablaArea.append("Edad: " + persona.getEdad() + "\n");
            tablaArea.append("Calle: " + persona.getCalle() + "\n");
            tablaArea.append("CP: " + persona.getCp() + "\n");
            tablaArea.append("Email: " + persona.getEmail() + "\n\n");
        }
    }

    private void limpiarFormulario() {
        idField.setText("");
        nombreField.setText("");
        apellidoField.setText("");
        edadField.setText("");
        calleField.setText("");
        cpField.setText("");
        emailField.setText("");
    }

    private void cargarDatosDesdeArchivo(String archivoRuta) {
        try (BufferedReader reader = new BufferedReader(new FileReader(archivoRuta))) {
            String line;
            while ((line = reader.readLine()) != null) {
                int id = Integer.parseInt(line.substring(line.indexOf(":") + 2));
                String nombre = reader.readLine().substring(8);
                String apellido = reader.readLine().substring(10);
                int edad = Integer.parseInt(reader.readLine().substring(6));
                String calle = reader.readLine().substring(7);
                int cp = Integer.parseInt(reader.readLine().substring(4));
                String email = reader.readLine().substring(8);
                reader.readLine(); // Leer línea en blanco

                Persona persona = new Persona(id, nombre, apellido, edad, calle, cp, email);
                pila.push(persona);
            }
            actualizarTabla();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error al leer el archivo: " + e.getMessage());
        }
    }

    private void guardarDatosEnArchivo(String archivoRuta) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(archivoRuta))) {
            for (Persona persona : pila) {
                writer.write("ID: " + persona.getId() + "\n");
                writer.write("Nombre: " + persona.getNombre() + "\n");
                writer.write("Apellido: " + persona.getApellido() + "\n");
                writer.write("Edad: " + persona.getEdad() + "\n");
                writer.write("Calle: " + persona.getCalle() + "\n");
                writer.write("CP: " + persona.getCp() + "\n");
                writer.write("Email: " + persona.getEmail() + "\n\n");
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error al escribir en el archivo: " + e.getMessage());
        }
    }


    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new Pila().setVisible(true);
            }
        });
    }
}

class Persona {
    private int id;
    private String nombre;
    private String apellido;
    private int edad;
    private String calle;
    private int cp;
    private String email;

    public Persona(int id, String nombre, String apellido, int edad, String calle, int cp, String email) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.calle = calle;
        this.cp = cp;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getCalle() {
        return calle;
    }

    public void setCalle(String calle) {
        this.calle = calle;
    }

    public int getCp() {
        return cp;
    }

    public void setCp(int cp) {
        this.cp = cp;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
