package com.edu.agenda;

import com.edu.agenda.dao.CompromissoDAO;
import com.edu.agenda.dao.ConnectionFactory;
import com.edu.agenda.model.Compromisso;
import com.edu.agenda.util.LogConfig;

import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;

public class TesteConexao {
    public static void main(String[] args) throws Exception {
        // 1. Liga o sistema de logs
        LogConfig.inicializar();

        // 2. Testa inserir e listar pelo DAO
        CompromissoDAO dao = new CompromissoDAO();
        Compromisso teste = new Compromisso(
                "Revisar trabalho de POO2",
                LocalDate.now().plusDays(1),
                LocalTime.of(14, 30),
                "Eduardo Coelho",
                "5531999999999",
                "PENDENTE"
        );

        dao.inserir(teste);
        System.out.println("Total no banco: " + dao.listarTodos().size());
    }
}
