package com.edu.agenda.view;

import com.edu.agenda.model.Compromisso;

import javax.swing.table.AbstractTableModel;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class CompromissoTableModel extends AbstractTableModel {
    private final String[] colunas = {
            "Código", "Descrição", "Data", "Horário", "Contato", "Telefone", "Situação"
    };
    private List<Compromisso> compromissos = new ArrayList<>();

    private final DateTimeFormatter formatoData = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private final DateTimeFormatter formatoHora = DateTimeFormatter.ofPattern("HH:mm");

    public void setCompromissos(List<Compromisso> compromissos) {
        this.compromissos = compromissos;
        fireTableDataChanged();
    }

    public Compromisso getCompromissoAt(int rowIndex) {
        return compromissos.get(rowIndex);
    }

    @Override
    public int getRowCount() {
        return compromissos.size();
    }

    @Override
    public int getColumnCount() {
        return colunas.length;
    }

    @Override
    public String getColumnName(int column) {
        return colunas[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Compromisso c = compromissos.get(rowIndex);
        return switch (columnIndex) {
            case 0 -> c.getCodigo();
            case 1 -> c.getDescricao();
            case 2 -> c.getDataCompromisso().format(formatoData);
            case 3 -> c.getHorario().format(formatoHora);
            case 4 -> c.getNomeContato();
            case 5 -> c.getTelefone();
            case 6 -> c.getSituacao();
            default -> "";
        };
    }
}
