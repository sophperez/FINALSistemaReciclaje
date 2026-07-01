package interfaz;
import modelo.Usuario;
import negocio.GestorReciclaje;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class VentanaLogin extends JFrame {

    private GestorReciclaje gestor;

    // ======= COLORES =======
    private static final Color BARRA  = new Color(27, 94, 32);
    private static final Color BOTON  = new Color(46, 125, 50);
    private static final Color FONDO  = new Color(248, 250, 248);
    private static final Color BORDE  = new Color(200, 230, 201);
    private static final Color TEXTO  = new Color(38, 50, 56);
    private static final Color TEXTO2 = new Color(84, 110, 122);

    // ======= FUENTES =======
    private static final Font FUENTE_TITULO  = new Font("Arial", Font.BOLD, 18);
    private static final Font FUENTE_SUB     = new Font("Arial", Font.PLAIN, 11);
    private static final Font FUENTE_LABEL   = new Font("Arial", Font.BOLD, 13);
    private static final Font FUENTE_CAMPO   = new Font("Arial", Font.PLAIN, 13);
    private static final Font FUENTE_BOTON   = new Font("Arial", Font.BOLD, 13);

    // ======= COMPONENTES =======
    private JTextField txtUsuario;
    private JPasswordField txtContrasena;
    private JButton btnIniciar;
    private JButton btnRegistrarse;
    private JButton btnOlvide;

    public VentanaLogin(GestorReciclaje gestor){
        this.gestor = gestor;
        inicializarVentana();
        construirInterfaz();
        configurarEventos();
    }

    private void inicializarVentana(){
        setTitle("Sistema de Reciclaje y Recompensas");
        setSize(420, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        getContentPane().setBackground(FONDO);
    }

    private void construirInterfaz(){
        setLayout(new BorderLayout());

        // ======= ENCABEZADO =======
        JPanel encabezado = new JPanel();
        encabezado.setBackground(BARRA);
        encabezado.setLayout(new BoxLayout(encabezado, BoxLayout.Y_AXIS));
        encabezado.setBorder(new EmptyBorder(24, 32, 24, 32));

        JLabel lblTitulo = new JLabel(" Sistema de Reciclaje");
        lblTitulo.setFont(FUENTE_TITULO);
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblTitulo2 = new JLabel("y Recompensas");
        lblTitulo2.setFont(FUENTE_TITULO);
        lblTitulo2.setForeground(Color.WHITE);
        lblTitulo2.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblSub = new JLabel("Municipio de Quito — DMQ");
        lblSub.setFont(FUENTE_SUB);
        lblSub.setForeground(BORDE);
        lblSub.setAlignmentX(Component.CENTER_ALIGNMENT);

        encabezado.add(lblTitulo);
        encabezado.add(lblTitulo2);
        encabezado.add(Box.createVerticalStrut(6));
        encabezado.add(lblSub);

        // ======= FORMULARIO =======
        JPanel formulario = new JPanel();
        formulario.setBackground(FONDO);
        formulario.setLayout(new BoxLayout(formulario, BoxLayout.Y_AXIS));
        formulario.setBorder(new EmptyBorder(28, 32, 28, 32));

        // usuario
        JLabel lblUsuario = new JLabel("Nombre de usuario");
        lblUsuario.setFont(FUENTE_LABEL);
        lblUsuario.setForeground(TEXTO);
        lblUsuario.setAlignmentX(Component.LEFT_ALIGNMENT);

        txtUsuario = new JTextField();
        txtUsuario.setFont(FUENTE_CAMPO);
        txtUsuario.setForeground(TEXTO2);
        txtUsuario.setBackground(Color.WHITE);
        txtUsuario.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDE, 1),
                new EmptyBorder(8, 10, 8, 10)));
        txtUsuario.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        txtUsuario.setAlignmentX(Component.LEFT_ALIGNMENT);

        // contraseña
        JLabel lblContrasena = new JLabel("Contraseña");
        lblContrasena.setFont(FUENTE_LABEL);
        lblContrasena.setForeground(TEXTO);
        lblContrasena.setAlignmentX(Component.LEFT_ALIGNMENT);

        txtContrasena = new JPasswordField();
        txtContrasena.setFont(FUENTE_CAMPO);
        txtContrasena.setForeground(TEXTO2);
        txtContrasena.setBackground(Color.WHITE);
        txtContrasena.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDE, 1),
                new EmptyBorder(8, 10, 8, 10)));
        txtContrasena.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        txtContrasena.setAlignmentX(Component.LEFT_ALIGNMENT);

        // botón iniciar sesión
        btnIniciar = new JButton("Iniciar sesión");
        btnIniciar.setFont(FUENTE_BOTON);
        btnIniciar.setBackground(BOTON);
        btnIniciar.setForeground(Color.WHITE);
        btnIniciar.setBorder(new EmptyBorder(12, 0, 12, 0));
        btnIniciar.setFocusPainted(false);
        btnIniciar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnIniciar.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        btnIniciar.setAlignmentX(Component.LEFT_ALIGNMENT);

        // panel botones secundarios
        JPanel panelBotones = new JPanel(new GridLayout(1, 2, 10, 0));
        panelBotones.setBackground(FONDO);
        panelBotones.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        panelBotones.setAlignmentX(Component.LEFT_ALIGNMENT);

        btnRegistrarse = new JButton("Registrarse");
        btnRegistrarse.setFont(FUENTE_BOTON);
        btnRegistrarse.setBackground(Color.WHITE);
        btnRegistrarse.setForeground(BOTON);
        btnRegistrarse.setBorder(BorderFactory.createLineBorder(BOTON, 1));
        btnRegistrarse.setFocusPainted(false);
        btnRegistrarse.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btnOlvide = new JButton("Olvidé mi contraseña");
        btnOlvide.setFont(new Font("Arial", Font.PLAIN, 12));
        btnOlvide.setBackground(Color.WHITE);
        btnOlvide.setForeground(TEXTO2);
        btnOlvide.setBorder(BorderFactory.createLineBorder(BORDE, 1));
        btnOlvide.setFocusPainted(false);
        btnOlvide.setCursor(new Cursor(Cursor.HAND_CURSOR));

        panelBotones.add(btnRegistrarse);
        panelBotones.add(btnOlvide);

        // armar formulario
        formulario.add(lblUsuario);
        formulario.add(Box.createVerticalStrut(5));
        formulario.add(txtUsuario);
        formulario.add(Box.createVerticalStrut(14));
        formulario.add(lblContrasena);
        formulario.add(Box.createVerticalStrut(5));
        formulario.add(txtContrasena);
        formulario.add(Box.createVerticalStrut(18));
        formulario.add(btnIniciar);
        formulario.add(Box.createVerticalStrut(10));
        formulario.add(panelBotones);

        add(encabezado, BorderLayout.NORTH);
        add(formulario, BorderLayout.CENTER);
    }

    private void configurarEventos(){
        btnIniciar.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                iniciarSesion();
            }
        });

        btnRegistrarse.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                VentanaRegistro ventanaRegistro = new VentanaRegistro(gestor, VentanaLogin.this);
                ventanaRegistro.setVisible(true);
                setVisible(false);
            }
        });

        btnOlvide.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                olvideMiContrasena();
            }
        });
    }

    private void iniciarSesion(){
        String nombreUsuario = txtUsuario.getText().trim();
        String contrasena = new String(txtContrasena.getPassword());

        if(nombreUsuario.isBlank() || contrasena.isBlank()){
            JOptionPane.showMessageDialog(this,
                    "Por favor ingrese su usuario y contraseña.",
                    "Campos vacíos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            String rol = gestor.iniciarSesionCiudadano(nombreUsuario, contrasena);
            if(rol != null){
                VentanaPrincipal ventanaPrincipal = new VentanaPrincipal(gestor, "CIUDADANO");
                ventanaPrincipal.setVisible(true);
                dispose();
                return;
            }

            rol = gestor.iniciarSesionAdmin(nombreUsuario, contrasena);
            if(rol != null){
                VentanaPrincipal ventanaPrincipal = new VentanaPrincipal(gestor, "ADMINISTRADOR");
                ventanaPrincipal.setVisible(true);
                dispose();
                return;
            }

            if(gestor.ciudadanoInactivo(nombreUsuario)){
                JOptionPane.showMessageDialog(this,
                        "Este usuario se encuentra inactivo. Contacte al administrador.",
                        "Usuario inactivo", JOptionPane.WARNING_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this,
                        "Usuario o contraseña incorrectos.",
                        "Error de acceso", JOptionPane.ERROR_MESSAGE);
            }
        } catch(Exception ex){
            JOptionPane.showMessageDialog(this,
                    "Error al iniciar sesión: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void olvideMiContrasena(){
        try{
        String cedula = JOptionPane.showInputDialog(this,
                "Ingrese su número de cédula (10 dígitos):",
                "Restablecer contraseña",
                JOptionPane.QUESTION_MESSAGE);

        if(cedula == null || cedula.isBlank()){
            return;
        }

        if(!Usuario.esCedulaValida(cedula)){
            JOptionPane.showMessageDialog(this,
                    Usuario.mensajeErrorCedula(cedula),
                    "Cédula inválida", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String resultado = gestor.resetearContrasena(cedula);
        JOptionPane.showMessageDialog(this,
                resultado + "\nSu nueva contraseña es su número de cédula: " + cedula,
                "Contraseña restablecida",
                JOptionPane.INFORMATION_MESSAGE);
    }catch(Exception ex){
            JOptionPane.showMessageDialog(this,
                    "Error al restablecer contraseña: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
