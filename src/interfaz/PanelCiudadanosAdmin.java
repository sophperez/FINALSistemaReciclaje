package interfaz;
import modelo.Usuario;
import negocio.GestorReciclaje;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class PanelCiudadanosAdmin extends JPanel {
    private GestorReciclaje gestor;

    // ======= COMPONENTES =======
    private JTable tabla;
    private DefaultTableModel modeloTabla;
    private JTextField txtCedula;
    private JButton btnDarDeBaja;
    private JButton btnVerRegistro;
    private JButton btnResetear;
    private JLabel lblMensaje;

    public PanelCiudadanosAdmin(GestorReciclaje gestor){
        this.gestor = gestor;
        setBackground(VentanaPrincipal.FONDO);
        construirInterfaz();
    }

    private void construirInterfaz(){
        setLayout(new BorderLayout(0, 14));
        setBorder(new EmptyBorder(20, 24, 20, 24));

        // ======= TABLA DE CIUDADANOS =======
        JLabel lblTitulo = VentanaPrincipal.crearLabel("Ciudadanos registrados");
        lblTitulo.setBorder(new EmptyBorder(0, 0, 8, 0));

        String[] columnas = {"Nombre", "Cédula", "Correo", "Puntos", "Nivel", "Estado"};
        modeloTabla = new DefaultTableModel(columnas, 0){
            public boolean isCellEditable(int r, int c){ return false; }
        };

        tabla = new JTable(modeloTabla);
        tabla.setFont(VentanaPrincipal.FUENTE_CAMPO);
        tabla.setForeground(VentanaPrincipal.TEXTO);
        tabla.setBackground(Color.WHITE);
        tabla.setRowHeight(28);
        tabla.setGridColor(VentanaPrincipal.BORDE);
        tabla.setSelectionBackground(new Color(216, 243, 220));
        tabla.getTableHeader().setBackground(VentanaPrincipal.BOTON);
        tabla.getTableHeader().setForeground(Color.WHITE);
        tabla.getTableHeader().setFont(VentanaPrincipal.FUENTE_LABEL);

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(BorderFactory.createLineBorder(VentanaPrincipal.BORDE, 1));

        JPanel panelTabla = new JPanel(new BorderLayout(0, 8));
        panelTabla.setBackground(VentanaPrincipal.FONDO);
        panelTabla.add(lblTitulo, BorderLayout.NORTH);
        panelTabla.add(scroll, BorderLayout.CENTER);

        // ======= PANEL INFERIOR — ACCIONES =======
        JPanel panelAcciones = new JPanel();
        panelAcciones.setBackground(Color.WHITE);
        panelAcciones.setLayout(new BoxLayout(panelAcciones, BoxLayout.Y_AXIS));
        panelAcciones.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(VentanaPrincipal.BORDE, 1),
                new EmptyBorder(14, 14, 14, 14)));

        JLabel lblAcciones = VentanaPrincipal.crearLabel("Acciones sobre ciudadano");
        lblAcciones.setForeground(VentanaPrincipal.BARRA);
        lblAcciones.setBorder(new EmptyBorder(0, 0, 10, 0));

        JLabel lblCedula = VentanaPrincipal.crearLabel("Cédula del ciudadano");
        txtCedula = VentanaPrincipal.crearCampoTexto();
        txtCedula.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        panelBotones.setBackground(Color.WHITE);
        panelBotones.setAlignmentX(Component.LEFT_ALIGNMENT);

        btnDarDeBaja = VentanaPrincipal.crearBoton("Dar de baja", true);
        btnVerRegistro = VentanaPrincipal.crearBoton("Ver registro completo", false);
        btnResetear = VentanaPrincipal.crearBoton("Resetear contraseña", false);

        panelBotones.add(btnDarDeBaja);
        panelBotones.add(Box.createHorizontalStrut(10));
        panelBotones.add(btnVerRegistro);
        panelBotones.add(Box.createHorizontalStrut(10));
        panelBotones.add(btnResetear);

        lblMensaje = new JLabel(" ");
        lblMensaje.setFont(VentanaPrincipal.FUENTE_SMALL);
        lblMensaje.setForeground(VentanaPrincipal.BOTON);
        lblMensaje.setAlignmentX(Component.LEFT_ALIGNMENT);

        panelAcciones.add(lblAcciones);
        panelAcciones.add(lblCedula);
        panelAcciones.add(Box.createVerticalStrut(5));
        panelAcciones.add(txtCedula);
        panelAcciones.add(Box.createVerticalStrut(12));
        panelAcciones.add(panelBotones);
        panelAcciones.add(Box.createVerticalStrut(8));
        panelAcciones.add(lblMensaje);

        add(panelTabla, BorderLayout.CENTER);
        add(panelAcciones, BorderLayout.SOUTH);

        cargarCiudadanos();
        configurarEventos();
    }

    private void cargarCiudadanos(){
        modeloTabla.setRowCount(0);
        String lista = gestor.listarCiudadanos();
        if(lista.contains("No hay")) return;
        String[] bloques = lista.split("-----------");
        for(String bloque : bloques){
            if(bloque.isBlank()) continue;
            String[] lineas = bloque.split("\n");
            String nombre = ""; String cedula = ""; String correo = "";
            String puntos = ""; String nivel = ""; String estado = "";
            for(String linea : lineas){
                linea = linea.trim();
                if(linea.startsWith("Nombre Completo:"))
                    nombre = linea.replace("Nombre Completo:", "").trim();
                else if(linea.startsWith("Cédula:"))
                    cedula = linea.replace("Cédula:", "").trim();
                else if(linea.startsWith("Correo:"))
                    correo = linea.replace("Correo:", "").trim();
                else if(linea.startsWith("Puntos acumulados:"))
                    puntos = linea.replace("Puntos acumulados:", "").trim();
                else if(linea.startsWith("Nivel:"))
                    nivel = linea.replace("Nivel:", "").trim();
                else if(linea.startsWith("Estado:"))
                    estado = linea.replace("Estado:", "").trim();
            }
            if(!nombre.isBlank()){
                modeloTabla.addRow(new Object[]{nombre, cedula, correo, puntos, nivel, estado});
            }
        }
    }

    private void configurarEventos(){
        // al hacer clic en una fila rellena la cédula automáticamente
        tabla.getSelectionModel().addListSelectionListener(e -> {
            if(!e.getValueIsAdjusting() && tabla.getSelectedRow() != -1){
                String cedula = (String) modeloTabla.getValueAt(
                        tabla.getSelectedRow(), 1);
                txtCedula.setText(cedula);
            }
        });

        btnDarDeBaja.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                darDeBaja();
            }
        });

        btnVerRegistro.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                verRegistro();
            }
        });

        btnResetear.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                resetearContrasena();
            }
        });
    }

    private void darDeBaja(){
        String cedula = txtCedula.getText().trim();
        if(!Usuario.esCedulaValida(cedula)){
            JOptionPane.showMessageDialog(this,
                    Usuario.mensajeErrorCedula(cedula),
                    "Cédula inválida", JOptionPane.ERROR_MESSAGE);
            return;
        }
        try {
            int confirmacion = JOptionPane.showConfirmDialog(this,
                    "¿Está seguro de dar de baja al ciudadano con cédula " + cedula + "?",
                    "Confirmar baja",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE);
            if(confirmacion == JOptionPane.YES_OPTION){
                String resultado = gestor.darDeBaja(cedula);
                lblMensaje.setText(resultado);
                if(resultado.contains("baja")){
                    txtCedula.setText("");
                    cargarCiudadanos();
                }
            }
        } catch(Exception ex){
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void verRegistro(){
        String cedula = txtCedula.getText().trim();
        if(!Usuario.esCedulaValida(cedula)){
            JOptionPane.showMessageDialog(this,
                    Usuario.mensajeErrorCedula(cedula),
                    "Cédula inválida", JOptionPane.ERROR_MESSAGE);
            return;
        }
        try {
            String registro = gestor.consultarRegistroCompletoUsuario(cedula);
            JTextArea txtArea = new JTextArea(registro);
            txtArea.setFont(VentanaPrincipal.FUENTE_CAMPO);
            txtArea.setEditable(false);
            txtArea.setLineWrap(true);
            txtArea.setWrapStyleWord(true);
            JScrollPane scroll = new JScrollPane(txtArea);
            scroll.setPreferredSize(new Dimension(500, 350));
            JOptionPane.showMessageDialog(this, scroll,
                    "Registro completo del ciudadano",
                    JOptionPane.INFORMATION_MESSAGE);
        } catch(Exception ex){
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void resetearContrasena(){
        String cedula = txtCedula.getText().trim();
        if(!Usuario.esCedulaValida(cedula)){
            JOptionPane.showMessageDialog(this,
                    Usuario.mensajeErrorCedula(cedula),
                    "Cédula inválida", JOptionPane.ERROR_MESSAGE);
            return;
        }
        try {
            int confirmacion = JOptionPane.showConfirmDialog(this,
                    "¿Resetear la contraseña del ciudadano con cédula " + cedula + "?\n" +
                            "La nueva contraseña será su número de cédula.",
                    "Confirmar reseteo",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE);
            if(confirmacion == JOptionPane.YES_OPTION){
                String resultado = gestor.resetearContrasena(cedula);
                JOptionPane.showMessageDialog(this,
                        resultado + "\nLa nueva contraseña es: " + cedula,
                        "Contraseña restablecida",
                        JOptionPane.INFORMATION_MESSAGE);
                txtCedula.setText("");
            }
        } catch(Exception ex){
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
