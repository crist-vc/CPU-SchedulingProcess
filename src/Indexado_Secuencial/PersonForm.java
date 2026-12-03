package Indexado_Secuencial;

/*package Archivos;

import javax.swing.*;
import java.awt.*;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class PersonForm extends JFrame {
    private ArrayList<Persona> personas;

    private JTextField campoId;
    private JTextField campoNombre;
    private JTextField campoApellido;
    private JTextField campoEdad;
    private JTextField campoCalle;
    private JTextField campoCodigoPostal;
    private JTextField campoEmail;

    public PersonForm() {
        personas = new ArrayList<>();

        setTitle("Formulario de Personas");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        initComponents();
        addComponents();

        leerArchivo(); // Llama al método para cargar los datos del archivo

        setVisible(true);
    }

    private void initComponents() {
        campoId = new JTextField(3);
        campoNombre = new JTextField(10);
        campoApellido = new JTextField(10);
        campoEdad = new JTextField(2);
        campoCalle = new JTextField(15);
        campoCodigoPostal = new JTextField(5);
        campoEmail = new JTextField(35);
    }

    private void addComponents() {
        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new GridLayout(8, 2));

        panelPrincipal.add(new JLabel("ID:"));
        panelPrincipal.add(campoId);
        panelPrincipal.add(new JLabel("Nombre:"));
        panelPrincipal.add(campoNombre);
        panelPrincipal.add(new JLabel("Apellido:"));
        panelPrincipal.add(campoApellido);
        panelPrincipal.add(new JLabel("Edad:"));
        panelPrincipal.add(campoEdad);
        panelPrincipal.add(new JLabel("Calle:"));
        panelPrincipal.add(campoCalle);
        panelPrincipal.add(new JLabel("Código Postal:"));
        panelPrincipal.add(campoCodigoPostal);
        panelPrincipal.add(new JLabel("Email:"));
        panelPrincipal.add(campoEmail);

        JButton agregarButton = new JButton("Agregar");
        agregarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                agregarPersona();
            }
        });

        JButton eliminarButton = new JButton("Eliminar");
        eliminarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                eliminarPersona();
            }
        });

        JButton buscarButton = new JButton("Buscar");
        buscarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buscarPersona();
            }
        });

        JButton mostrarButton = new JButton("Mostrar");
        mostrarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mostrarPersonas();
            }
        });

        JPanel panelBotones = new JPanel();
        panelBotones.add(agregarButton);
        panelBotones.add(eliminarButton);
        panelBotones.add(buscarButton);
        panelBotones.add(mostrarButton);

        setLayout(new BorderLayout());
        add(panelPrincipal, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);
    }

    private void agregarPersona() {
        String id = campoId.getText();
        String nombre = campoNombre.getText();
        String apellido = campoApellido.getText();
        String edad = campoEdad.getText();
        String calle = campoCalle.getText();
        String codigoPostal = campoCodigoPostal.getText();
        String email = campoEmail.getText();

        if (id.length() > 3 || nombre.length() > 10 || apellido.length() > 10 || edad.length() > 2 ||
                calle.length() > 15 || codigoPostal.length() > 5 || email.length() > 35) {
            JOptionPane.showMessageDialog(this, "¡Longitud de entrada no válida!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (existePersonaConID(id)) {
            JOptionPane.showMessageDialog(this, "¡Ya existe una persona con el mismo ID!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Persona persona = new Persona(id, nombre, apellido, edad, calle, codigoPostal, email);
        personas.add(persona);

        JOptionPane.showMessageDialog(this, "¡Persona agregada exitosamente!");

        limpiarCampos();

        guardarArchivo();
    }

    private boolean existePersonaConID(String id) {
        for (Persona persona : personas) {
            if (persona.getId().equals(id)) {
                return true;
            }
        }
        return false;
    }

    private void eliminarPersona() {
        String id = campoId.getText();

        for (Persona persona : personas) {
            if (persona.getId().equals(id)) {
                personas.remove(persona);
                JOptionPane.showMessageDialog(this, "¡Persona eliminada exitosamente!");
                limpiarCampos();
                guardarArchivo(); // Llama al método para guardar los datos en el archivo
                return;
            }
        }

        JOptionPane.showMessageDialog(this, "¡Persona no encontrada!", "Error", JOptionPane.ERROR_MESSAGE);
    }

    private void buscarPersona() {
        String id = campoId.getText();

        for (Persona persona : personas) {
            if (persona.getId().equals(id)) {
                StringBuilder sb = new StringBuilder();
                sb.append("ID: ").append(persona.getId()).append("\n");
                sb.append("Nombre: ").append(persona.getNombre()).append("\n");
                sb.append("Apellido: ").append(persona.getApellido()).append("\n");
                sb.append("Edad: ").append(persona.getEdad()).append("\n");
                sb.append("Calle: ").append(persona.getCalle()).append("\n");
                sb.append("Código Postal: ").append(persona.getCodigoPostal()).append("\n");
                sb.append("Email: ").append(persona.getEmail()).append("\n");

                JOptionPane.showMessageDialog(this, sb.toString(), "Persona Encontrada", JOptionPane.INFORMATION_MESSAGE);
                limpiarCampos();
                return;
            }
        }

        JOptionPane.showMessageDialog(this, "¡Persona no encontrada!", "Error", JOptionPane.ERROR_MESSAGE);
    }

    private void mostrarPersonas() {
        StringBuilder sb = new StringBuilder();
        for (Persona persona : personas) {
            sb.append("ID: ").append(persona.getId()).append("\n");
            sb.append("Nombre: ").append(persona.getNombre()).append("\n");
            sb.append("Apellido: ").append(persona.getApellido()).append("\n");
            sb.append("Edad: ").append(persona.getEdad()).append("\n");
            sb.append("Calle: ").append(persona.getCalle()).append("\n");
            sb.append("Código Postal: ").append(persona.getCodigoPostal()).append("\n");
            sb.append("Email: ").append(persona.getEmail()).append("\n");
            sb.append("\n");
        }

        JOptionPane.showMessageDialog(this, sb.toString(), "Personas", JOptionPane.INFORMATION_MESSAGE);
    }

    private void limpiarCampos() {
        campoId.setText("");
        campoNombre.setText("");
        campoApellido.setText("");
        campoEdad.setText("");
        campoCalle.setText("");
        campoCodigoPostal.setText("");
        campoEmail.setText("");
    }

    private void guardarArchivo() {
        try {
            File archivo = new File("D:\\Recuperados\\Semestre\\Sistemas operativos\\Archivos\\Indexado.txt");
            FileWriter fw = new FileWriter(archivo);
            BufferedWriter bw = new BufferedWriter(fw);

            for (Persona p : personas) {
                String linea = p.getId() + "," + p.getNombre() + "," + p.getApellido() + "," + p.getEdad() + "," + p.getCalle() + "," + p.getCodigoPostal() + "," + p.getEmail();
                bw.write(linea);
                bw.newLine();
            }

            bw.close();
            fw.close();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error al guardar el archivo", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    void leerArchivo() {
        try {
            File archivo = new File("D:\\Recuperados\\Semestre\\Sistemas operativos\\Archivos\\Indexado.txt");
            FileReader fr = new FileReader(archivo);
            BufferedReader br = new BufferedReader(fr);

            String linea;
            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(",");
                if (datos.length == 7) {
                    String id = datos[0];
                    String nombre = datos[1];
                    String apellido = datos[2];
                    String edad = datos[3];
                    String calle = datos[4];
                    String codigoPostal = datos[5];
                    String email = datos[6];

                    Persona persona = new Persona(id, nombre, apellido, edad, calle, codigoPostal, email);
                    personas.add(persona);
                }
            }

            br.close();
            fr.close();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error al leer el archivo", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new PersonForm();
            }
        });
    }
}

class Persona {
    private String id;
    private String nombre;
    private String apellido;
    private String edad;
    private String calle;
    private String codigoPostal;
    private String email;

    public Persona(String id, String nombre, String apellido, String edad, String calle, String codigoPostal, String email) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.calle = calle;
        this.codigoPostal = codigoPostal;
        this.email = email;
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getEdad() {
        return edad;
    }

    public String getCalle() {
        return calle;
    }

    public String getCodigoPostal() {
        return codigoPostal;
    }

    public String getEmail() {
        return email;
    }
}
*/