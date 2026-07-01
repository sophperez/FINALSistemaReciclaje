package interfaz;

import negocio.GestorReciclaje;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class VentanaRecompensas extends JPanel {

    private GestorReciclaje gestor;
    private String rol;

    private JTable tabla;
    private DefaultTableModel modeloTabla;
    private JLabel lblMensaje;

    // campos admin
    private JTextField txtNombre;
    private JTextField txtDescripcion;
    private JComboBox<String> cmbCategoria;
    private JTextField txtPuntos;
    private JTextField txtStock;
    private JTextField txtIdBuscar;
    private JTextField txtNombreBuscar;
    private JTextField txtIdAgregarStock;
    private JTextField txtCantidadStock;
    private JTextField txtIdActualizar;
    private JTextField txtDescActualizar;
    private JTextField txtPuntosActualizar;
    private JTextField txtStockActualizar;
    private JButton btnRegistrar;
    private JButton btnBuscarId;
    private JButton btnBuscarNombre;
    private JButton btnAgregarStock;
    private JButton btnActualizar;
    private JTextField txtNombreActualizar;

    public VentanaRecompensas(GestorReciclaje gestor, String rol){
        this.gestor = gestor;
        this.rol = rol;
        setBackground(VentanaPrincipal.FONDO);
        construirInterfaz();
    }

    private void construirInterfaz(){
        setLayout(new BorderLayout(0, 14));
        setBorder(new EmptyBorder(20, 24, 20, 24));

        if(rol.equals("ADMINISTRADOR")){
            construirVistaAdmin();
        } else {
            construirVistaCiudadano();
        }
    }

    // ======= VISTA CIUDADANO =======
    private void construirVistaCiudadano(){
        JLabel lblTitulo = VentanaPrincipal.crearLabel("Recompensas disponibles");
        lblTitulo.setBorder(new EmptyBorder(0, 0, 10, 0));

        String[] columnas = {"ID", "Nombre", "Descripción", "Categoría", "Puntos requeridos", "Disponibilidad"};
        modeloTabla = new DefaultTableModel(columnas, 0){
            public boolean isCellEditable(int r, int c){ return false; }
        };

        tabla = crearTabla();
        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(BorderFactory.createLineBorder(VentanaPrincipal.BORDE, 1));

        add(lblTitulo, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);

        cargarCatalogo();
    }

    // ======= VISTA ADMINISTRADOR =======
    private void construirVistaAdmin(){
        JTabbedPane pestanas = new JTabbedPane();
        pestanas.setFont(VentanaPrincipal.FUENTE_LABEL);

        pestanas.addTab("Ver catálogo", construirPanelCatalogo());
        pestanas.addTab("Registrar", construirPanelRegistrar());
        pestanas.addTab("Buscar y actualizar", construirPanelBuscarActualizar());
        pestanas.addTab("Agregar stock", construirPanelAgregarStock());

        add(pestanas, BorderLayout.CENTER);
        cargarCatalogo();
    }

    private JScrollPane construirPanelBuscarActualizar(){
        JPanel panel = new JPanel();
        panel.setBackground(Color.WHITE);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(new EmptyBorder(14, 14, 14, 14));

        JLabel lblTitulo = VentanaPrincipal.crearLabel("Buscar y actualizar recompensa");
        lblTitulo.setForeground(VentanaPrincipal.BARRA);

        JLabel lblNota = new JLabel("El ID no se puede modificar.");
        lblNota.setFont(VentanaPrincipal.FUENTE_SMALL);
        lblNota.setForeground(VentanaPrincipal.TEXTO2);
        lblNota.setAlignmentX(Component.LEFT_ALIGNMENT);

        // campos de búsqueda
        txtIdBuscar = VentanaPrincipal.crearCampoTexto();
        txtIdBuscar.setAlignmentX(Component.LEFT_ALIGNMENT);
        txtNombreBuscar = VentanaPrincipal.crearCampoTexto();
        txtNombreBuscar.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel panelBotonesBuscar = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        panelBotonesBuscar.setBackground(Color.WHITE);
        panelBotonesBuscar.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnBuscarId = VentanaPrincipal.crearBoton("Buscar por ID", true);
        btnBuscarNombre = VentanaPrincipal.crearBoton("Buscar por nombre", false);
        panelBotonesBuscar.add(btnBuscarId);
        panelBotonesBuscar.add(Box.createHorizontalStrut(10));
        panelBotonesBuscar.add(btnBuscarNombre);

        JSeparator sep = new JSeparator();
        sep.setForeground(VentanaPrincipal.BORDE);
        sep.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
        sep.setAlignmentX(Component.LEFT_ALIGNMENT);

        // campos de actualización — se rellenan al buscar
        JLabel lblIdMostrar = VentanaPrincipal.crearLabel("ID (no modificable)");
        txtIdActualizar = VentanaPrincipal.crearCampoTexto();
        txtIdActualizar.setEditable(false);
        txtIdActualizar.setBackground(new Color(240, 240, 240));
        txtIdActualizar.setAlignmentX(Component.LEFT_ALIGNMENT);
        txtNombreActualizar = VentanaPrincipal.crearCampoTexto();
        txtNombreActualizar.setAlignmentX(Component.LEFT_ALIGNMENT);
        txtDescActualizar = VentanaPrincipal.crearCampoTexto();
        txtDescActualizar.setAlignmentX(Component.LEFT_ALIGNMENT);
        txtPuntosActualizar = VentanaPrincipal.crearCampoTexto();
        txtPuntosActualizar.setAlignmentX(Component.LEFT_ALIGNMENT);
        txtStockActualizar = VentanaPrincipal.crearCampoTexto();
        txtStockActualizar.setAlignmentX(Component.LEFT_ALIGNMENT);

        btnActualizar = VentanaPrincipal.crearBoton("Actualizar recompensa", true);
        btnActualizar.setAlignmentX(Component.LEFT_ALIGNMENT);

        panel.add(lblTitulo);
        panel.add(Box.createVerticalStrut(4));
        panel.add(lblNota);
        panel.add(Box.createVerticalStrut(10));
        agregarCampo(panel, "Buscar por ID", txtIdBuscar);
        agregarCampo(panel, "Buscar por nombre", txtNombreBuscar);
        panel.add(panelBotonesBuscar);
        panel.add(Box.createVerticalStrut(14));
        panel.add(sep);
        panel.add(Box.createVerticalStrut(14));
        panel.add(lblIdMostrar);
        panel.add(Box.createVerticalStrut(4));
        panel.add(txtIdActualizar);
        panel.add(Box.createVerticalStrut(10));
        agregarCampo(panel, "Nombre", txtNombreActualizar);
        agregarCampo(panel, "Descripción", txtDescActualizar);
        agregarCampo(panel, "Puntos requeridos (0 = no cambiar)", txtPuntosActualizar);
        agregarCampo(panel, "Stock (0 = no cambiar)", txtStockActualizar);
        panel.add(btnActualizar);

        // eventos
        btnBuscarId.addActionListener(e -> buscarYCargarPorId());
        btnBuscarNombre.addActionListener(e -> buscarYCargarPorNombre());
        btnActualizar.addActionListener(e -> actualizarRecompensa());

        JScrollPane scroll = new JScrollPane(panel);
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        return scroll;
    }

    private void buscarYCargarPorId(){
        try {
            String idStr = txtIdBuscar.getText().trim();
            if(!esEntero(idStr)){
                JOptionPane.showMessageDialog(this,
                        "El ID debe ser un número entero.",
                        "ID inválido", JOptionPane.ERROR_MESSAGE);
                return;
            }
            String resultado = gestor.buscarRecompensaPorId(Integer.parseInt(idStr));
            if(resultado.contains("Error")){
                JOptionPane.showMessageDialog(this, resultado,
                        "No encontrada", JOptionPane.WARNING_MESSAGE);
                return;
            }
            cargarCamposActualizar(resultado, idStr);
        } catch(Exception ex){
            JOptionPane.showMessageDialog(this,
                    "Error: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void buscarYCargarPorNombre(){
        try {
            String nombre = txtNombreBuscar.getText().trim();
            if(nombre.isBlank()){
                JOptionPane.showMessageDialog(this,
                        "Ingrese un nombre para buscar.",
                        "Campo vacío", JOptionPane.WARNING_MESSAGE);
                return;
            }
            String resultado = gestor.buscarRecompensaPorNombre(nombre);
            if(resultado.contains("Error")){
                JOptionPane.showMessageDialog(this, resultado,
                        "No encontrada", JOptionPane.WARNING_MESSAGE);
                return;
            }
            // buscar el ID por nombre para mostrarlo
            String idStr = "";
            for(String linea : resultado.split("\n")){
                if(linea.startsWith("ID recompensa:")){
                    idStr = linea.replace("ID recompensa:", "").trim();
                    break;
                }
            }
            cargarCamposActualizar(resultado, idStr);
        } catch(Exception ex){
            JOptionPane.showMessageDialog(this,
                    "Error: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void cargarCamposActualizar(String info, String id){
        txtIdActualizar.setText(id);
        for(String linea : info.split("\n")){
            if(linea.startsWith("Descripción:"))
                txtDescActualizar.setText(linea.replace("Descripción:", "").trim());
            else if(linea.startsWith("Puntos requeridos:"))
                txtPuntosActualizar.setText(linea.replace("Puntos requeridos:", "").trim());
            else if(linea.startsWith("Stock:"))
                txtStockActualizar.setText(linea.replace("Stock:", "").trim());
            else if(linea.startsWith("Nombre:"))
                txtNombreActualizar.setText(linea.replace("Nombre:", "").trim());
        }
        JOptionPane.showMessageDialog(this,
                "Recompensa encontrada. Modifica los campos que desees y haz clic en Actualizar.",
                "Recompensa cargada", JOptionPane.INFORMATION_MESSAGE);
    }

    private JPanel construirPanelCatalogo(){
        JPanel panel = new JPanel(new BorderLayout(0, 8));
        panel.setBackground(VentanaPrincipal.FONDO);
        panel.setBorder(new EmptyBorder(14, 14, 14, 14));

        String[] columnas = {"ID", "Nombre", "Descripción", "Categoría", "Puntos", "Stock", "Disponibilidad"};
        modeloTabla = new DefaultTableModel(columnas, 0){
            public boolean isCellEditable(int r, int c){ return false; }
        };

        tabla = crearTabla();
        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(BorderFactory.createLineBorder(VentanaPrincipal.BORDE, 1));

        panel.add(VentanaPrincipal.crearLabel("Catálogo completo de recompensas"), BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);
        return panel;
    }

    private JPanel construirPanelRegistrar(){
        JPanel panel = new JPanel();
        panel.setBackground(Color.WHITE);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(new EmptyBorder(14, 14, 14, 14));

        JLabel lblTitulo = VentanaPrincipal.crearLabel("Registrar nueva recompensa");
        lblTitulo.setForeground(VentanaPrincipal.BARRA);

        txtNombre = VentanaPrincipal.crearCampoTexto();
        txtNombre.setAlignmentX(Component.LEFT_ALIGNMENT);
        txtDescripcion = VentanaPrincipal.crearCampoTexto();
        txtDescripcion.setAlignmentX(Component.LEFT_ALIGNMENT);

        cmbCategoria = new JComboBox<>(new String[]{"PRODUCTO", "DESCUENTO", "EXPERIENCIA"});
        cmbCategoria.setFont(VentanaPrincipal.FUENTE_CAMPO);
        cmbCategoria.setBackground(Color.WHITE);
        cmbCategoria.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        cmbCategoria.setAlignmentX(Component.LEFT_ALIGNMENT);

        txtPuntos = VentanaPrincipal.crearCampoTexto();
        txtPuntos.setAlignmentX(Component.LEFT_ALIGNMENT);
        txtStock = VentanaPrincipal.crearCampoTexto();
        txtStock.setAlignmentX(Component.LEFT_ALIGNMENT);

        btnRegistrar = VentanaPrincipal.crearBoton("Registrar recompensa", true);
        btnRegistrar.setAlignmentX(Component.LEFT_ALIGNMENT);

        lblMensaje = new JLabel(" ");
        lblMensaje.setFont(VentanaPrincipal.FUENTE_SMALL);
        lblMensaje.setForeground(VentanaPrincipal.BOTON);
        lblMensaje.setAlignmentX(Component.LEFT_ALIGNMENT);

        panel.add(lblTitulo);
        panel.add(Box.createVerticalStrut(10));
        agregarCampo(panel, "Nombre", txtNombre);
        agregarCampo(panel, "Descripción", txtDescripcion);
        panel.add(VentanaPrincipal.crearLabel("Categoría"));
        panel.add(Box.createVerticalStrut(4));
        panel.add(cmbCategoria);
        panel.add(Box.createVerticalStrut(10));
        agregarCampo(panel, "Puntos requeridos", txtPuntos);
        agregarCampo(panel, "Stock inicial", txtStock);
        panel.add(btnRegistrar);
        panel.add(Box.createVerticalStrut(8));
        panel.add(lblMensaje);

        btnRegistrar.addActionListener(e -> registrarRecompensa());

        return panel;
    }

    private JPanel construirPanelAgregarStock(){
        JPanel panel = new JPanel();
        panel.setBackground(Color.WHITE);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(new EmptyBorder(14, 14, 14, 14));

        JLabel lblTitulo = VentanaPrincipal.crearLabel("Agregar stock a recompensa");
        lblTitulo.setForeground(VentanaPrincipal.BARRA);

        txtIdAgregarStock = VentanaPrincipal.crearCampoTexto();
        txtIdAgregarStock.setAlignmentX(Component.LEFT_ALIGNMENT);

        JTextField txtNombreAgregarStock = new JTextField();
        txtNombreAgregarStock.setFont(VentanaPrincipal.FUENTE_CAMPO);
        txtNombreAgregarStock.setForeground(VentanaPrincipal.TEXTO2);
        txtNombreAgregarStock.setBackground(Color.WHITE);
        txtNombreAgregarStock.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(VentanaPrincipal.BORDE, 1),
                new EmptyBorder(7, 10, 7, 10)));
        txtNombreAgregarStock.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        txtNombreAgregarStock.setAlignmentX(Component.LEFT_ALIGNMENT);

        txtCantidadStock = VentanaPrincipal.crearCampoTexto();
        txtCantidadStock.setAlignmentX(Component.LEFT_ALIGNMENT);

        JButton btnAgregarPorId = VentanaPrincipal.crearBoton("Agregar por ID", true);
        JButton btnAgregarPorNombre = VentanaPrincipal.crearBoton("Agregar por nombre", false);
        btnAgregarPorId.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnAgregarPorNombre.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        panelBotones.setBackground(Color.WHITE);
        panelBotones.setAlignmentX(Component.LEFT_ALIGNMENT);
        panelBotones.add(btnAgregarPorId);
        panelBotones.add(Box.createHorizontalStrut(10));
        panelBotones.add(btnAgregarPorNombre);

        panel.add(lblTitulo);
        panel.add(Box.createVerticalStrut(10));
        agregarCampo(panel, "ID de recompensa", txtIdAgregarStock);
        agregarCampo(panel, "O nombre de recompensa", txtNombreAgregarStock);
        agregarCampo(panel, "Cantidad a agregar", txtCantidadStock);
        panel.add(panelBotones);

        btnAgregarPorId.addActionListener(e -> {
            try {
                String idStr = txtIdAgregarStock.getText().trim();
                String cantidadStr = txtCantidadStock.getText().trim();
                if(!esEntero(idStr)){
                    JOptionPane.showMessageDialog(this,
                            "El ID debe ser un número entero.",
                            "ID inválido", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                if(!esEntero(cantidadStr) || Integer.parseInt(cantidadStr) <= 0){
                    JOptionPane.showMessageDialog(this,
                            "La cantidad debe ser un número entero mayor a 0.",
                            "Cantidad inválida", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                String resultado = gestor.agregarStock(Integer.parseInt(idStr),
                        Integer.parseInt(cantidadStr));
                JOptionPane.showMessageDialog(this, resultado,
                        "Stock actualizado", JOptionPane.INFORMATION_MESSAGE);
                if(resultado.contains("Nuevo stock")){
                    txtIdAgregarStock.setText("");
                    txtCantidadStock.setText("");
                    cargarCatalogo();
                }
            } catch(Exception ex){
                JOptionPane.showMessageDialog(this,
                        "Error: " + ex.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnAgregarPorNombre.addActionListener(e -> {
            try {
                String nombre = txtNombreAgregarStock.getText().trim();
                String cantidadStr = txtCantidadStock.getText().trim();
                if(nombre.isBlank()){
                    JOptionPane.showMessageDialog(this,
                            "Ingrese el nombre de la recompensa.",
                            "Campo vacío", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                if(!esEntero(cantidadStr) || Integer.parseInt(cantidadStr) <= 0){
                    JOptionPane.showMessageDialog(this,
                            "La cantidad debe ser un número entero mayor a 0.",
                            "Cantidad inválida", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                String info = gestor.buscarRecompensaPorNombre(nombre);
                if(info.contains("Error")){
                    JOptionPane.showMessageDialog(this, info,
                            "No encontrada", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                int id = 0;
                for(String linea : info.split("\n")){
                    if(linea.startsWith("ID recompensa:")){
                        id = Integer.parseInt(linea.replace("ID recompensa:", "").trim());
                        break;
                    }
                }
                String resultado = gestor.agregarStock(id, Integer.parseInt(cantidadStr));
                JOptionPane.showMessageDialog(this, resultado,
                        "Stock actualizado", JOptionPane.INFORMATION_MESSAGE);
                if(resultado.contains("Nuevo stock")){
                    txtNombreAgregarStock.setText("");
                    txtCantidadStock.setText("");
                    cargarCatalogo();
                }
            } catch(Exception ex){
                JOptionPane.showMessageDialog(this,
                        "Error: " + ex.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        return panel;
    }

    private void agregarCampo(JPanel panel, String etiqueta, JTextField campo){
        panel.add(VentanaPrincipal.crearLabel(etiqueta));
        panel.add(Box.createVerticalStrut(4));
        panel.add(campo);
        panel.add(Box.createVerticalStrut(10));
    }

    private JTable crearTabla(){
        JTable t = new JTable(modeloTabla);
        t.setFont(VentanaPrincipal.FUENTE_CAMPO);
        t.setForeground(VentanaPrincipal.TEXTO);
        t.setBackground(Color.WHITE);
        t.setRowHeight(28);
        t.setGridColor(VentanaPrincipal.BORDE);
        t.setSelectionBackground(new Color(216, 243, 220));
        t.getTableHeader().setBackground(VentanaPrincipal.BOTON);
        t.getTableHeader().setForeground(Color.WHITE);
        t.getTableHeader().setFont(VentanaPrincipal.FUENTE_LABEL);
        return t;
    }

    private void cargarCatalogo(){
        if(modeloTabla == null) return;
        modeloTabla.setRowCount(0);
        String catalogo = gestor.consultarCatalogo();
        if(catalogo.contains("No hay")) return;
        String[] lineas = catalogo.split("\n");
        int id = 0; String nombre = ""; String desc = "";
        String cat = ""; String puntos = ""; String stock = ""; String disp = "";
        for(String linea : lineas){
            if(linea.startsWith("ID recompensa:"))
                id = Integer.parseInt(linea.replace("ID recompensa:", "").trim());
            else if(linea.startsWith("Nombre:"))
                nombre = linea.replace("Nombre:", "").trim();
            else if(linea.startsWith("Descripción:"))
                desc = linea.replace("Descripción:", "").trim();
            else if(linea.startsWith("Categoría:"))
                cat = linea.replace("Categoría:", "").trim();
            else if(linea.startsWith("Puntos requeridos:"))
                puntos = linea.replace("Puntos requeridos:", "").trim();
            else if(linea.startsWith("Stock:"))
                stock = linea.replace("Stock:", "").trim();
            else if(linea.startsWith("Disponibilidad:")){
                disp = linea.replace("Disponibilidad:", "").trim();
                if(rol.equals("ADMINISTRADOR")){
                    modeloTabla.addRow(new Object[]{id, nombre, desc, cat, puntos, stock, disp});
                } else {
                    if(disp.equals("DISPONIBLE")){
                        modeloTabla.addRow(new Object[]{id, nombre, desc, cat, puntos, disp});
                    }
                }
            }
        }
    }

    private void registrarRecompensa(){
        try {
            String nombre = txtNombre.getText().trim();
            String desc = txtDescripcion.getText().trim();
            String cat = (String) cmbCategoria.getSelectedItem();
            String puntosStr = txtPuntos.getText().trim();
            String stockStr = txtStock.getText().trim();

            if(nombre.isBlank() || desc.isBlank()){
                JOptionPane.showMessageDialog(this,
                        "Nombre y descripción son obligatorios.",
                        "Campos vacíos", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if(!esEntero(puntosStr) || Integer.parseInt(puntosStr) <= 0){
                JOptionPane.showMessageDialog(this,
                        "Los puntos deben ser un número entero mayor a 0.",
                        "Puntos inválidos", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if(!esEntero(stockStr) || Integer.parseInt(stockStr) <= 0){
                JOptionPane.showMessageDialog(this,
                        "El stock debe ser un número entero mayor a 0.",
                        "Stock inválido", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String resultado = gestor.registrarRecompensa(nombre, desc, cat,
                    Integer.parseInt(puntosStr), Integer.parseInt(stockStr));
            JOptionPane.showMessageDialog(this, resultado,
                    "Registro", JOptionPane.INFORMATION_MESSAGE);

            if(resultado.contains("exitosamente")){
                txtNombre.setText("");
                txtDescripcion.setText("");
                txtPuntos.setText("");
                txtStock.setText("");
                cargarCatalogo();
            }
        } catch(Exception ex){
            JOptionPane.showMessageDialog(this,
                    "Error: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void agregarStock(){
        try {
            String idStr = txtIdAgregarStock.getText().trim();
            String cantidadStr = txtCantidadStock.getText().trim();

            if(!esEntero(idStr)){
                JOptionPane.showMessageDialog(this,
                        "El ID debe ser un número entero.",
                        "ID inválido", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if(!esEntero(cantidadStr) || Integer.parseInt(cantidadStr) <= 0){
                JOptionPane.showMessageDialog(this,
                        "La cantidad debe ser un número entero mayor a 0.",
                        "Cantidad inválida", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String resultado = gestor.agregarStock(Integer.parseInt(idStr),
                    Integer.parseInt(cantidadStr));
            JOptionPane.showMessageDialog(this, resultado,
                    "Stock actualizado", JOptionPane.INFORMATION_MESSAGE);

            if(resultado.contains("Nuevo stock")){
                txtIdAgregarStock.setText("");
                txtCantidadStock.setText("");
                cargarCatalogo();
            }
        } catch(Exception ex){
            JOptionPane.showMessageDialog(this,
                    "Error: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void actualizarRecompensa(){
        try {
            String idStr = txtIdActualizar.getText().trim();
            String desc = txtDescActualizar.getText().trim();
            String puntosStr = txtPuntosActualizar.getText().trim();
            String stockStr = txtStockActualizar.getText().trim();

            if(!esEntero(idStr)){
                JOptionPane.showMessageDialog(this,
                        "El ID debe ser un número entero.",
                        "ID inválido", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if(!esEntero(puntosStr) || !esEntero(stockStr)){
                JOptionPane.showMessageDialog(this,
                        "Puntos y stock deben ser números enteros (0 para no cambiar).",
                        "Valores inválidos", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String nombre = txtNombreActualizar.getText().trim();
            String resultado = gestor.actualizarRecompensa(
                    Integer.parseInt(idStr), nombre, desc,
                    Integer.parseInt(puntosStr),
                    Integer.parseInt(stockStr));
            JOptionPane.showMessageDialog(this, resultado,
                    "Actualización", JOptionPane.INFORMATION_MESSAGE);

            if(resultado.contains("correctamente")){
                txtIdActualizar.setText("");
                txtDescActualizar.setText("");
                txtPuntosActualizar.setText("");
                txtStockActualizar.setText("");
                cargarCatalogo();
            }
        } catch(Exception ex){
            JOptionPane.showMessageDialog(this,
                    "Error: " + ex.getMessage(),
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
