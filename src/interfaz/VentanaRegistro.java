package interfaz;
import modelo.Usuario;
import negocio.GestorReciclaje;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class VentanaRegistro extends JFrame {
    private GestorReciclaje gestor;
    private JFrame ventanaAnterior;

    // ======= COLORES =======
    private static final Color BARRA  = new Color(27, 94, 32);
    private static final Color BOTON  = new Color(46, 125, 50);
    private static final Color FONDO  = new Color(248, 250, 248);
    private static final Color BORDE  = new Color(200, 230, 201);
    private static final Color TEXTO  = new Color(38, 50, 56);
    private static final Color TEXTO2 = new Color(84, 110, 122);

    // ======= FUENTES =======
    private static final Font FUENTE_TITULO = new Font("Arial", Font.BOLD, 16);
    private static final Font FUENTE_LABEL  = new Font("Arial", Font.BOLD, 12);
    private static final Font FUENTE_CAMPO  = new Font("Arial", Font.PLAIN, 12);
    private static final Font FUENTE_BOTON  = new Font("Arial", Font.BOLD, 13);

    // ======= COMPONENTES =======
    private JTextField txtNombre;
    private JTextField txtCedula;
    private JTextField txtCorreo;
    private JTextField txtTelefono;
    private JTextField txtDireccion;
    private JTextField txtUsuario;
    private JPasswordField txtContrasena;
    private JButton btnRegistrar;
    private JButton btnCancelar;

    public VentanaRegistro(GestorReciclaje gestor, JFrame ventanaAnterior){
        this.gestor = gestor;
        this.ventanaAnterior = ventanaAnterior;
        inicializarVentana();
        construirInterfaz();
        configurarEventos();
    }

    private void inicializarVentana(){
        setTitle("Registro de ciudadano");
        setSize(460, 620);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        getContentPane().setBackground(FONDO);
    }

    private void construirInterfaz(){
        setLayout(new BorderLayout());

        // ======= ENCABEZADO =======
        JPanel encabezado = new JPanel();
        encabezado.setBackground(BARRA);
        encabezado.setBorder(new EmptyBorder(18, 32, 18, 32));

        JLabel lblTitulo = new JLabel(" Registro de ciudadano");
        lblTitulo.setFont(FUENTE_TITULO);
        lblTitulo.setForeground(Color.WHITE);
        encabezado.add(lblTitulo);

        // ======= FORMULARIO =======
        JPanel formulario = new JPanel();
        formulario.setBackground(FONDO);
        formulario.setLayout(new BoxLayout(formulario, BoxLayout.Y_AXIS));
        formulario.setBorder(new EmptyBorder(20, 32, 20, 32));

        // nombre
        txtNombre = crearCampo(formulario, "Nombre completo");

        // cédula
        txtCedula = crearCampo(formulario, "Cédula (10 dígitos)");

        // correo
        txtCorreo = crearCampo(formulario, "Correo electrónico");

        // teléfono
        JLabel lblTel = new JLabel("Teléfono (9 dígitos sin el 0 inicial)");
        lblTel.setFont(FUENTE_LABEL);
        lblTel.setForeground(TEXTO);
        lblTel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel panelTel = new JPanel(new BorderLayout(6, 0));
        panelTel.setBackground(FONDO);
        panelTel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        panelTel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblCero = new JLabel("0");
        lblCero.setFont(FUENTE_CAMPO);
        lblCero.setForeground(TEXTO);
        lblCero.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDE, 1),
                new EmptyBorder(8, 10, 8, 10)));
        lblCero.setBackground(new Color(240, 248, 240));
        lblCero.setOpaque(true);

        txtTelefono = new JTextField();
        txtTelefono.setFont(FUENTE_CAMPO);
        txtTelefono.setForeground(TEXTO2);
        txtTelefono.setBackground(Color.WHITE);
        txtTelefono.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDE, 1),
                new EmptyBorder(8, 10, 8, 10)));

        panelTel.add(lblCero, BorderLayout.WEST);
        panelTel.add(txtTelefono, BorderLayout.CENTER);

        formulario.add(lblTel);
        formulario.add(Box.createVerticalStrut(5));
        formulario.add(panelTel);
        formulario.add(Box.createVerticalStrut(12));

        // dirección
        txtDireccion = crearCampo(formulario, "Dirección");

        // nombre de usuario
        txtUsuario = crearCampo(formulario, "Nombre de usuario");

        // contraseña
        JLabel lblContrasena = new JLabel("Contraseña (mínimo 4 caracteres)");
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

        formulario.add(lblContrasena);
        formulario.add(Box.createVerticalStrut(5));
        formulario.add(txtContrasena);
        formulario.add(Box.createVerticalStrut(18));

        // botones
        JPanel panelBotones = new JPanel(new GridLayout(1, 2, 10, 0));
        panelBotones.setBackground(FONDO);
        panelBotones.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        panelBotones.setAlignmentX(Component.LEFT_ALIGNMENT);

        btnRegistrar = new JButton("Registrarse");
        btnRegistrar.setFont(FUENTE_BOTON);
        btnRegistrar.setBackground(BOTON);
        btnRegistrar.setForeground(Color.WHITE);
        btnRegistrar.setBorder(new EmptyBorder(10, 0, 10, 0));
        btnRegistrar.setFocusPainted(false);
        btnRegistrar.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btnCancelar = new JButton("Cancelar");
        btnCancelar.setFont(FUENTE_BOTON);
        btnCancelar.setBackground(Color.WHITE);
        btnCancelar.setForeground(TEXTO2);
        btnCancelar.setBorder(BorderFactory.createLineBorder(BORDE, 1));
        btnCancelar.setFocusPainted(false);
        btnCancelar.setCursor(new Cursor(Cursor.HAND_CURSOR));

        panelBotones.add(btnRegistrar);
        panelBotones.add(btnCancelar);
        formulario.add(panelBotones);

        // scroll por si la ventana es pequeña
        JScrollPane scroll = new JScrollPane(formulario);
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(16);

        add(encabezado, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
    }

    private JTextField crearCampo(JPanel panel, String etiqueta){
        JLabel lbl = new JLabel(etiqueta);
        lbl.setFont(FUENTE_LABEL);
        lbl.setForeground(TEXTO);
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);

        JTextField campo = new JTextField();
        campo.setFont(FUENTE_CAMPO);
        campo.setForeground(TEXTO2);
        campo.setBackground(Color.WHITE);
        campo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDE, 1),
                new EmptyBorder(8, 10, 8, 10)));
        campo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        campo.setAlignmentX(Component.LEFT_ALIGNMENT);

        panel.add(lbl);
        panel.add(Box.createVerticalStrut(5));
        panel.add(campo);
        panel.add(Box.createVerticalStrut(12));

        return campo;
    }

    private void configurarEventos(){
        btnRegistrar.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                registrar();
            }
        });

        btnCancelar.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                ventanaAnterior.setVisible(true);
                dispose();
            }
        });
    }

    private void registrar(){
        try{
        String nombre = txtNombre.getText().trim();
        String cedula = txtCedula.getText().trim();
        String correo = txtCorreo.getText().trim();
        String telefono = txtTelefono.getText().trim();
        String direccion = txtDireccion.getText().trim();
        String usuario = txtUsuario.getText().trim();
        String contrasena = new String(txtContrasena.getPassword());

        if(!Usuario.esNombreValido(nombre)){
            JOptionPane.showMessageDialog(this,
                    "El nombre solo puede contener letras y espacios.",
                    "Nombre inválido", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if(!Usuario.esCedulaValida(cedula)){
            JOptionPane.showMessageDialog(this,
                    Usuario.mensajeErrorCedula(cedula),
                    "Cédula inválida", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if(!Usuario.esCorreoValido(correo)){
            JOptionPane.showMessageDialog(this,
                    "El correo debe contener @ y un punto.",
                    "Correo inválido", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if(!esSoloNumeros(telefono) || telefono.length() != 9){
            JOptionPane.showMessageDialog(this,
                    "Ingrese 9 dígitos numéricos sin el 0 inicial.",
                    "Teléfono inválido", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if(!Usuario.esDireccionValida(direccion)){
            JOptionPane.showMessageDialog(this,
                    "La dirección no puede estar vacía.",
                    "Dirección inválida", JOptionPane.ERROR_MESSAGE);
            return;
        }
            if(!Usuario.esNombreUsuarioValido(usuario)){
                JOptionPane.showMessageDialog(this,
                        "El nombre de usuario no puede estar vacío.",
                        "Usuario inválido", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if(!Usuario.esContrasenaValida(contrasena)){
            JOptionPane.showMessageDialog(this,
                    "La contraseña debe tener mínimo 4 caracteres.",
                    "Contraseña inválida", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String telefonoCompleto = "0" + telefono;
        String resultado = gestor.registrarCiudadano(nombre, cedula, correo,
                telefonoCompleto, direccion, usuario, contrasena);

        JOptionPane.showMessageDialog(this, resultado,
                "Registro", JOptionPane.INFORMATION_MESSAGE);

        if(resultado.contains("exitoso")){
            ventanaAnterior.setVisible(true);
            dispose();
        }
    }catch(Exception ex){
            JOptionPane.showMessageDialog(this,
                    "Error al registrar: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private boolean esSoloNumeros(String texto){
        if(texto == null || texto.isBlank()) return false;
        for(int i = 0; i < texto.length(); i++){
            if(!(texto.charAt(i) >= '0' && texto.charAt(i) <= '9')){
                return false;
            }
        }
        return true;
    }
}
