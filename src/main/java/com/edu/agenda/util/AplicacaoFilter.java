package com.edu.agenda.util;

import java.util.logging.Filter;
import java.util.logging.LogRecord;

public class AplicacaoFilter implements Filter {

    @Override
    public boolean isLoggable(LogRecord record){
        String loggerName = record.getLoggerName();
        return loggerName != null && loggerName.startsWith("com.edu"); // Permite apenas registros gerados pelos pacotes dessa aplicação (com.edu) ou mensagens de erro grave
    }
}
