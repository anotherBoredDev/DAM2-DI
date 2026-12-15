package es.iesluisbraille.desarrollointerfaces.vista.gui;

import es.iesluisbraille.desarrollointerfaces.logica.GestorJuego;

import javax.swing.*;
import java.awt.*;

public class VentanaPrincipal extends JFrame {
    private final GestorJuego gestorJuego;

    public VentanaPrincipal(GestorJuego gestorJuego) {
        this.gestorJuego = gestorJuego;

        setTitle("Mansion Zombie");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        getContentPane().setPreferredSize(new Dimension(800, 400));

        pack();
        setLocationRelativeTo(null);
    }
}
