package com.edu.agenda.view;

import javax.swing.*;
import java.awt.*;

/**
 * Botão plano (sem degradê nem sombra) com cantos levemente arredondados.
 * Funciona igual em qualquer Look and Feel porque é pintado manualmente.
 */
public class BotaoTema extends JButton {

    public enum Estilo {
        PRIMARIO(new Color(34, 92, 174), new Color(48, 108, 192), new Color(24, 74, 148),
                Color.WHITE, new Color(34, 92, 174)),
        SECUNDARIO(new Color(246, 249, 255), new Color(228, 238, 252), new Color(210, 226, 248),
                new Color(20, 54, 112), new Color(185, 205, 232)),
        PERIGO(new Color(253, 242, 242), new Color(250, 226, 226), new Color(245, 208, 208),
                new Color(165, 42, 42), new Color(230, 192, 192)),
        WHATSAPP(new Color(54, 158, 102), new Color(68, 174, 116), new Color(42, 138, 86),
                Color.WHITE, new Color(54, 158, 102));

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
        setBorder(BorderFactory.createEmptyBorder(7, 14, 7, 14));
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
        g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 7, 7);
        g2.setColor(estilo.borda);
        g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 7, 7);
        g2.dispose();

        super.paintComponent(g);
    }
}
