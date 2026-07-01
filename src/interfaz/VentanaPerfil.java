package interfaz;

import negocio.GestorReciclaje;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class VentanaPerfil extends JPanel {

    private GestorReciclaje gestor;

    public VentanaPerfil(GestorReciclaje gestor){
        this.gestor = gestor;
        setBackground(VentanaPrincipal.FONDO);
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(new EmptyBorder(20, 24, 20, 24));
        construirInterfaz();
    }

    private void construirInterfaz(){
        if(gestor.getCiudadanoActivo() == null){
            JLabel lbl = new JLabel("No hay ciudadano activo.");
            lbl.setForeground(VentanaPrincipal.TEXTO2);
            lbl.setAlignmentX(Component.LEFT_ALIGNMENT);
            add(lbl);
            return;
        }

        // ======= TARJETAS PUNTOS Y NIVEL =======
        JPanel tarjetas = new JPanel(new GridLayout(1, 2, 12, 0));
        tarjetas.setBackground(VentanaPrincipal.FONDO);
        tarjetas.setMaximumSize(new Dimension(Integer.MAX_VALUE, 90));
        tarjetas.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel tarjetaPuntos = VentanaPrincipal.crearTarjeta(
                "PUNTOS ACUMULADOS",
                String.valueOf(gestor.getCiudadanoActivo().getPuntos()));
        JPanel tarjetaNivel = VentanaPrincipal.crearTarjeta(
                "NIVEL",
                gestor.getCiudadanoActivo().getNivel());

        tarjetas.add(tarjetaPuntos);
        tarjetas.add(tarjetaNivel);

        // ======= DATOS PERSONALES =======
        JPanel datos = new JPanel();
        datos.setBackground(Color.WHITE);
        datos.setLayout(new BoxLayout(datos, BoxLayout.Y_AXIS));
        datos.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(VentanaPrincipal.BORDE, 1),
                new EmptyBorder(16, 16, 16, 16)));
        datos.setAlignmentX(Component.LEFT_ALIGNMENT);

        String cedula = gestor.getCiudadanoActivo().getCedula();
        String nombre = gestor.getCiudadanoActivo().getNombreCompleto();
        String correo = gestor.getCiudadanoActivo().getCorreo();
        String telefono = gestor.getCiudadanoActivo().getTelefono();
        String direccion = gestor.getCiudadanoActivo().getDireccion();
        String estado = gestor.getCiudadanoActivo().getEstado();

        JTextArea txtInfo = new JTextArea(
                "Nombre: " + nombre + "\n" +
                        "Cédula: " + cedula + "\n" +
                        "Correo: " + correo + "\n" +
                        "Teléfono: " + telefono + "\n" +
                        "Dirección: " + direccion + "\n" +
                        "Estado: " + estado);
        txtInfo.setFont(VentanaPrincipal.FUENTE_CAMPO);
        txtInfo.setForeground(VentanaPrincipal.TEXTO);
        txtInfo.setBackground(Color.WHITE);
        txtInfo.setEditable(false);
        txtInfo.setBorder(null);
        txtInfo.setLineWrap(true);
        txtInfo.setWrapStyleWord(true);

        datos.add(txtInfo);

        add(tarjetas);
        add(Box.createVerticalStrut(14));
        add(datos);
    }
}
