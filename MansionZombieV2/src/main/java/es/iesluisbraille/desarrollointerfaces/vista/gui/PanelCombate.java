package es.iesluisbraille.desarrollointerfaces.vista.gui;

import javax.swing.*;
import java.awt.*;

public class PanelCombate extends JPanel {
    public PanelCombate() {
        setLayout(new BorderLayout(15, 15));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        add(crearPanelEstado(), BorderLayout.WEST);
        add(crearPanelBotones(), BorderLayout.EAST);
    }

    private JPanel crearPanelEstado() {
        JPanel panel = new JPanel();

        return panel;
    }

    private JPanel crearPanelBotones() {
        JPanel panel = new JPanel();

        return panel;
    }
}
