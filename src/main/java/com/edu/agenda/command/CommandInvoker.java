package com.edu.agenda.command;

import java.util.logging.Logger;

public class CommandInvoker {
    private static final Logger LOGGER = Logger.getLogger(CommandInvoker.class.getName());

    public void executarComando(Command command) throws Exception{
        String nomeComando = command.getClass().getSimpleName();
        LOGGER.finer("Invoker recebeu solicitacao para executar: " + nomeComando);
        command.executar();
        LOGGER.fine("Invoker finalizou com sucesso o comando: " + nomeComando);
    }
}
