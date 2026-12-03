package Indexado_Secuencial;

//import SJF.Persona;
//import Indexado.Persona;
//import Pila.Persona;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.util.ArrayList;

public class Indexado_Secuencial extends JFrame {
    
    private VentanaResultado ventanaResultado;
    
    private JTextField campoId;
    private JTextField campoNombre;
    private JTextField campoApellido;
    private JTextField campoEdad;
    private JTextField campoCalle;
    private JTextField campoCodigoPostal;
    private JTextField campoEmail;
    private JButton botonAgregar;
    private JButton botonModificar;
    private JButton botonEliminar;
    private JButton botonBuscar;
    private JTable tablaPersonas;
    private DefaultTableModel tableModel;
    private ArrayList<Persona> personas;

    public Indexado_Secuencial() {
        setTitle("Gestión de Personas");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 400);
        setLocationRelativeTo(null);

        personas = new ArrayList<>();

        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new BorderLayout());

        JPanel panelCampos = new JPanel(new GridLayout(7, 2));

        JLabel labelId = new JLabel("ID:");
        campoId = new JTextField();
        JLabel labelNombre = new JLabel("Nombre:");
        campoNombre = new JTextField();
        JLabel labelApellido = new JLabel("Apellido:");
        campoApellido = new JTextField();
        JLabel labelEdad = new JLabel("Edad:");
        campoEdad = new JTextField();
        JLabel labelCalle = new JLabel("Calle:");
        campoCalle = new JTextField();
        JLabel labelCodigoPostal = new JLabel("Código Postal:");
        campoCodigoPostal = new JTextField();
        JLabel labelEmail = new JLabel("Email:");
        campoEmail = new JTextField();

        panelCampos.add(labelId);
        panelCampos.add(campoId);
        panelCampos.add(labelNombre);
        panelCampos.add(campoNombre);
        panelCampos.add(labelApellido);
        panelCampos.add(campoApellido);
        panelCampos.add(labelEdad);
        panelCampos.add(campoEdad);
        panelCampos.add(labelCalle);
        panelCampos.add(campoCalle);
        panelCampos.add(labelCodigoPostal);
        panelCampos.add(campoCodigoPostal);
        panelCampos.add(labelEmail);
        panelCampos.add(campoEmail);

        JPanel panelBotones = new JPanel(new FlowLayout());

        botonAgregar = new JButton("Agregar");
        botonEliminar = new JButton("Eliminar");
        botonBuscar = new JButton("Buscar");
        botonModificar = new JButton("Modificar");
        panelBotones.add(botonModificar);

        panelBotones.add(botonAgregar);
        panelBotones.add(botonEliminar);
        panelBotones.add(botonBuscar);

        String[] columnas = {"ID", "Nombre", "Apellido", "Edad", "Calle", "Código Postal", "Email"};
        tableModel = new DefaultTableModel(columnas, 0);
        tablaPersonas = new JTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(tablaPersonas);

        panelPrincipal.add(panelCampos, BorderLayout.NORTH);
        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);
        panelPrincipal.add(scrollPane, BorderLayout.CENTER);

        getContentPane().add(panelPrincipal);

        cargarDatos();

        botonAgregar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                agregarPersona();
            }
        });

        botonModificar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (campoId.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Ingrese un valor para el ID.");
                } else {
                    modificarPersona();
                }
            }
        });

        botonEliminar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                eliminarPersona();
            }
        });

        botonBuscar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buscarPersona();
            }
        });
    }

    private void cargarDatos() {
        try {
            BufferedReader br = new BufferedReader(new FileReader("C:\\Users\\gg452\\OneDrive\\Escritorio\\Sistemas Operativos\\Archivos\\Indexado_Secuencial.txt"));

            String line;
            while ((line = br.readLine()) != null) {
                String[] datos = line.split(",");
                int id = Integer.parseInt(datos[0]);
                String nombre = datos[1];
                String apellido = datos[2];
                int edad = Integer.parseInt(datos[3]);
                String calle = datos[4];
                String codigoPostal = datos[5];
                String email = datos[6];

                Persona persona = new Persona(id, nombre, apellido, edad, calle, codigoPostal, email);
                personas.add(persona);
            }

            br.close();

            mostrarPersonas();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void guardarDatos() {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter("C:\\Users\\gg452\\OneDrive\\Escritorio\\Sistemas Operativos\\Archivos\\Indexado_Secuencial.txt"));

            for (Persona persona : personas) {
                String linea = persona.getId() + "," +
                        persona.getNombre() + "," +
                        persona.getApellido() + "," +
                        persona.getEdad() + "," +
                        persona.getCalle() + "," +
                        persona.getCodigoPostal() + "," +
                        persona.getEmail();
                bw.write(linea);
                bw.newLine();
            }

            bw.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void agregarPersona() {
        int id = Integer.parseInt(campoId.getText());

        // Verificar si la ID ya existe
        boolean idExistente = false;
        for (Persona persona : personas) {
            if (persona.getId() == id) {
                idExistente = true;
                break;
            }
        }

        if (idExistente) {
            JOptionPane.showMessageDialog(null, "La ID ya existe. Ingrese una ID diferente.");
        } else {
            String nombre = campoNombre.getText();
            String apellido = campoApellido.getText();
            int edad = Integer.parseInt(campoEdad.getText());
            String calle = campoCalle.getText();
            String codigoPostal = campoCodigoPostal.getText();
            String email = campoEmail.getText();

            Persona persona = new Persona(id, nombre, apellido, edad, calle, codigoPostal, email);
            personas.add(persona);

            guardarDatos();
            mostrarPersonas();
            limpiarCampos();
        }
    }


    private void modificarPersona() {
        String idTexto = campoId.getText();

        try {
            int id = Integer.parseInt(idTexto);

            boolean found = false;

            for (int i = 0; i < personas.size(); i++) {
                Persona persona = personas.get(i);

                if (persona.getId() == id) {
                    found = true;
                    Persona nuevaPersona = obtenerDatosNuevaPersona(persona);
                    personas.set(i, nuevaPersona);
                    break;
                }
            }

            if (found) {
                guardarDatos();
                mostrarPersonas();
                limpiarCampos();
            } else {
                JOptionPane.showMessageDialog(null, "Persona no encontrada.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "ID inválido. Ingrese un número válido.");
        }
    }

    private Persona obtenerDatosNuevaPersona(Persona personaExistente) {
        int id = Integer.parseInt(campoId.getText());
        String nombre = campoNombre.getText();
        String apellido = campoApellido.getText();
        int edad = Integer.parseInt(campoEdad.getText());
        String calle = campoCalle.getText();
        String codigoPostal = campoCodigoPostal.getText();
        String email = campoEmail.getText();

        return new Persona(id, nombre, apellido, edad, calle, codigoPostal, email);
    }

    private void eliminarPersona() {
        int id = Integer.parseInt(campoId.getText());

        boolean found = false;

        for (int i = 0; i < personas.size(); i++) {
            Persona persona = personas.get(i);

            if (persona.getId() == id) {
                found = true;
                personas.remove(i);
                break;
            }
        }

        if (found) {
            guardarDatos();
            mostrarPersonas();
            limpiarCampos();
        } else {
            JOptionPane.showMessageDialog(null, "Persona no encontrada.");
        }
    }

    private void buscarPersona() {
        String idTexto = campoId.getText();
        if (idTexto.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Ingrese un valor para el ID.");
            return;
        }

        try {
            int id = Integer.parseInt(idTexto);
            ArrayList<Persona> resultados = new ArrayList<>();

            for (Persona persona : personas) {
                if (persona.getId() == id) {
                    resultados.add(persona);
                }
            }

            if (resultados.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Persona no encontrada.");
            } else {
                Object[][] data = new Object[resultados.size()][7];
                String[] columnNames = {"ID", "Nombre", "Apellido", "Edad", "Calle", "Código Postal", "Email"};

                for (int i = 0; i < resultados.size(); i++) {
                    Persona persona = resultados.get(i);
                    data[i] = new Object[]{persona.getId(), persona.getNombre(), persona.getApellido(),
                            persona.getEdad(), persona.getCalle(), persona.getCodigoPostal(), persona.getEmail()};
                }

                ventanaResultado = new VentanaResultado(data, columnNames);
                ventanaResultado.setVisible(true);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "ID inválido. Ingrese un número válido.");
        }
    }


    private void mostrarPersonas() {
        tableModel.setRowCount(0);

        for (Persona persona : personas) {
            Object[] fila = {
                    persona.getId(),
                    persona.getNombre(),
                    persona.getApellido(),
                    persona.getEdad(),
                    persona.getCalle(),
                    persona.getCodigoPostal(),
                    persona.getEmail()
            };
            tableModel.addRow(fila);
        }
    }

    private void mostrarPersona(Persona persona) {
        campoId.setText(String.valueOf(persona.getId()));
        campoNombre.setText(persona.getNombre());
        campoApellido.setText(persona.getApellido());
        campoEdad.setText(String.valueOf(persona.getEdad()));
        campoCalle.setText(persona.getCalle());
        campoCodigoPostal.setText(persona.getCodigoPostal());
        campoEmail.setText(persona.getEmail());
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

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        SwingUtilities.invokeLater(() -> {
            Indexado_Secuencial ventana = new Indexado_Secuencial();
            ventana.setVisible(true);
        });
    }

}

class Persona {
    private int id;
    private String nombre;
    private String apellido;
    private int edad;
    private String calle;
    private String codigoPostal;
    private String email;

    public Persona(int id, String nombre, String apellido, int edad, String calle, String codigoPostal, String email) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.calle = calle;
        this.codigoPostal = codigoPostal;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public int getEdad() {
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

//Este codigo funciona pero quiero implementar una segunda interface
/*package Archivos;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.util.ArrayList;

public class Indexado_Secuencial extends JFrame {
    private JTextField campoId;
    private JTextField campoNombre;
    private JTextField campoApellido;
    private JTextField campoEdad;
    private JTextField campoCalle;
    private JTextField campoCodigoPostal;
    private JTextField campoEmail;
    private JButton botonAgregar;
    private JButton botonModificar;
    private JButton botonEliminar;
    private JButton botonBuscar;
    private JTable tablaPersonas;
    private DefaultTableModel tableModel;
    private ArrayList<Persona> personas;

    public Indexado_Secuencial() {
        setTitle("Gestión de Personas");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 400);
        setLocationRelativeTo(null);

        personas = new ArrayList<>();

        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new BorderLayout());

        JPanel panelCampos = new JPanel(new GridLayout(7, 2));

        JLabel labelId = new JLabel("ID:");
        campoId = new JTextField();
        JLabel labelNombre = new JLabel("Nombre:");
        campoNombre = new JTextField();
        JLabel labelApellido = new JLabel("Apellido:");
        campoApellido = new JTextField();
        JLabel labelEdad = new JLabel("Edad:");
        campoEdad = new JTextField();
        JLabel labelCalle = new JLabel("Calle:");
        campoCalle = new JTextField();
        JLabel labelCodigoPostal = new JLabel("Código Postal:");
        campoCodigoPostal = new JTextField();
        JLabel labelEmail = new JLabel("Email:");
        campoEmail = new JTextField();

        panelCampos.add(labelId);
        panelCampos.add(campoId);
        panelCampos.add(labelNombre);
        panelCampos.add(campoNombre);
        panelCampos.add(labelApellido);
        panelCampos.add(campoApellido);
        panelCampos.add(labelEdad);
        panelCampos.add(campoEdad);
        panelCampos.add(labelCalle);
        panelCampos.add(campoCalle);
        panelCampos.add(labelCodigoPostal);
        panelCampos.add(campoCodigoPostal);
        panelCampos.add(labelEmail);
        panelCampos.add(campoEmail);

        JPanel panelBotones = new JPanel(new FlowLayout());

        botonAgregar = new JButton("Agregar");
        botonEliminar = new JButton("Eliminar");
        botonBuscar = new JButton("Buscar");
        botonModificar = new JButton("Modificar");
        panelBotones.add(botonModificar);

        panelBotones.add(botonAgregar);
        panelBotones.add(botonEliminar);
        panelBotones.add(botonBuscar);

        String[] columnas = {"ID", "Nombre", "Apellido", "Edad", "Calle", "Código Postal", "Email"};
        tableModel = new DefaultTableModel(columnas, 0);
        tablaPersonas = new JTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(tablaPersonas);

        panelPrincipal.add(panelCampos, BorderLayout.NORTH);
        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);
        panelPrincipal.add(scrollPane, BorderLayout.CENTER);

        getContentPane().add(panelPrincipal);

        cargarDatos();

        botonAgregar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                agregarPersona();
            }
        });

        botonModificar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (campoId.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Ingrese un valor para el ID.");
                } else {
                    modificarPersona();
                }
            }
        });

        botonEliminar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                eliminarPersona();
            }
        });

        botonBuscar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buscarPersona();
            }
        });
    }

    private void cargarDatos() {
        try {
            BufferedReader br = new BufferedReader(new FileReader("D:\\Recuperados\\Semestre\\Sistemas operativos\\Archivos\\Indexado_Secuencial.txt"));

            String line;
            while ((line = br.readLine()) != null) {
                String[] datos = line.split(",");
                int id = Integer.parseInt(datos[0]);
                String nombre = datos[1];
                String apellido = datos[2];
                int edad = Integer.parseInt(datos[3]);
                String calle = datos[4];
                String codigoPostal = datos[5];
                String email = datos[6];

                Persona persona = new Persona(id, nombre, apellido, edad, calle, codigoPostal, email);
                personas.add(persona);
            }

            br.close();

            mostrarPersonas();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void guardarDatos() {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter("D:\\Recuperados\\Semestre\\Sistemas operativos\\Archivos\\Indexado_Secuencial.txt"));

            for (Persona persona : personas) {
                String linea = persona.getId() + "," +
                        persona.getNombre() + "," +
                        persona.getApellido() + "," +
                        persona.getEdad() + "," +
                        persona.getCalle() + "," +
                        persona.getCodigoPostal() + "," +
                        persona.getEmail();
                bw.write(linea);
                bw.newLine();
            }

            bw.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void agregarPersona() {
        int id = Integer.parseInt(campoId.getText());
        String nombre = campoNombre.getText();
        String apellido = campoApellido.getText();
        int edad = Integer.parseInt(campoEdad.getText());
        String calle = campoCalle.getText();
        String codigoPostal = campoCodigoPostal.getText();
        String email = campoEmail.getText();

        Persona persona = new Persona(id, nombre, apellido, edad, calle, codigoPostal, email);
        personas.add(persona);

        guardarDatos();
        mostrarPersonas();
        limpiarCampos();
    }

    private void modificarPersona() {
        String idTexto = campoId.getText();

        try {
            int id = Integer.parseInt(idTexto);

            boolean found = false;

            for (int i = 0; i < personas.size(); i++) {
                Persona persona = personas.get(i);

                if (persona.getId() == id) {
                    found = true;
                    Persona nuevaPersona = obtenerDatosNuevaPersona(persona);
                    personas.set(i, nuevaPersona);
                    break;
                }
            }

            if (found) {
                guardarDatos();
                mostrarPersonas();
                limpiarCampos();
            } else {
                JOptionPane.showMessageDialog(null, "Persona no encontrada.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "ID inválido. Ingrese un número válido.");
        }
    }

    private Persona obtenerDatosNuevaPersona(Persona personaExistente) {
        int id = Integer.parseInt(campoId.getText());
        String nombre = campoNombre.getText();
        String apellido = campoApellido.getText();
        int edad = Integer.parseInt(campoEdad.getText());
        String calle = campoCalle.getText();
        String codigoPostal = campoCodigoPostal.getText();
        String email = campoEmail.getText();

        return new Persona(id, nombre, apellido, edad, calle, codigoPostal, email);
    }

    private void eliminarPersona() {
        int id = Integer.parseInt(campoId.getText());

        boolean found = false;

        for (int i = 0; i < personas.size(); i++) {
            Persona persona = personas.get(i);

            if (persona.getId() == id) {
                found = true;
                personas.remove(i);
                break;
            }
        }

        if (found) {
            guardarDatos();
            mostrarPersonas();
            limpiarCampos();
        } else {
            JOptionPane.showMessageDialog(null, "Persona no encontrada.");
        }
    }

    private void buscarPersona() {
        int id = Integer.parseInt(campoId.getText());

        boolean found = false;

        for (Persona persona : personas) {
            if (persona.getId() == id) {
                found = true;
                mostrarPersona(persona);
                break;
            }
        }

        if (!found) {
            JOptionPane.showMessageDialog(null, "Persona no encontrada.");
        }
    }

    private void mostrarPersonas() {
        tableModel.setRowCount(0);

        for (Persona persona : personas) {
            Object[] fila = {
                    persona.getId(),
                    persona.getNombre(),
                    persona.getApellido(),
                    persona.getEdad(),
                    persona.getCalle(),
                    persona.getCodigoPostal(),
                    persona.getEmail()
            };
            tableModel.addRow(fila);
        }
    }

    private void mostrarPersona(Persona persona) {
        campoId.setText(String.valueOf(persona.getId()));
        campoNombre.setText(persona.getNombre());
        campoApellido.setText(persona.getApellido());
        campoEdad.setText(String.valueOf(persona.getEdad()));
        campoCalle.setText(persona.getCalle());
        campoCodigoPostal.setText(persona.getCodigoPostal());
        campoEmail.setText(persona.getEmail());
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

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new Indexado_Secuencial().setVisible(true);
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
    private String codigoPostal;
    private String email;

    public Persona(int id, String nombre, String apellido, int edad, String calle, String codigoPostal, String email) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.calle = calle;
        this.codigoPostal = codigoPostal;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public int getEdad() {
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