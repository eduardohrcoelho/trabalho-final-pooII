package com.edu.agenda.view;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import javax.swing.text.JTextComponent;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.util.Arrays;
import java.util.List;

/**
 * Centraliza paleta de cores, fontes e o estilo dos componentes,
 * para que a tela inteira siga o mesmo padrão visual.
 */
public final class Tema {

    private Tema() {
    }

    // --- Paleta (azul e branco) ---
    public static final Color AZUL_ESCURO = new Color(20, 54, 112);
    public static final Color AZUL = new Color(34, 92, 174);
    public static final Color AZUL_BORDA = new Color(185, 205, 232);
    public static final Color TEXTO = new Color(34, 46, 66);
    public static final Color TEXTO_SUAVE = new Color(64, 86, 118);

    // --- Tipografia ---
    private static final String FAMILIA = escolherFamilia();
    public static final Font NORMAL = new Font(FAMILIA, Font.PLAIN, 13);
    public static final Font NEGRITO = NORMAL.deriveFont(Font.BOLD);
    public static final Font TITULO = NORMAL.deriveFont(Font.BOLD, 20f);

    private static String escolherFamilia() {
        List<String> instaladas = Arrays.asList(
                GraphicsEnvironment.getLocalGraphicsEnvironment().getAvailableFontFamilyNames());
        for (String candidata : new String[]{"Segoe UI", "Helvetica Neue", "Ubuntu", "Noto Sans"}) {
            if (instaladas.contains(candidata)) {
                return candidata;
            }
        }
        return Font.SANS_SERIF;
    }

    /** Ajusta fontes dos diálogos (JOptionPane) para combinar com a tela. */
    public static void aplicarPadroes() {
        UIManager.put("OptionPane.messageFont", NORMAL);
        UIManager.put("OptionPane.buttonFont", NORMAL);
    }

    // --- Componentes ---

    public static JLabel rotulo(String texto) {
        JLabel label = new JLabel(texto);
        label.setFont(NORMAL.deriveFont(12.5f));
        label.setForeground(TEXTO);
        return label;
    }

    private static Border borda(Color cor) {
        return BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(cor, 1),
                BorderFactory.createEmptyBorder(5, 8, 5, 8));
    }

    public static void estilizarCampo(JTextComponent campo) {
        Border normal = borda(AZUL_BORDA);
        Border foco = borda(AZUL);

        campo.setFont(NORMAL);
        campo.setForeground(TEXTO);
        campo.setBackground(Color.WHITE);
        campo.setCaretColor(AZUL_ESCURO);
        campo.setSelectionColor(new Color(190, 214, 245));
        campo.setBorder(normal);

        campo.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (campo.isEditable()) {
                    campo.setBorder(foco);
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                campo.setBorder(normal);
            }
        });
    }

    public static void estilizarCombo(JComboBox<?> combo) {
        combo.setFont(NORMAL);
        combo.setForeground(TEXTO);
        combo.setBackground(Color.WHITE);
        combo.setPreferredSize(new Dimension(combo.getPreferredSize().width, 31));
    }

    public static void estilizarCheck(JCheckBox check) {
        check.setOpaque(false);
        check.setFont(NORMAL.deriveFont(12.5f));
        check.setForeground(TEXTO);
        check.setFocusPainted(false);
    }

    // --- Tabela ---

    /** Colunas de texto livre ficam à esquerda; as demais, centralizadas. */
    public static int alinhamento(int coluna) {
        return (coluna == 1 || coluna == 4 || coluna == 5) ? SwingConstants.LEFT : SwingConstants.CENTER;
    }

    public static void estilizarTabela(JTable tabela, JScrollPane scroll) {
        tabela.setFont(NORMAL);
        tabela.setRowHeight(30);
        tabela.setOpaque(false);
        tabela.setFillsViewportHeight(true);
        tabela.setShowVerticalLines(false);
        tabela.setShowHorizontalLines(true);
        tabela.setGridColor(new Color(205, 220, 240));
        tabela.setIntercellSpacing(new Dimension(0, 1));

        int[] larguras = {75, 270, 95, 75, 160, 130, 100};
        for (int i = 0; i < larguras.length; i++) {
            tabela.getColumnModel().getColumn(i).setPreferredWidth(larguras[i]);
        }

        JTableHeader cabecalho = tabela.getTableHeader();
        cabecalho.setReorderingAllowed(false);
        cabecalho.setPreferredSize(new Dimension(0, 34));
        cabecalho.setDefaultRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
                                                           boolean hasFocus, int row, int column) {
                super.getTableCellRendererComponent(table, value, false, false, row, column);
                setOpaque(true);
                setBackground(AZUL);
                setForeground(Color.WHITE);
                setFont(NEGRITO.deriveFont(12.5f));
                setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
                setHorizontalAlignment(alinhamento(column));
                return this;
            }
        });

        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);
        // Evita borrões ao rolar células semitransparentes sobre o painel de fundo
        scroll.getViewport().setScrollMode(JViewport.SIMPLE_SCROLL_MODE);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(205, 220, 240)));
    }
}
