package es.iesluisbraille.desarrollointerfaces.vista.gui;

import es.iesluisbraille.desarrollointerfaces.modelo.resultado.RegistroPartida;
import es.iesluisbraille.desarrollointerfaces.modelo.resultado.ResultadoPartida;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.util.List;
import java.util.function.Consumer;

public class PanelHistorico extends JPanel {
    private JComboBox<ResultadoPartida> comboResultado;
    private JTable tblHistorial;
    private ModeloTablaHistorico modeloTablaHistorico;

    public PanelHistorico(Consumer<ResultadoPartida> alCambiarFiltroResultado) {
        setLayout(new BorderLayout(0, 15));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        add(construirFiltros(), BorderLayout.NORTH);
        add(construirTabla(), BorderLayout.CENTER);
        conectarEventos(alCambiarFiltroResultado);
    }

    private JPanel construirFiltros() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));

        JPanel filtroResultado = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(0, 5, 0, 5);
        gbc.gridy = 0;

        gbc.gridx = 0;
        JLabel labelResultado = new JLabel("Filtrar resultados:");
        filtroResultado.add(labelResultado, gbc);

        gbc.gridx = 1;
        comboResultado = new JComboBox<>();
        comboResultado.addItem(null);
        for (ResultadoPartida r : ResultadoPartida.values()) {
            comboResultado.addItem(r);
        }

        comboResultado.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index,
                                                          boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value == null) {
                    setText("Todos");
                }
                return this;
            }
        });

        filtroResultado.add(comboResultado, gbc);
        panel.add(filtroResultado);
        return panel;
    }

    private JScrollPane construirTabla() {
        modeloTablaHistorico = new ModeloTablaHistorico();
        tblHistorial = new JTable(modeloTablaHistorico);

        // Obtener y modificar renderer de la cabecera para centrar el texto de cada celda
        DefaultTableCellRenderer rendererCabecera = (DefaultTableCellRenderer) tblHistorial.getTableHeader().getDefaultRenderer();
        rendererCabecera.setHorizontalAlignment(SwingConstants.CENTER);

        // Modificar renderer de la tabla para que todas las columnas estén alineadas al centro
        DefaultTableCellRenderer rendererAlineado = new DefaultTableCellRenderer();
        rendererAlineado.setHorizontalAlignment(SwingConstants.LEFT);
        for (int i = 0; i < tblHistorial.getColumnCount(); i++) {
            tblHistorial.getColumnModel().getColumn(i).setCellRenderer(rendererAlineado);
        }

        tblHistorial.setFillsViewportHeight(true);
        return new JScrollPane(tblHistorial);
    }

    private void conectarEventos(Consumer<ResultadoPartida> alCambiarFiltroResultado) {
        comboResultado.addActionListener(
                e -> alCambiarFiltroResultado.accept((ResultadoPartida) comboResultado.getSelectedItem())
        );
    }

    public void cargarPartidasEnTabla(List<RegistroPartida> lista) {
        modeloTablaHistorico.setPartidas(lista);
    }
}
