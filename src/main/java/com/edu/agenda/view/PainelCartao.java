package com.edu.agenda.view;

import javax.swing.*;
import java.awt.*;

/**
 * Seção da tela: fundo branco azulado semitransparente, cantos arredondados e um título.
 * A transparência deixa o fundo aparecer discretamente por trás do conteúdo.
 */
public class PainelCartao extends JPanel {
    private static final int RAIO = 14;
    private static final Color BORDA = new Color(196, 212, 238, 230);

    private final int alpha;

    public PainelCartao(String titulo, JComponent conteudo) {
        this(titulo, conteudo, 210);
    }

    /** @param alpha opacidade do cartão (0 = invisível, 255 = totalmente opaco) */
    public PainelCartao(String titulo, JComponent conteudo, int alpha) {
        super(new BorderLayout(0, 10));
        this.alpha = alpha;
        setOpaque(false);
        setBorder(BorderFactory.createEmptyBorder(14, 18, 16, 18));

        JLabel lblTitulo = new JLabel(titulo);
        lblTitulo.setFont(Tema.NEGRITO.deriveFont(13.5f));
        lblTitulo.setForeground(Tema.AZUL_ESCURO);

        conteudo.setOpaque(false);
        add(lblTitulo, BorderLayout.NORTH);
        add(conteudo, BorderLayout.CENTER);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(new Color(250, 252, 255, alpha));
        g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, RAIO * 2, RAIO * 2);
        g2.setColor(BORDA);
        g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, RAIO * 2, RAIO * 2);

        g2.dispose();
        super.paintComponent(g);
    }
}
