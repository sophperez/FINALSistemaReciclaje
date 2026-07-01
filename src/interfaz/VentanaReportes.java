package interfaz;
import negocio.GestorReciclaje;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class VentanaReportes extends JPanel {
    private GestorReciclaje gestor;

    // ======= COMPONENTES =======
    private JTextArea txtReporte;
    private JTable tablaCanjes;
    private DefaultTableModel modeloCanjes;
    private JButton btnReporte;
    private JButton btnHistorialCanjes;
    private JButton btnMaterialPorTipo;
    private JTextField txtBuscarCedulaCanjes;
    private JButton btnBuscarCanjes;
    private JButton btnVerTodosCanjes;
    private JPanel panelFiltroCanjes;

    public VentanaReportes(GestorReciclaje gestor){
        this.gestor = gestor;
        setBackground(VentanaPrincipal.FONDO);
        construirInterfaz();
    }

    private void construirInterfaz(){
        setLayout(new BorderLayout(0, 14));
        setBorder(new EmptyBorder(20, 24, 20, 24));

        // ======= PANEL IZQUIERDO — BOTONES =======
        JPanel panelBotones = new JPanel();
        panelBotones.setBackground(Color.WHITE);
        panelBotones.setLayout(new BoxLayout(panelBotones, BoxLayout.Y_AXIS));
        panelBotones.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(VentanaPrincipal.BORDE, 1),
                new EmptyBorder(16, 16, 16, 16)));
        panelBotones.setPreferredSize(new Dimension(220, 0));

        JLabel lblTitulo = VentanaPrincipal.crearLabel("Reportes del sistema");
        lblTitulo.setForeground(VentanaPrincipal.BARRA);
        lblTitulo.setBorder(new EmptyBorder(0, 0, 12, 0));

        btnReporte = VentanaPrincipal.crearBoton("Reporte general", true);
        btnReporte.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnReporte.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));

        btnMaterialPorTipo = VentanaPrincipal.crearBoton("Material por tipo", false);
        btnMaterialPorTipo.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnMaterialPorTipo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));

        btnHistorialCanjes = VentanaPrincipal.crearBoton("Historial de canjes", false);
        btnHistorialCanjes.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnHistorialCanjes.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));

        panelBotones.add(lblTitulo);
        panelBotones.add(btnReporte);
        panelBotones.add(Box.createVerticalStrut(10));
        panelBotones.add(btnMaterialPorTipo);
        panelBotones.add(Box.createVerticalStrut(10));
        panelBotones.add(btnHistorialCanjes);

        // ======= PANEL DERECHO — RESULTADO =======
        JPanel panelResultado = new JPanel(new BorderLayout(0, 10));
        panelResultado.setBackground(VentanaPrincipal.FONDO);

        txtReporte = new JTextArea();
        txtReporte.setFont(VentanaPrincipal.FUENTE_CAMPO);
        txtReporte.setForeground(VentanaPrincipal.TEXTO);
        txtReporte.setBackground(Color.WHITE);
        txtReporte.setEditable(false);
        txtReporte.setBorder(new EmptyBorder(12, 12, 12, 12));
        txtReporte.setLineWrap(true);
        txtReporte.setWrapStyleWord(true);

        JScrollPane scrollReporte = new JScrollPane(txtReporte);
        scrollReporte.setBorder(BorderFactory.createLineBorder(VentanaPrincipal.BORDE, 1));

        String[] columnas = {"ID", "Ciudadano", "Recompensa", "Fecha", "Puntos desc."};
        modeloCanjes = new DefaultTableModel(columnas, 0){
            public boolean isCellEditable(int r, int c){ return false; }
        };

        tablaCanjes = new JTable(modeloCanjes);
        tablaCanjes.setFont(VentanaPrincipal.FUENTE_CAMPO);
        tablaCanjes.setForeground(VentanaPrincipal.TEXTO);
        tablaCanjes.setBackground(Color.WHITE);
        tablaCanjes.setRowHeight(28);
        tablaCanjes.setGridColor(VentanaPrincipal.BORDE);
        tablaCanjes.setSelectionBackground(new Color(216, 243, 220));
        tablaCanjes.getTableHeader().setBackground(VentanaPrincipal.BOTON);
        tablaCanjes.getTableHeader().setForeground(Color.WHITE);
        tablaCanjes.getTableHeader().setFont(VentanaPrincipal.FUENTE_LABEL);

        JScrollPane scrollCanjes = new JScrollPane(tablaCanjes);
        scrollCanjes.setBorder(BorderFactory.createLineBorder(VentanaPrincipal.BORDE, 1));
        scrollCanjes.setVisible(false);

        // ======= PANEL FILTRO CANJES =======
        panelFiltroCanjes = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        panelFiltroCanjes.setBackground(VentanaPrincipal.FONDO);
        panelFiltroCanjes.setBorder(new EmptyBorder(8, 0, 4, 0));

        JLabel lblFiltro = VentanaPrincipal.crearLabel("Filtrar por cédula: ");
        txtBuscarCedulaCanjes = VentanaPrincipal.crearCampoTexto();
        txtBuscarCedulaCanjes.setPreferredSize(new Dimension(180, 36));
        txtBuscarCedulaCanjes.setMaximumSize(new Dimension(180, 36));
        btnBuscarCanjes = VentanaPrincipal.crearBoton("Buscar", true);
        btnVerTodosCanjes = VentanaPrincipal.crearBoton("Ver todos", false);

        panelFiltroCanjes.add(lblFiltro);
        panelFiltroCanjes.add(Box.createHorizontalStrut(8));
        panelFiltroCanjes.add(txtBuscarCedulaCanjes);
        panelFiltroCanjes.add(Box.createHorizontalStrut(8));
        panelFiltroCanjes.add(btnBuscarCanjes);
        panelFiltroCanjes.add(Box.createHorizontalStrut(8));
        panelFiltroCanjes.add(btnVerTodosCanjes);
        panelFiltroCanjes.setVisible(false);

        JPanel panelSur = new JPanel(new BorderLayout());
        panelSur.setBackground(VentanaPrincipal.FONDO);
        panelSur.add(panelFiltroCanjes, BorderLayout.NORTH);
        panelSur.add(scrollCanjes, BorderLayout.CENTER);

        panelResultado.add(scrollReporte, BorderLayout.CENTER);
        panelResultado.add(panelSur, BorderLayout.SOUTH);

        add(panelBotones, BorderLayout.WEST);
        add(panelResultado, BorderLayout.CENTER);

        configurarEventos(scrollReporte, scrollCanjes);
    }

    private void configurarEventos(JScrollPane scrollReporte, JScrollPane scrollCanjes){
        btnReporte.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                scrollReporte.setVisible(true);
                scrollCanjes.setVisible(false);
                panelFiltroCanjes.setVisible(false);
                txtReporte.setText(gestor.generarReporte());
                txtReporte.setCaretPosition(0);
            }
        });

        btnMaterialPorTipo.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                scrollReporte.setVisible(true);
                scrollCanjes.setVisible(false);
                panelFiltroCanjes.setVisible(false);
                txtReporte.setText(gestor.reporteMaterialPorTipo());
                txtReporte.setCaretPosition(0);
            }
        });

        btnHistorialCanjes.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                scrollReporte.setVisible(false);
                scrollCanjes.setVisible(true);
                panelFiltroCanjes.setVisible(true);
                txtBuscarCedulaCanjes.setText("");
                cargarHistorialCanjes();
            }
        });

        btnBuscarCanjes.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                buscarCanjesPorCedula();
            }
        });

        btnVerTodosCanjes.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                txtBuscarCedulaCanjes.setText("");
                cargarHistorialCanjes();
            }
        });
    }

    private void cargarHistorialCanjes(){
        modeloCanjes.setRowCount(0);
        String historial = gestor.consultarHistorialCanjesGeneral();
        if(historial.contains("No hay")) return;
        String[] lineas = historial.split("\n");
        int id = 0; String ciudadano = ""; String recompensa = "";
        String fecha = ""; String puntos = "";
        for(String linea : lineas){
            if(linea.startsWith("ID canje:"))
                id = Integer.parseInt(linea.replace("ID canje:", "").trim());
            else if(linea.startsWith("Ciudadano:"))
                ciudadano = linea.replace("Ciudadano:", "").trim();
            else if(linea.startsWith("Recompensa:"))
                recompensa = linea.replace("Recompensa:", "").trim();
            else if(linea.startsWith("Fecha:"))
                fecha = linea.replace("Fecha:", "").trim();
            else if(linea.startsWith("Puntos descontados:")){
                puntos = linea.replace("Puntos descontados:", "").trim();
                modeloCanjes.addRow(new Object[]{id, ciudadano, recompensa, fecha, puntos});
            }
        }
    }

    private void buscarCanjesPorCedula(){
        String cedula = txtBuscarCedulaCanjes.getText().trim();
        if(cedula.isEmpty() || cedula.length() != 10){
            JOptionPane.showMessageDialog(this,
                    "La cédula debe tener exactamente 10 dígitos numéricos.",
                    "Cédula inválida", JOptionPane.ERROR_MESSAGE);
            return;
        }
        try {
            modeloCanjes.setRowCount(0);
            String historial = gestor.consultarHistorialCanjesCiudadano(cedula);
            if(historial.contains("No hay")){
                JOptionPane.showMessageDialog(this,
                        "No se encontraron canjes para esa cédula.",
                        "Sin resultados", JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            String[] lineas = historial.split("\n");
            int id = 0; String ciudadano = ""; String recompensa = "";
            String fecha = ""; String puntos = "";
            for(String linea : lineas){
                if(linea.startsWith("ID canje:"))
                    id = Integer.parseInt(linea.replace("ID canje:", "").trim());
                else if(linea.startsWith("Ciudadano:"))
                    ciudadano = linea.replace("Ciudadano:", "").trim();
                else if(linea.startsWith("Recompensa:"))
                    recompensa = linea.replace("Recompensa:", "").trim();
                else if(linea.startsWith("Fecha:"))
                    fecha = linea.replace("Fecha:", "").trim();
                else if(linea.startsWith("Puntos descontados:")){
                    puntos = linea.replace("Puntos descontados:", "").trim();
                    modeloCanjes.addRow(new Object[]{id, ciudadano, recompensa, fecha, puntos});
                }
            }
        } catch(Exception ex){
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
