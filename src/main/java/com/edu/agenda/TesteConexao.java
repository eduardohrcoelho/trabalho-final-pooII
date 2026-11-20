package com.edu.agenda;

import com.edu.agenda.dao.ConnectionFactory;

import java.sql.Connection;
import java.sql.SQLException;

public class TesteConexao {
    public static void main(String[] args) {
        try(Connection conn = ConnectionFactory.getConnection()){
            System.out.println("Conexão realizada com sucesso! Banco: " + conn.getCatalog());
        }catch (SQLException e){
            System.err.println("Erro ao conectar no banco: " + e.getMessage());
            e.printStackTrace();
        }

    }
}
