package interfaz;
import negocio.GestorReciclaje;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class VentanaCanjes extends JPanel {
    private GestorReciclaje gestor;

    // ======= COMPONENTES =======
    private JTable tablaCatalogo;
    private DefaultTableModel modeloCatalogo;
    private JTable tablaCanjes;
    private DefaultTableModel modeloCanjes;
    private JTextField txtIdRecompensa;
    private JButton btnCanjear;
    private JLabel lblMensaje;

    public VentanaCanjes(GestorReciclaje gestor){
        this.gestor = gestor;
        setBackground(VentanaPrincipal.FONDO);
        construirInterfaz();
    }

    private void construirInterfaz(){
        setLayout(new BorderLayout(0, 14));
        setBorder(new EmptyBorder(20, 24, 20, 24));

        // ======= PANEL SUPERIOR — REALIZAR CANJE =======
        JPanel panelCanje = new JPanel();
        panelCanje.setBackground(Color.WHITE);
        panelCanje.setLayout(new BoxLayout(panelCanje, BoxLayout.Y_AXIS));
        panelCanje.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(VentanaPrincipal.BORDE, 1),
                new EmptyBorder(14, 14, 14, 14)));

        JLabel lblTituloCanje = VentanaPrincipal.crearLabel("Realizar canje");
        lblTituloCanje.setForeground(VentanaPrincipal.BARRA);

        JLabel lblCatalogo = VentanaPrincipal.crearLabel("Recompensas disponibles");

        String[] columnasCat = {"ID", "Nombre", "Puntos requeridos", "Disponibilidad"};
        modeloCatalogo = new DefaultTableModel(columnasCat, 0){
            public boolean isCellEditable(int r, int c){ return false; }
        };

        tablaCatalogo = crearTabla(modeloCatalogo);
        tablaCatalogo.setPreferredScrollableViewportSize(new Dimension(0, 100));

        JScrollPane scrollCatalogo = new JScrollPane(tablaCatalogo);
        scrollCatalogo.setBorder(BorderFactory.createLineBorder(VentanaPrincipal.BORDE, 1));
        scrollCatalogo.setAlignmentX(Component.LEFT_ALIGNMENT);
        scrollCatalogo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 120));

        JPanel panelSeleccion = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        panelSeleccion.setBackground(Color.WHITE);
        panelSeleccion.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblId = new JLabel("ID de recompensa: ");
        lblId.setFont(VentanaPrincipal.FUENTE_LABEL);
        lblId.setForeground(VentanaPrincipal.TEXTO);

        txtIdRecompensa = new JTextField(8);
        txtIdRecompensa.setFont(VentanaPrincipal.FUENTE_CAMPO);
        txtIdRecompensa.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(VentanaPrincipal.BORDE, 1),
                new EmptyBorder(6, 8, 6, 8)));

        btnCanjear = VentanaPrincipal.crearBoton("Realizar canje", true);

        panelSeleccion.add(lblId);
        panelSeleccion.add(Box.createHorizontalStrut(8));
        panelSeleccion.add(txtIdRecompensa);
        panelSeleccion.add(Box.createHorizontalStrut(10));
        panelSeleccion.add(btnCanjear);

        lblMensaje = new JLabel(" ");
        lblMensaje.setFont(VentanaPrincipal.FUENTE_SMALL);
        lblMensaje.setForeground(VentanaPrincipal.BOTON);
        lblMensaje.setAlignmentX(Component.LEFT_ALIGNMENT);

        panelCanje.add(lblTituloCanje);
        panelCanje.add(Box.createVerticalStrut(10));
        panelCanje.add(lblCatalogo);
        panelCanje.add(Box.createVerticalStrut(6));
        panelCanje.add(scrollCatalogo);
        panelCanje.add(Box.createVerticalStrut(12));
        panelCanje.add(panelSeleccion);
        panelCanje.add(Box.createVerticalStrut(6));
        panelCanje.add(lblMensaje);

        // ======= PANEL INFERIOR — HISTORIAL DE CANJES =======
        JPanel panelHistorial = new JPanel(new BorderLayout(0, 8));
        panelHistorial.setBackground(VentanaPrincipal.FONDO);

        JLabel lblHistorial = VentanaPrincipal.crearLabel("Mis canjes realizados");

        String[] columnasCanjes = {"ID", "Recompensa", "Fecha", "Puntos descontados"};
        modeloCanjes = new DefaultTableModel(columnasCanjes, 0){
            public boolean isCellEditable(int r, int c){ return false; }
        };

        tablaCanjes = crearTabla(modeloCanjes);
        JScrollPane scrollCanjes = new JScrollPane(tablaCanjes);
        scrollCanjes.setBorder(BorderFactory.createLineBorder(VentanaPrincipal.BORDE, 1));

        panelHistorial.add(lblHistorial, BorderLayout.NORTH);
        panelHistorial.add(scrollCanjes, BorderLayout.CENTER);

        add(panelCanje, BorderLayout.NORTH);
        add(panelHistorial, BorderLayout.CENTER);

        cargarCatalogo();
        cargarHistorialCanjes();
        configurarEventos();
    }

    private JTable crearTabla(DefaultTableModel modelo){
        JTable tabla = new JTable(modelo);
        tabla.setFont(VentanaPrincipal.FUENTE_CAMPO);
        tabla.setForeground(VentanaPrincipal.TEXTO);
        tabla.setBackground(Color.WHITE);
        tabla.setRowHeight(28);
        tabla.setGridColor(VentanaPrincipal.BORDE);
        tabla.setSelectionBackground(new Color(216, 243, 220));
        tabla.getTableHeader().setBackground(VentanaPrincipal.BOTON);
        tabla.getTableHeader().setForeground(Color.WHITE);
        tabla.getTableHeader().setFont(VentanaPrincipal.FUENTE_LABEL);
        return tabla;
    }

    private void cargarCatalogo(){
        modeloCatalogo.setRowCount(0);
        String catalogo = gestor.consultarCatalogo();
        if(catalogo.contains("No hay")) return;
        String[] lineas = catalogo.split("\n");
        int id = 0; String nombre = ""; String puntos = ""; String disp = "";
        for(String linea : lineas){
            if(linea.startsWith("ID recompensa:"))
                id = Integer.parseInt(linea.replace("ID recompensa:", "").trim());
            else if(linea.startsWith("Nombre:"))
                nombre = linea.replace("Nombre:", "").trim();
            else if(linea.startsWith("Puntos requeridos:"))
                puntos = linea.replace("Puntos requeridos:", "").trim();
            else if(linea.startsWith("Disponibilidad:")){
                disp = linea.replace("Disponibilidad:", "").trim();
                if(disp.equals("DISPONIBLE")){
                    modeloCatalogo.addRow(new Object[]{id, nombre, puntos, disp});
                }
            }
        }
    }

    private void cargarHistorialCanjes(){
        try {
            modeloCanjes.setRowCount(0);
            String cedula = gestor.getCiudadanoActivo().getCedula();
            String historial = gestor.consultarHistorialCanjesCiudadano(cedula);
            if(historial.contains("No hay")) return;
            String[] lineas = historial.split("\n");
            int id = 0; String recompensa = ""; String fecha = ""; String puntos = "";
            for(String linea : lineas){
                if(linea.startsWith("ID canje:"))
                    id = Integer.parseInt(linea.replace("ID canje:", "").trim());
                else if(linea.startsWith("Recompensa:"))
                    recompensa = linea.replace("Recompensa:", "").trim();
                else if(linea.startsWith("Fecha:"))
                    fecha = linea.replace("Fecha:", "").trim();
                else if(linea.startsWith("Puntos descontados:")){
                    puntos = linea.replace("Puntos descontados:", "").trim();
                    modeloCanjes.addRow(new Object[]{id, recompensa, fecha, puntos});
                }
            }
        } catch(Exception ex){
            JOptionPane.showMessageDialog(this,
                    "Error al cargar historial de canjes: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void configurarEventos(){
        btnCanjear.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                realizarCanje();
            }
        });
    }

    private void realizarCanje(){
        String idStr = txtIdRecompensa.getText().trim();

        if(!esEntero(idStr)){
            JOptionPane.showMessageDialog(this,
                    "El ID debe ser un número entero.",
                    "ID inválido", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            String cedula = gestor.getCiudadanoActivo().getCedula();
            String resultado = gestor.realizarCanje(cedula, Integer.parseInt(idStr));
            lblMensaje.setText(resultado);

            if(resultado.contains("exitosamente")){
                txtIdRecompensa.setText("");
                cargarCatalogo();
                cargarHistorialCanjes();
            }
        } catch(Exception ex){
            JOptionPane.showMessageDialog(this,
                    "Error al realizar el canje: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private boolean esEntero(String texto){
        if(texto == null || texto.isBlank()) return false;
        for(int i = 0; i < texto.length(); i++){
            if(!(texto.charAt(i) >= '0' && texto.charAt(i) <= '9')) return false;
        }
        return true;
    }
}
