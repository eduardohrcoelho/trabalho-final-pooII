package com.edu.agenda.command;

import com.edu.agenda.dao.CompromissoDAO;
import com.edu.agenda.model.Compromisso;

import java.util.logging.Logger;

public class AlterarCompromissoCommand implements Command{
    private static final Logger LOGGER = Logger.getLogger(AlterarCompromissoCommand.class.getName());
    private final CompromissoDAO dao;
    private final Compromisso compromisso;

    public AlterarCompromissoCommand(CompromissoDAO dao, Compromisso compromisso) {
        this.dao = dao;
        this.compromisso = compromisso;
    }

    @Override
    public void executar() throws Exception {
        LOGGER.finest("Executando AlterarCompromissoCommand para codigo: " + compromisso.getCodigo());
        dao.atualizar(compromisso);
    }
}
