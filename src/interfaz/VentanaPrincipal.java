package interfaz;
import negocio.GestorReciclaje;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.event.ChangeListener;
import javax.swing.event.ChangeEvent;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class VentanaPrincipal extends JFrame {

    private GestorReciclaje gestor;
    private String rol;

    // ======= COLORES =======
    static final Color BARRA = new Color(27, 94, 32);
    static final Color BOTON = new Color(46, 125, 50);
    static final Color FONDO = new Color(248, 250, 248);
    static final Color BORDE = new Color(200, 230, 201);
    static final Color TEXTO = new Color(38, 50, 56);
    static final Color TEXTO2 = new Color(84, 110, 122);

    // ======= FUENTES =======
    static final Font FUENTE_TITULO = new Font("Arial", Font.BOLD, 14);
    static final Font FUENTE_LABEL = new Font("Arial", Font.BOLD, 12);
    static final Font FUENTE_CAMPO = new Font("Arial", Font.PLAIN, 12);
    static final Font FUENTE_BOTON = new Font("Arial", Font.BOLD, 12);
    static final Font FUENTE_SMALL = new Font("Arial", Font.PLAIN, 11);

    private JButton btnCerrarSesion;
    private JTabbedPane pestanas;

    public VentanaPrincipal(GestorReciclaje gestor, String rol) {
        this.gestor = gestor;
        this.rol = rol;
        inicializarVentana();
        construirInterfaz();
        configurarEventos();
    }

    private void inicializarVentana() {
        setTitle("Sistema de Reciclaje y Recompensas");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(true);
        getContentPane().setBackground(FONDO);
    }
    
    private void construirInterfaz() {
        setLayout(new BorderLayout());

        // ======= ENCABEZADO =======
        JPanel encabezado = new JPanel(new BorderLayout());
        encabezado.setBackground(BARRA);
        encabezado.setBorder(new EmptyBorder(12, 20, 12, 20));

        String textoTitulo;
        if (rol.equals("CIUDADANO")) {
            textoTitulo = "Bienvenida, " +
                    gestor.getCiudadanoActivo().getNombreCompleto();
        } else {
            textoTitulo = "Administrador";
        }

        JLabel lblTitulo = new JLabel(textoTitulo);
        lblTitulo.setFont(FUENTE_TITULO);
        lblTitulo.setForeground(Color.WHITE);

        btnCerrarSesion = new JButton("Cerrar sesión");
        btnCerrarSesion.setFont(FUENTE_BOTON);
        btnCerrarSesion.setBackground(Color.WHITE);
        btnCerrarSesion.setForeground(BARRA);
        btnCerrarSesion.setBorder(new EmptyBorder(6, 14, 6, 14));
        btnCerrarSesion.setFocusPainted(false);
        btnCerrarSesion.setCursor(new Cursor(Cursor.HAND_CURSOR));

        encabezado.add(lblTitulo, BorderLayout.WEST);
        encabezado.add(btnCerrarSesion, BorderLayout.EAST);

        // ======= PESTAÑAS =======
        pestanas = new JTabbedPane();
        pestanas.setBackground(FONDO);
        pestanas.setFont(FUENTE_LABEL);
        pestanas.setForeground(TEXTO);
        UIManager.put("TabbedPane.selected", new Color(216, 243, 220));
        UIManager.put("TabbedPane.background", FONDO);

        if (rol.equals("CIUDADANO")) {
            construirPestanasCiudadano();
        } else {
            construirPestanasAdministrador();
        }

        add(encabezado, BorderLayout.NORTH);
        add(pestanas, BorderLayout.CENTER);
    }

    private void construirPestanasCiudadano(){
        pestanas.addTab("Perfil", new VentanaPerfil(gestor));
        pestanas.addTab("Entregas", new VentanaEntrega(gestor));
        pestanas.addTab("Recompensas", new VentanaRecompensas(gestor, "CIUDADANO"));
        pestanas.addTab("Canjes", new VentanaCanjes(gestor));

        pestanas.addChangeListener(e -> {
            if(pestanas.getSelectedIndex() == 0){
                pestanas.setComponentAt(0, new VentanaPerfil(gestor));
            }
        });
    }

    private void construirPestanasAdministrador() {
        pestanas.addTab("Ciudadanos",
                new PanelCiudadanosAdmin(gestor));
        pestanas.addTab("Entregas",
                new VentanaEntrega(gestor, "ADMINISTRADOR"));
        pestanas.addTab("Recompensas",
                new VentanaRecompensas(gestor, "ADMINISTRADOR"));
        pestanas.addTab("Reportes",
                new VentanaReportes(gestor));
    }

    private void configurarEventos() {
        btnCerrarSesion.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int confirmacion = JOptionPane.showConfirmDialog(
                        VentanaPrincipal.this,
                        "¿Desea cerrar sesión?",
                        "Cerrar sesión",
                        JOptionPane.YES_NO_OPTION);
                if (confirmacion == JOptionPane.YES_OPTION) {
                    gestor.cerrarSesion();
                    VentanaLogin login = new VentanaLogin(gestor);
                    login.setVisible(true);
                    dispose();
                }
            }
        });
    }

    // ======= PANEL PERFIL CIUDADANO =======
    static JPanel crearPanelPerfil(GestorReciclaje gestor){
        JPanel panel = new JPanel();
        panel.setBackground(FONDO);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(new EmptyBorder(20, 24, 20, 24));
        //tarjetas puntos y nivel
        try {
            JPanel tarjetas = new JPanel(new GridLayout(1, 2, 12, 0));
            tarjetas.setBackground(FONDO);
            tarjetas.setMaximumSize(new Dimension(Integer.MAX_VALUE, 90));
            tarjetas.setAlignmentX(Component.LEFT_ALIGNMENT);

            JPanel tarjetaPuntos = crearTarjeta("PUNTOS ACUMULADOS",
                    String.valueOf(gestor.getCiudadanoActivo().getPuntos()));
            JPanel tarjetaNivel = crearTarjeta("NIVEL",
                    gestor.getCiudadanoActivo().getNivel());

            tarjetas.add(tarjetaPuntos);
            tarjetas.add(tarjetaNivel);

            //datos personales
            JPanel datos = new JPanel();
            datos.setBackground(Color.WHITE);
            datos.setLayout(new BoxLayout(datos, BoxLayout.Y_AXIS));
            datos.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(BORDE, 1),
                    new EmptyBorder(16, 16, 16, 16)));
            datos.setAlignmentX(Component.LEFT_ALIGNMENT);

            String info = gestor.consultarPerfil(
                    gestor.getCiudadanoActivo().getCedula());
            JTextArea txtInfo = new JTextArea(info);
            txtInfo.setFont(FUENTE_CAMPO);
            txtInfo.setForeground(TEXTO);
            txtInfo.setBackground(Color.WHITE);
            txtInfo.setEditable(false);
            txtInfo.setBorder(null);
            datos.add(txtInfo);

            panel.add(tarjetas);
            panel.add(Box.createVerticalStrut(14));
            panel.add(datos);

        } catch(Exception ex){
            JPanel error = new JPanel();
            error.setBackground(FONDO);
            JLabel lblError = new JLabel("Error al cargar perfil: " + ex.getMessage());
            lblError.setForeground(TEXTO2);
            error.add(lblError);
            panel.add(error);
        }

        return panel;
    }

    static JPanel crearTarjeta(String titulo, String valor) {
        JPanel tarjeta = new JPanel();
        tarjeta.setBackground(Color.WHITE);
        tarjeta.setLayout(new BoxLayout(tarjeta, BoxLayout.Y_AXIS));
        tarjeta.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDE, 1),
                new EmptyBorder(14, 16, 14, 16)));

        JLabel lblTitulo = new JLabel(titulo);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 11));
        lblTitulo.setForeground(TEXTO2);
        lblTitulo.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblValor = new JLabel(valor);
        lblValor.setFont(new Font("Arial", Font.BOLD, 28));
        lblValor.setForeground(BARRA);
        lblValor.setAlignmentX(Component.LEFT_ALIGNMENT);

        tarjeta.add(lblTitulo);
        tarjeta.add(Box.createVerticalStrut(6));
        tarjeta.add(lblValor);

        return tarjeta;
    }

    static JButton crearBoton(String texto, boolean principal) {
        JButton btn = new JButton(texto);
        btn.setFont(FUENTE_BOTON);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        if (principal) {
            btn.setBackground(BOTON);
            btn.setForeground(Color.WHITE);
            btn.setBorder(new EmptyBorder(9, 16, 9, 16));
        } else {
            btn.setBackground(Color.WHITE);
            btn.setForeground(BOTON);
            btn.setBorder(BorderFactory.createLineBorder(BOTON, 1));
        }
        return btn;
    }

    static JTextField crearCampoTexto() {
        JTextField campo = new JTextField();
        campo.setFont(FUENTE_CAMPO);
        campo.setForeground(TEXTO2);
        campo.setBackground(Color.WHITE);
        campo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDE, 1),
                new EmptyBorder(7, 10, 7, 10)));
        campo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        return campo;
    }

    static JLabel crearLabel(String texto) {
        JLabel lbl = new JLabel(texto);
        lbl.setFont(FUENTE_LABEL);
        lbl.setForeground(TEXTO);
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        return lbl;
    }
}
