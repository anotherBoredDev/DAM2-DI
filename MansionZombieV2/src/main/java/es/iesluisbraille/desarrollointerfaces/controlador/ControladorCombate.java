package es.iesluisbraille.desarrollointerfaces.controlador;

import es.iesluisbraille.desarrollointerfaces.logica.GestorJuego;
import es.iesluisbraille.desarrollointerfaces.vista.gui.AccionesCombate;
import es.iesluisbraille.desarrollointerfaces.vista.gui.PanelCombate;

import javax.swing.*;
import java.awt.*;

public class ControladorCombate implements AccionesCombate {
    private GestorJuego gestorJuego;
    private PanelCombate panel;
    private JDialog dialogo;

    public ControladorCombate(GestorJuego gestorJuego) {
        this.gestorJuego = gestorJuego;
    }

    public void iniciar(Window padre) {
        panel = new PanelCombate(this);

        configurarVentana(padre);
        dialogo.setVisible(true);
    }

    public void configurarVentana(Window padre) {
        dialogo = new JDialog(padre, "Mansion Zombie - Combate", Dialog.ModalityType.APPLICATION_MODAL);
        dialogo.setLayout(new BorderLayout());
        dialogo.add(panel, BorderLayout.CENTER);
        dialogo.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);

        dialogo.pack();
        dialogo.setSize(padre.getWidth(), padre.getHeight());
        dialogo.setLocation(new Point(padre.getX() + 20, padre.getY() + 20));
    }

    @Override
    public void atacar() {

    }
}
