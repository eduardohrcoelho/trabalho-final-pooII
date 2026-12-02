package com.edu.agenda.view;

import javax.swing.*;
import java.awt.*;

/**
 * Botão plano (sem degradê nem sombra) com cantos levemente arredondados.
 * Funciona igual em qualquer Look and Feel porque é pintado manualmente.
 */
public class BotaoTema extends JButton {

    public enum Estilo {
        PRIMARIO(new Color(58, 112, 194), new Color(76, 130, 210), new Color(44, 94, 172),
                Color.WHITE, new Color(58, 112, 194)),
        SECUNDARIO(new Color(244, 248, 254), new Color(226, 237, 251), new Color(208, 224, 247),
                new Color(30, 64, 124), new Color(176, 198, 228)),
        PERIGO(new Color(253, 241, 241), new Color(250, 224, 224), new Color(245, 205, 205),
                new Color(168, 45, 45), new Color(234, 192, 192)),
        WHATSAPP(new Color(60, 172, 112), new Color(76, 188, 127), new Color(46, 150, 96),
                Color.WHITE, new Color(60, 172, 112));

        final Color base, hover, pressionado, texto, borda;

        Estilo(Color base, Color hover, Color pressionado, Color texto, Color borda) {
            this.base = base;
            this.hover = hover;
            this.pressionado = pressionado;
            this.texto = texto;
            this.borda = borda;
        }
    }

    private final Estilo estilo;

    public BotaoTema(String texto, Estilo estilo) {
        super(texto);
        this.estilo = estilo;

        setFont(Tema.NEGRITO.deriveFont(12.5f));
        setForeground(estilo.texto);
        setFocusPainted(false);
        setBorderPainted(false);
        setContentAreaFilled(false);
        setOpaque(false);
        setRolloverEnabled(true);
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        if (!isEnabled()) {
            g2.setComposite(AlphaComposite.SrcOver.derive(0.5f));
        }

        Color fundo = estilo.base;
        if (getModel().isPressed()) {
            fundo = estilo.pressionado;
        } else if (getModel().isRollover()) {
            fundo = estilo.hover;
        }

        g2.setColor(fundo);
        g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 10, 10);
        g2.setColor(estilo.borda);
        g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 10, 10);
        g2.dispose();

        super.paintComponent(g);
    }
}
