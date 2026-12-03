package Indexado;

//import SJF.Persona;
//import Pila.Persona;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;

public class Indexado extends JFrame implements ActionListener {
    private java.util.Stack<Persona> personas;

    private JTextField campoId;
    private JTextField campoNombre;
    private JTextField campoApellido;
    private JTextField campoEdad;
    private JTextField campoCalle;
    private JTextField campoCodigoPostal;
    private JTextField campoEmail;

    public Indexado() {
        personas = new java.util.Stack<>();

        setTitle("Formulario de Personas");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        initComponents();
        addComponents();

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

        JButton modificarButton = new JButton("Modificar");
        modificarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                modificarPersona();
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
        panelBotones.setLayout(new GridLayout(1, 5)); // Cambio en el diseño del panel
        panelBotones.add(agregarButton);
        panelBotones.add(modificarButton);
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

        if (existePersona(id)) {
            JOptionPane.showMessageDialog(this, "¡Ya existe una persona con el mismo ID!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Persona persona = new Persona(id, nombre, apellido, edad, calle, codigoPostal, email);
        personas.push(persona);

        guardarArchivo();

        JOptionPane.showMessageDialog(this, "¡Persona agregada exitosamente!");

        limpiarCampos();
    }

    private boolean existePersona(String id) {
        for (Persona persona : personas) {
            if (persona.getId().equals(id)) {
                return true;
            }
        }
        return false;
    }
    
    private void modificarPersona() {
        String id = campoId.getText();

        for (Persona persona : personas) {
            if (persona.getId().equals(id)) {
                persona.setNombre(campoNombre.getText());
                persona.setApellido(campoApellido.getText());
                persona.setEdad(campoEdad.getText());
                persona.setCalle(campoCalle.getText());
                persona.setCodigoPostal(campoCodigoPostal.getText());
                persona.setEmail(campoEmail.getText());

                guardarArchivo();

                JOptionPane.showMessageDialog(this, "¡Persona modificada exitosamente!");
                limpiarCampos();
                return;
            }
        }

        JOptionPane.showMessageDialog(this, "¡Persona no encontrada!", "Error", JOptionPane.ERROR_MESSAGE);
    }


    private void eliminarPersona() {
        String id = campoId.getText();

        Persona personaEliminada = null;
        boolean encontrada = false;

        java.util.Stack<Persona> auxStack = new java.util.Stack<>();

        while (!personas.isEmpty()) {
            Persona persona = personas.pop();
            if (!encontrada && persona.getId().equals(id)) {
                personaEliminada = persona;
                encontrada = true;
            } else {
                auxStack.push(persona);
            }
        }

        while (!auxStack.isEmpty()) {
            personas.push(auxStack.pop());
        }

        if (encontrada) {
            guardarArchivo();
            JOptionPane.showMessageDialog(this, "¡Persona eliminada exitosamente!");
            limpiarCampos();
        } else {
            JOptionPane.showMessageDialog(this, "¡Persona no encontrada!", "Error", JOptionPane.ERROR_MESSAGE);
        }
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
                sb.append("CP: ").append(persona.getCodigoPostal()).append("\n");
                sb.append("Email: ").append(persona.getEmail()).append("\n");

                JOptionPane.showMessageDialog(this, sb.toString(), "Persona Encontrada", JOptionPane.INFORMATION_MESSAGE);
                limpiarCampos();
                return;
            }
        }

        JOptionPane.showMessageDialog(this, "¡Persona no encontrada!", "Error", JOptionPane.ERROR_MESSAGE);
    }

    void mostrarPersonas() {
        StringBuilder sb = new StringBuilder();
        for (Persona persona : personas) {
            sb.append("ID: ").append(persona.getId()).append("\n");
            sb.append("Nombre: ").append(persona.getNombre()).append("\n");
            sb.append("Apellido: ").append(persona.getApellido()).append("\n");
            sb.append("Edad: ").append(persona.getEdad()).append("\n");
            sb.append("Calle: ").append(persona.getCalle()).append("\n");
            sb.append("CP: ").append(persona.getCodigoPostal()).append("\n");
            sb.append("Email: ").append(persona.getEmail()).append("\n");
            sb.append("\n");
        }

        JTextArea textArea = new JTextArea(sb.toString());
        textArea.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new Dimension(400, 300));

        JOptionPane.showMessageDialog(this, scrollPane, "Personas", JOptionPane.INFORMATION_MESSAGE);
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
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("C:\\Users\\gg452\\OneDrive\\Escritorio\\Sistemas Operativos\\Archivos\\Indexado.txt"))) {
            for (Persona persona : personas) {
                writer.write("ID: " + persona.getId());
                writer.newLine();
                writer.write("Nombre: " + persona.getNombre());
                writer.newLine();
                writer.write("Apellido: " + persona.getApellido());
                writer.newLine();
                writer.write("Edad: " + persona.getEdad());
                writer.newLine();
                writer.write("Calle: " + persona.getCalle());
                writer.newLine();
                writer.write("CP: " + persona.getCodigoPostal());
                writer.newLine();
                writer.write("Email: " + persona.getEmail());
                writer.newLine();
                writer.newLine();
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error al guardar el archivo", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    void leerArchivo() {
        try (BufferedReader reader = new BufferedReader(new FileReader("C:\\Users\\gg452\\OneDrive\\Escritorio\\Sistemas Operativos\\Archivos\\Indexado.txt"))) {
            String line;
            Persona persona = null;

            while ((line = reader.readLine()) != null) {
                if (line.startsWith("ID: ")) {
                    persona = new Persona();
                    persona.setId(line.substring(4));
                } else if (line.startsWith("Nombre: ")) {
                    persona.setNombre(line.substring(9));
                } else if (line.startsWith("Apellido: ")) {
                    persona.setApellido(line.substring(11));
                } else if (line.startsWith("Edad: ")) {
                    persona.setEdad(line.substring(7));
                } else if (line.startsWith("Calle: ")) {
                    persona.setCalle(line.substring(8));
                } else if (line.startsWith("CP: ")) {
                    persona.setCodigoPostal(line.substring(5));
                } else if (line.startsWith("Email: ")) {
                    persona.setEmail(line.substring(8));
                    personas.push(persona);
                }
            }
        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(this, "El archivo no existe", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error al leer el archivo", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        /*SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                Indexado frame = new Indexado();
                frame.setVisible(true);
            }
        });*/
        Indexado form = new Indexado();
        form.leerArchivo();
        
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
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

    public Persona() {
    }

    public Persona(String id, String nombre, String apellido, String edad, String calle, String codigoPostal, String email) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.calle = calle;
        this.codigoPostal = codigoPostal;
        this.email = email;
    }

    // Getters y Setters

    public String getId() {
        return id;
    }

    public void setId(String id) {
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

    public String getEdad() {
        return edad;
    }

    public void setEdad(String edad) {
        this.edad = edad;
    }

    public String getCalle() {
        return calle;
    }

    public void setCalle(String calle) {
        this.calle = calle;
    }

    public String getCodigoPostal() {
        return codigoPostal;
    }

    public void setCodigoPostal(String codigoPostal) {
        this.codigoPostal = codigoPostal;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}

/*package Indexado;

//import SJF.Persona;
//import Pila.Persona;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;

public class Indexado extends JFrame {
    private java.util.Stack<Persona> personas;

    private JTextField campoId;
    private JTextField campoNombre;
    private JTextField campoApellido;
    private JTextField campoEdad;
    private JTextField campoCalle;
    private JTextField campoCodigoPostal;
    private JTextField campoEmail;

    public Indexado() {
        personas = new java.util.Stack<>();

        setTitle("Formulario de Personas");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        initComponents();
        addComponents();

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

        if (existePersona(id)) {
            JOptionPane.showMessageDialog(this, "¡Ya existe una persona con el mismo ID!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Persona persona = new Persona(id, nombre, apellido, edad, calle, codigoPostal, email);
        personas.push(persona);

        guardarArchivo();

        JOptionPane.showMessageDialog(this, "¡Persona agregada exitosamente!");

        limpiarCampos();
    }

    private boolean existePersona(String id) {
        for (Persona persona : personas) {
            if (persona.getId().equals(id)) {
                return true;
            }
        }
        return false;
    }

    private void eliminarPersona() {
        String id = campoId.getText();

        Persona personaEliminada = null;
        boolean encontrada = false;

        java.util.Stack<Persona> auxStack = new java.util.Stack<>();

        while (!personas.isEmpty()) {
            Persona persona = personas.pop();
            if (!encontrada && persona.getId().equals(id)) {
                personaEliminada = persona;
                encontrada = true;
            } else {
                auxStack.push(persona);
            }
        }

        while (!auxStack.isEmpty()) {
            personas.push(auxStack.pop());
        }

        if (encontrada) {
            guardarArchivo();
            JOptionPane.showMessageDialog(this, "¡Persona eliminada exitosamente!");
            limpiarCampos();
        } else {
            JOptionPane.showMessageDialog(this, "¡Persona no encontrada!", "Error", JOptionPane.ERROR_MESSAGE);
        }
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
                sb.append("CP: ").append(persona.getCodigoPostal()).append("\n");
                sb.append("Email: ").append(persona.getEmail()).append("\n");

                JOptionPane.showMessageDialog(this, sb.toString(), "Persona Encontrada", JOptionPane.INFORMATION_MESSAGE);
                limpiarCampos();
                return;
            }
        }

        JOptionPane.showMessageDialog(this, "¡Persona no encontrada!", "Error", JOptionPane.ERROR_MESSAGE);
    }

    void mostrarPersonas() {
        StringBuilder sb = new StringBuilder();
        for (Persona persona : personas) {
            sb.append("ID: ").append(persona.getId()).append("\n");
            sb.append("Nombre: ").append(persona.getNombre()).append("\n");
            sb.append("Apellido: ").append(persona.getApellido()).append("\n");
            sb.append("Edad: ").append(persona.getEdad()).append("\n");
            sb.append("Calle: ").append(persona.getCalle()).append("\n");
            sb.append("CP: ").append(persona.getCodigoPostal()).append("\n");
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
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("D:\\Recuperados\\Semestre\\Sistemas operativos\\Archivos\\Indexado.txt"))) {
            for (Persona persona : personas) {
                writer.write("ID: " + persona.getId());
                writer.newLine();
                writer.write("Nombre: " + persona.getNombre());
                writer.newLine();
                writer.write("Apellido: " + persona.getApellido());
                writer.newLine();
                writer.write("Edad: " + persona.getEdad());
                writer.newLine();
                writer.write("Calle: " + persona.getCalle());
                writer.newLine();
                writer.write("CP: " + persona.getCodigoPostal());
                writer.newLine();
                writer.write("Email: " + persona.getEmail());
                writer.newLine();
                writer.newLine();
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error al guardar el archivo", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    void leerArchivo() {
        try (BufferedReader reader = new BufferedReader(new FileReader("D:\\Recuperados\\Semestre\\Sistemas operativos\\Archivos\\Indexado.txt"))) {
            String line;
            Persona persona = null;

            while ((line = reader.readLine()) != null) {
                if (line.startsWith("ID: ")) {
                    persona = new Persona();
                    persona.setId(line.substring(4));
                } else if (line.startsWith("Nombre: ")) {
                    persona.setNombre(line.substring(9));
                } else if (line.startsWith("Apellido: ")) {
                    persona.setApellido(line.substring(11));
                } else if (line.startsWith("Edad: ")) {
                    persona.setEdad(line.substring(7));
                } else if (line.startsWith("Calle: ")) {
                    persona.setCalle(line.substring(8));
                } else if (line.startsWith("CP: ")) {
                    persona.setCodigoPostal(line.substring(5));
                } else if (line.startsWith("Email: ")) {
                    persona.setEmail(line.substring(8));
                    personas.push(persona);
                }
            }
        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(this, "El archivo no existe", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error al leer el archivo", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        /*SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                Indexado frame = new Indexado();
                frame.setVisible(true);
            }
        });
        Indexado form = new Indexado();
        form.leerArchivo();
        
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

    public Persona() {
    }

    public Persona(String id, String nombre, String apellido, String edad, String calle, String codigoPostal, String email) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.calle = calle;
        this.codigoPostal = codigoPostal;
        this.email = email;
    }

    // Getters y Setters

    public String getId() {
        return id;
    }

    public void setId(String id) {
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

    public String getEdad() {
        return edad;
    }

    public void setEdad(String edad) {
        this.edad = edad;
    }

    public String getCalle() {
        return calle;
    }

    public void setCalle(String calle) {
        this.calle = calle;
    }

    public String getCodigoPostal() {
        return codigoPostal;
    }

    public void setCodigoPostal(String codigoPostal) {
        this.codigoPostal = codigoPostal;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}*/
