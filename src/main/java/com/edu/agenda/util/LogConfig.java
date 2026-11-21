package com.edu.agenda.util;

import java.io.File;
import java.io.IOException;
import java.util.logging.ConsoleHandler;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.Logger;

public class LogConfig {
    private static boolean inicializado = false;

    public static void inicializar() {
        if (inicializado) {
            return;
        }

        try {
            // Garante que a pasta 'logs' exista na raiz do projeto antes de criar o arquivo
            File pastaLogs = new File("logs");
            if (!pastaLogs.exists()) {
                pastaLogs.mkdirs();
            }

            // Obtém o Logger pai do projeto ("com.edu").
            // Todos os loggers filhos (com.edu.dao, com.edu.command, com.edu.view) herdam essa configuração.
            Logger rootAppLogger = Logger.getLogger("com.edu");
            rootAppLogger.setUseParentHandlers(false); // Evita duplicar logs no console padrão do Java
            rootAppLogger.setLevel(Level.ALL);         // Habilita todos os níveis: FINEST, FINER, FINE, INFO, SEVERE

            // 1. Configura o FileHandler para gravar no arquivo exigido pela professora
            // O parâmetro 'true' (append) adiciona novos logs ao final do arquivo sem apagar os anteriores
            FileHandler fileHandler = new FileHandler("logs/execucao_sistema.log", true);
            fileHandler.setLevel(Level.ALL);
            fileHandler.setFormatter(new MyFormatter());   // Usa o formatador exato do enunciado
            fileHandler.setFilter(new AplicacaoFilter());  // Aplica o filtro da aplicação

            // 2. Configura também um ConsoleHandler para você acompanhar os logs em tempo real no IntelliJ
            ConsoleHandler consoleHandler = new ConsoleHandler();
            consoleHandler.setLevel(Level.ALL);
            consoleHandler.setFormatter(new MyFormatter());
            consoleHandler.setFilter(new AplicacaoFilter());

            rootAppLogger.addHandler(fileHandler);
            rootAppLogger.addHandler(consoleHandler);

            inicializado = true;
            rootAppLogger.fine("Sistema de logging inicializado com sucesso (FileHandler + MyFormatter).");

        } catch (IOException e) {
            System.err.println("Falha critica ao configurar o arquivo de log: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
