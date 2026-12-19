package es.iesluisbraille.desarrollointerfaces.vista.gui;

import es.iesluisbraille.desarrollointerfaces.modelo.resultados.RegistroPartida;
import es.iesluisbraille.desarrollointerfaces.modelo.resultados.ResultadoPartida;

import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;
import java.util.List;

public class ModeloTablaHistorico extends AbstractTableModel {
    private final String[] columnas = {"Resultado", "Dificultad", "Habitación", "PV Restante", "Botiquín", "Armas", "Protecciones"};
    private List<RegistroPartida> partidas;

    public ModeloTablaHistorico() {
        this.partidas = new ArrayList<>();
    }

    public void setPartidas(List<RegistroPartida> partidas) {
        this.partidas = partidas;
    }

    @Override
    public int getRowCount() {
        return partidas.size();
    }

    @Override
    public int getColumnCount() {
        return columnas.length;
    }

    @Override
    public String getColumnName(int column) {
        return columnas[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        RegistroPartida fila = partidas.get(rowIndex);
        return switch (columnIndex) {
            case 1 -> fila.resultado().toString();
            case 2 -> fila.dificultad().toString();
            case 3 -> fila.habitacion();
            case 4 -> fila.vidaRestante();
            case 5 -> fila.tieneBotiquin() ? "Sí" : "No";
            case 6 -> fila.armas();
            case 7 -> fila.protecciones();
            default -> null;
        };
    }

    @Override
    public Class<?> getColumnClass(int columnIndex) {
        return switch (columnIndex) {
            case 1, 2, 3 -> String.class;
            default -> Integer.class;
        };
    }
}
