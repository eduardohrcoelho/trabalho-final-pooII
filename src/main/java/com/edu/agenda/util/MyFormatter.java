package com.edu.agenda.util;

import java.util.Date;
import java.util.logging.Formatter;
import java.util.logging.LogRecord;

public class MyFormatter extends Formatter {

    @Override
    @SuppressWarnings("deprecation")
    public String format(LogRecord record){
        return record.getThreadID() + "::"
                + record.getLevel() + "::"
                + record.getSourceClassName() + "::"
                + record.getSourceMethodName() + "::"
                + new Date(record.getMillis()) + "::"
                + record.getMessage() + "\n";
    }

}
