package com.edu.agenda.command;

import com.edu.agenda.dao.CompromissoDAO;
import com.edu.agenda.model.Compromisso;

import java.util.logging.Logger;

public class CadastrarCompromissoCommand implements Command{
    private static final Logger LOGGER = Logger.getLogger(CadastrarCompromissoCommand.class.getName());
    private final CompromissoDAO dao;
    private final Compromisso compromisso;

    public CadastrarCompromissoCommand(CompromissoDAO dao, Compromisso compromisso) {
        this.dao = dao;
        this.compromisso = compromisso;
    }

    @Override
    public void executar() throws Exception {
        LOGGER.finest("Executando CadastrarCompromissoCommand para: " + compromisso.getDescricao());
        dao.inserir(compromisso);
    }
}
