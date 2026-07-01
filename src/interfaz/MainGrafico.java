package interfaz;
import negocio.GestorReciclaje;
import javax.swing.*;

public class MainGrafico {
    public static void main(String[] args){
        SwingUtilities.invokeLater(new Runnable(){
            public void run(){
                GestorReciclaje gestor = new GestorReciclaje();
                VentanaLogin login = new VentanaLogin(gestor);
                login.setVisible(true);
            }
        });
    }
}
