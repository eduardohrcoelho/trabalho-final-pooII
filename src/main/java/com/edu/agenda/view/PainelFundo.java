package com.edu.agenda.view;

import java.awt.Color;
import java.awt.LayoutManager;

import javax.swing.JPanel;

/**
 * Painel de fundo da tela: cor lisa em azul bem clarinho.
 */
public class PainelFundo extends JPanel {
    private static final Color COR_FUNDO = new Color(232, 241, 252);

    public PainelFundo(LayoutManager layout) {
        super(layout);
        setBackground(COR_FUNDO);
    }
}
