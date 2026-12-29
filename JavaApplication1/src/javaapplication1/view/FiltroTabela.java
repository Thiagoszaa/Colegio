/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication1.view;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import javax.swing.JComboBox;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.RowFilter;
import javax.swing.table.TableModel;
import javax.swing.table.TableRowSorter;

/**
 *
 * @author thiag
 */
public class FiltroTabela {
    private final JTable tabela;
    private final JTextField campo;
    private final int colunaCampo;
    private final JComboBox<String> combo;
    private final int colunaCombo;

    public FiltroTabela(JTable tabela, JTextField campo, int colunaCampo,
                        JComboBox<String> combo, int colunaCombo) {
        this.tabela = tabela;
        this.campo = campo;
        this.colunaCampo = colunaCampo;
        this.combo = combo;
        this.colunaCombo = colunaCombo;
    }

    // Para telas que só têm a pesquisa, sem Combo Box
    public FiltroTabela(JTable tabela, JTextField campo, int colunaCampo) {
        this(tabela, campo, colunaCampo, null, -1);
    }

    public void aplicar() {
        List<RowFilter<Object, Object>> filtros = new ArrayList<>();

        String texto = campo.getText().trim();
        if (!texto.isEmpty()) {
            filtros.add(RowFilter.regexFilter("(?iu)" + Pattern.quote(texto), colunaCampo));
        }

        // O índice 0 é a opção "Todas"
        if (combo != null && combo.getSelectedIndex() > 0) {
            String valor = combo.getSelectedItem().toString();
            filtros.add(RowFilter.regexFilter("^" + Pattern.quote(valor) + "$", colunaCombo));
        }

        if (filtros.isEmpty()) {
            tabela.setRowSorter(null);
            return;
        }

        TableRowSorter<TableModel> sorter = new TableRowSorter<>(tabela.getModel());
        sorter.setRowFilter(RowFilter.andFilter(filtros));
        tabela.setRowSorter(sorter);
    }

    public void limpar() {
        campo.setText("");
        if (combo != null) {
            combo.setSelectedIndex(0);
        }
        aplicar();
    }
}
