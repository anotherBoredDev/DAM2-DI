package es.iesluisbraille.desarrollointerfaces.vista.gui;

import javax.swing.*;
import java.awt.*;

public class VentanaPrincipal extends JFrame {
    private final JPanel contenedorPantallas;
    private final PanelMenuPrincipal panelMenu;

    public VentanaPrincipal(AccionesMenu accionesMenu) {
        contenedorPantallas = new JPanel(new BorderLayout());

        panelMenu = new PanelMenuPrincipal(accionesMenu);

        contenedorPantallas.add(panelMenu);
        add(contenedorPantallas);
        configurarVentana();
    }

    private void configurarVentana() {
        setTitle("Mansion Zombie");
        getContentPane().setPreferredSize(new Dimension(600, 400));
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        pack();
        setMinimumSize(getSize());
        setLocationRelativeTo(null);
    }
}
