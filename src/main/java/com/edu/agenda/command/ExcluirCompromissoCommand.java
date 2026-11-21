package com.edu.agenda.command;

import com.edu.agenda.dao.CompromissoDAO;

import java.util.logging.Logger;

public class ExcluirCompromissoCommand implements Command{
    private static final Logger LOGGER = Logger.getLogger(ExcluirCompromissoCommand.class.getName());
    private final CompromissoDAO dao;
    private final int codigoCompromisso;

    public ExcluirCompromissoCommand(CompromissoDAO dao, int codigoCompromisso) {
        this.dao = dao;
        this.codigoCompromisso = codigoCompromisso;
    }

    @Override
    public void executar() throws Exception {
        LOGGER.finest("Executando ExcluirCompromissoCommand para codigo: " + codigoCompromisso);
        dao.excluir(codigoCompromisso);
    }
}
