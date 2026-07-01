package interfaz;
import modelo.Material;
import negocio.GestorReciclaje;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class VentanaEntrega extends JPanel {
    private GestorReciclaje gestor;
    private String[] tiposMaterial = {"PLÁSTICO", "VIDRIO", "PAPEL", "METAL", "ELECTRÓNICO"};

    private JComboBox<String> cmbMaterial;
    private JTextField txtPeso;
    private JTextField txtCedulaAdmin;
    private JButton btnRegistrar;
    private JButton btnImpacto;
    private JTable tabla;
    private DefaultTableModel modeloTabla;
    private JLabel lblMensaje;
    private String rol;
    private JTextField txtBuscarCedula;
    private JButton btnBuscar;
    private JButton btnVerTodos;

    public VentanaEntrega(GestorReciclaje gestor){
        this.gestor = gestor;
        this.rol = "CIUDADANO";
        setBackground(VentanaPrincipal.FONDO);
        construirInterfaz();
    }

    public VentanaEntrega(GestorReciclaje gestor, String rol){
        this.gestor = gestor;
        this.rol = rol;
        setBackground(VentanaPrincipal.FONDO);
        construirInterfaz();
    }

    private void construirInterfaz(){
        setLayout(new BorderLayout(0, 0));
        setBorder(new EmptyBorder(20, 24, 20, 24));

        JPanel panelFormulario = new JPanel();
        panelFormulario.setBackground(Color.WHITE);
        panelFormulario.setLayout(new BoxLayout(panelFormulario, BoxLayout.Y_AXIS));
        panelFormulario.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(VentanaPrincipal.BORDE, 1),
                new EmptyBorder(16, 16, 16, 16)));

        if(rol.equals("ADMINISTRADOR")){
            JLabel lblCedula = VentanaPrincipal.crearLabel("Cédula del ciudadano");
            txtCedulaAdmin = VentanaPrincipal.crearCampoTexto();
            txtCedulaAdmin.setAlignmentX(Component.LEFT_ALIGNMENT);
            panelFormulario.add(lblCedula);
            panelFormulario.add(Box.createVerticalStrut(5));
            panelFormulario.add(txtCedulaAdmin);
            panelFormulario.add(Box.createVerticalStrut(12));
        }

        JLabel lblMaterial = VentanaPrincipal.crearLabel("Tipo de material");
        cmbMaterial = new JComboBox<>(tiposMaterial);
        cmbMaterial.setFont(VentanaPrincipal.FUENTE_CAMPO);
        cmbMaterial.setBackground(Color.WHITE);
        cmbMaterial.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        cmbMaterial.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblPeso = VentanaPrincipal.crearLabel("Peso en kg");
        txtPeso = VentanaPrincipal.crearCampoTexto();
        txtPeso.setAlignmentX(Component.LEFT_ALIGNMENT);

        lblMensaje = new JLabel(" ");
        lblMensaje.setFont(VentanaPrincipal.FUENTE_SMALL);
        lblMensaje.setForeground(VentanaPrincipal.BOTON);
        lblMensaje.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        panelBotones.setBackground(Color.WHITE);
        panelBotones.setAlignmentX(Component.LEFT_ALIGNMENT);

        btnRegistrar = VentanaPrincipal.crearBoton("Registrar entrega", true);
        btnImpacto = VentanaPrincipal.crearBoton("Ver impacto ambiental", false);

        panelBotones.add(btnRegistrar);
        panelBotones.add(Box.createHorizontalStrut(10));
        panelBotones.add(btnImpacto);

        panelFormulario.add(lblMaterial);
        panelFormulario.add(Box.createVerticalStrut(5));
        panelFormulario.add(cmbMaterial);
        panelFormulario.add(Box.createVerticalStrut(12));
        panelFormulario.add(lblPeso);
        panelFormulario.add(Box.createVerticalStrut(5));
        panelFormulario.add(txtPeso);
        panelFormulario.add(Box.createVerticalStrut(12));
        panelFormulario.add(panelBotones);
        panelFormulario.add(Box.createVerticalStrut(8));
        panelFormulario.add(lblMensaje);

        JPanel panelHistorial = new JPanel(new BorderLayout());
        panelHistorial.setBackground(VentanaPrincipal.FONDO);
        panelHistorial.setBorder(new EmptyBorder(14, 0, 0, 0));

        JLabel lblHistorial = VentanaPrincipal.crearLabel("Historial de entregas");
        lblHistorial.setBorder(new EmptyBorder(0, 0, 8, 0));

        String[] columnas = rol.equals("ADMINISTRADOR")
                ? new String[]{"ID", "Ciudadano", "Material", "Peso (kg)", "Fecha", "Puntos"}
                : new String[]{"ID", "Material", "Peso (kg)", "Fecha", "Puntos"};
        modeloTabla = new DefaultTableModel(columnas, 0){
            public boolean isCellEditable(int row, int col){ return false; }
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

        if(rol.equals("ADMINISTRADOR")){
            JPanel panelBusqueda = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
            panelBusqueda.setBackground(VentanaPrincipal.FONDO);
            panelBusqueda.setBorder(new EmptyBorder(0, 0, 8, 0));

            JLabel lblBuscar = VentanaPrincipal.crearLabel("Filtrar por cédula: ");
            txtBuscarCedula = VentanaPrincipal.crearCampoTexto();
            txtBuscarCedula.setPreferredSize(new Dimension(180, 36));
            txtBuscarCedula.setMaximumSize(new Dimension(180, 36));
            btnBuscar = VentanaPrincipal.crearBoton("Buscar", true);
            btnVerTodos = VentanaPrincipal.crearBoton("Ver todos", false);

            panelBusqueda.add(lblBuscar);
            panelBusqueda.add(Box.createHorizontalStrut(8));
            panelBusqueda.add(txtBuscarCedula);
            panelBusqueda.add(Box.createHorizontalStrut(8));
            panelBusqueda.add(btnBuscar);
            panelBusqueda.add(Box.createHorizontalStrut(8));
            panelBusqueda.add(btnVerTodos);

            JPanel panelNorte = new JPanel(new BorderLayout());
            panelNorte.setBackground(VentanaPrincipal.FONDO);
            panelNorte.add(lblHistorial, BorderLayout.NORTH);
            panelNorte.add(panelBusqueda, BorderLayout.CENTER);
            panelHistorial.add(panelNorte, BorderLayout.NORTH);
        } else {
            panelHistorial.add(lblHistorial, BorderLayout.NORTH);
        }
        panelHistorial.add(scroll, BorderLayout.CENTER);
        add(panelFormulario, BorderLayout.NORTH);
        add(panelHistorial, BorderLayout.CENTER);

        cargarHistorial();
        configurarEventos();
    }

    private void cargarHistorial(){
        try {
            modeloTabla.setRowCount(0);
            if(rol.equals("CIUDADANO") && gestor.getCiudadanoActivo() != null){
                String historial = gestor.consultarHistorialEntregas(
                        gestor.getCiudadanoActivo().getCedula());
                cargarTablaHistorial(historial);
            } else if(rol.equals("ADMINISTRADOR")){
                String historial = gestor.listarTodasLasEntregas();
                cargarTablaHistorialAdmin(historial);
            }
        } catch(Exception ex){
            JOptionPane.showMessageDialog(this,
                    "Error al cargar historial: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void cargarTablaHistorialAdmin(String historial){
        if(historial.contains("No hay")) return;
        String[] lineas = historial.split("\n");
        int id = 0; String ciudadano = ""; String material = "";
        String peso = ""; String fecha = ""; String puntos = "";
        for(String linea : lineas){
            if(linea.startsWith("ID entrega:"))
                id = Integer.parseInt(linea.replace("ID entrega:", "").trim());
            else if(linea.startsWith("Ciudadano:"))
                ciudadano = linea.replace("Ciudadano:", "").trim();
            else if(linea.startsWith("Material:"))
                material = linea.replace("Material:", "").trim();
            else if(linea.startsWith("Peso:"))
                peso = linea.replace("Peso:", "").replace("kg", "").trim();
            else if(linea.startsWith("Fecha:"))
                fecha = linea.replace("Fecha:", "").trim();
            else if(linea.startsWith("Puntos obtenidos:")){
                puntos = linea.replace("Puntos obtenidos:", "").trim();
                modeloTabla.addRow(new Object[]{id, ciudadano, material, peso, fecha, puntos});
            }
        }
    }


    private void cargarTablaHistorial(String historial){
        if(historial.contains("No hay")) return;
        String[] lineas = historial.split("\n");
        int id = 0; String material = ""; String peso = "";
        String fecha = ""; String puntos = "";
        for(String linea : lineas){
            if(linea.startsWith("ID entrega:"))
                id = Integer.parseInt(linea.replace("ID entrega:", "").trim());
            else if(linea.startsWith("Material:"))
                material = linea.replace("Material:", "").trim();
            else if(linea.startsWith("Peso:"))
                peso = linea.replace("Peso:", "").replace("kg", "").trim();
            else if(linea.startsWith("Fecha:"))
                fecha = linea.replace("Fecha:", "").trim();
            else if(linea.startsWith("Puntos obtenidos:")){
                puntos = linea.replace("Puntos obtenidos:", "").trim();
                modeloTabla.addRow(new Object[]{id, material, peso, fecha, puntos});
            }
        }
    }

    private void configurarEventos(){
        btnRegistrar.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                registrarEntrega();
            }
        });

        btnImpacto.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                verImpacto();
            }
        });
        if(rol.equals("ADMINISTRADOR")){
            btnBuscar.addActionListener(new ActionListener(){
                public void actionPerformed(ActionEvent e){
                    buscarPorCedula();
                }
            });
            btnVerTodos.addActionListener(new ActionListener(){
                public void actionPerformed(ActionEvent e){
                    txtBuscarCedula.setText("");
                    cargarHistorial();
                }
            });
        }

    }

    private void registrarEntrega(){
        try {
            String tipoMaterial = (String) cmbMaterial.getSelectedItem();
            String pesoStr = txtPeso.getText().trim();

            if(!esDecimal(pesoStr) || Double.parseDouble(pesoStr) <= 0){
                JOptionPane.showMessageDialog(this,
                        "El peso debe ser un número mayor a 0.",
                        "Peso inválido", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String cedula;
            if(rol.equals("ADMINISTRADOR")){
                cedula = txtCedulaAdmin.getText().trim();
                if(!esEntero(cedula) || cedula.length() != 10){
                    JOptionPane.showMessageDialog(this,
                            "La cédula debe tener exactamente 10 dígitos numéricos.",
                            "Cédula inválida", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            } else {
                cedula = gestor.getCiudadanoActivo().getCedula();
            }

            double peso = Double.parseDouble(pesoStr);
            String resultado = gestor.registrarEntrega(cedula, tipoMaterial, peso);
            lblMensaje.setText(resultado);

            if(resultado.contains("registrada")){
                txtPeso.setText("");
                cargarHistorial();
            }
        } catch(Exception ex){
            JOptionPane.showMessageDialog(this,
                    "Error al registrar entrega: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void verImpacto(){
        try {
            String cedula;
            if(rol.equals("ADMINISTRADOR")){
                cedula = txtCedulaAdmin.getText().trim();
                if(!esEntero(cedula) || cedula.length() != 10){
                    JOptionPane.showMessageDialog(this,
                            "Ingrese primero la cédula del ciudadano.",
                            "Cédula requerida", JOptionPane.WARNING_MESSAGE);
                    return;
                }
            } else {
                cedula = gestor.getCiudadanoActivo().getCedula();
            }
            String impacto = gestor.calcularImpactoAmbiental(cedula);
            JOptionPane.showMessageDialog(this, impacto,
                    "Impacto ambiental", JOptionPane.INFORMATION_MESSAGE);
        } catch(Exception ex){
            JOptionPane.showMessageDialog(this,
                    "Error al calcular impacto: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void buscarPorCedula(){
        String cedula = txtBuscarCedula.getText().trim();
        if(!esEntero(cedula) || cedula.length() != 10){
            JOptionPane.showMessageDialog(this,
                    "La cédula debe tener exactamente 10 dígitos numéricos.",
                    "Cédula inválida", JOptionPane.ERROR_MESSAGE);
            return;
        }
        try {
            modeloTabla.setRowCount(0);
            String historial = gestor.consultarHistorialEntregas(cedula);
            cargarTablaHistorialAdmin(historial);
            if(modeloTabla.getRowCount() == 0){
                JOptionPane.showMessageDialog(this,
                        "No se encontraron entregas para esa cédula.",
                        "Sin resultados", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch(Exception ex){
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private boolean esDecimal(String texto){
        if(texto == null || texto.isBlank()) return false;
        int puntos = 0;
        for(int i = 0; i < texto.length(); i++){
            char c = texto.charAt(i);
            if(c == '.') puntos++;
            else if(!(c >= '0' && c <= '9')) return false;
        }
        return puntos <= 1;
    }

    private boolean esEntero(String texto){
        if(texto == null || texto.isBlank()) return false;
        for(int i = 0; i < texto.length(); i++){
            if(!(texto.charAt(i) >= '0' && texto.charAt(i) <= '9')) return false;
        }
        return true;
    }
}
