package com.edu.agenda.dao;

import com.edu.agenda.model.Compromisso;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class CompromissoDAO {

    private static final Logger LOGGER = Logger.getLogger(CompromissoDAO.class.getName());

    public void inserir(Compromisso c) throws SQLException {
        LOGGER.entering(CompromissoDAO.class.getName(), "inserir", c);
        String sql = "INSERT INTO compromisso (descricao, data_compromisso, horario, nome_contato, telefone, situacao) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, c.getDescricao());
            stmt.setDate(2, Date.valueOf(c.getDataCompromisso()));
            stmt.setTime(3, Time.valueOf(c.getHorario()));
            stmt.setString(4, c.getNomeContato());
            stmt.setString(5, c.getTelefone());
            stmt.setString(6, c.getSituacao());

            LOGGER.finer("Executando INSERT no banco para: " + c.getDescricao());
            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    c.setCodigo(rs.getInt(1));
                    LOGGER.fine("Compromisso cadastrado com sucesso. Codigo gerado: " + c.getCodigo());
                }
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Erro ao inserir compromisso no banco", e);
            throw e;
        }
        LOGGER.exiting(CompromissoDAO.class.getName(), "inserir");
    }

    public void atualizar(Compromisso c) throws SQLException {
        LOGGER.entering(CompromissoDAO.class.getName(), "atualizar", c);
        String sql = "UPDATE compromisso SET descricao = ?, data_compromisso = ?, horario = ?, " +
                "nome_contato = ?, telefone = ?, situacao = ? WHERE codigo = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, c.getDescricao());
            stmt.setDate(2, Date.valueOf(c.getDataCompromisso()));
            stmt.setTime(3, Time.valueOf(c.getHorario()));
            stmt.setString(4, c.getNomeContato());
            stmt.setString(5, c.getTelefone());
            stmt.setString(6, c.getSituacao());
            stmt.setInt(7, c.getCodigo());

            int linhasAfetadas = stmt.executeUpdate();
            LOGGER.fine("Compromisso codigo " + c.getCodigo() + " atualizado. Linhas afetadas: " + linhasAfetadas);
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Erro ao atualizar compromisso codigo " + c.getCodigo(), e);
            throw e;
        }
        LOGGER.exiting(CompromissoDAO.class.getName(), "atualizar");
    }

    public void excluir(int codigo) throws SQLException {
        LOGGER.entering(CompromissoDAO.class.getName(), "excluir", codigo);
        String sql = "DELETE FROM compromisso WHERE codigo = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, codigo);
            int linhasAfetadas = stmt.executeUpdate();
            LOGGER.fine("Exclusao executada para codigo " + codigo + ". Linhas afetadas: " + linhasAfetadas);
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Erro ao excluir compromisso codigo " + codigo, e);
            throw e;
        }
        LOGGER.exiting(CompromissoDAO.class.getName(), "excluir");
    }

    public List<Compromisso> listarTodos() throws SQLException {
        LOGGER.finer("Consultando todos os compromissos cadastrados.");
        return filtrar("TODOS", null, false);
    }

    public List<Compromisso> filtrar(String situacao, LocalDate data, boolean apenasAtrasados) throws SQLException {
        LOGGER.fine(String.format("Filtrando compromissos -> situacao=%s, data=%s, apenasAtrasados=%b",
                situacao, data, apenasAtrasados));

        StringBuilder sql = new StringBuilder(
                "SELECT codigo, descricao, data_compromisso, horario, nome_contato, telefone, situacao " +
                        "FROM compromisso WHERE 1=1"
        );
        List<Object> parametros = new ArrayList<>();

        if (apenasAtrasados) {
            sql.append(" AND situacao = 'PENDENTE' AND (data_compromisso < CURDATE() OR (data_compromisso = CURDATE() AND horario < CURTIME()))");
        } else if (situacao != null && !situacao.equalsIgnoreCase("TODOS")) {
            sql.append(" AND situacao = ?");
            parametros.add(situacao.toUpperCase());
        }

        if (data != null) {
            sql.append(" AND data_compromisso = ?");
            parametros.add(Date.valueOf(data));
        }

        sql.append(" ORDER BY data_compromisso ASC, horario ASC");
        LOGGER.finest("SQL montado para consulta: " + sql);

        List<Compromisso> lista = new ArrayList<>();

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql.toString())) {

            for (int i = 0; i < parametros.size(); i++) {
                stmt.setObject(i + 1, parametros.get(i));
            }

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearResultSet(rs));
                }
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Erro ao consultar compromissos com filtro", e);
            throw e;
        }

        LOGGER.fine("Consulta finalizada. Total de registros retornados: " + lista.size());
        return lista;
    }

    private Compromisso mapearResultSet(ResultSet rs) throws SQLException {
        return new Compromisso(
                rs.getInt("codigo"),
                rs.getString("descricao"),
                rs.getDate("data_compromisso").toLocalDate(),
                rs.getTime("horario").toLocalTime(),
                rs.getString("nome_contato"),
                rs.getString("telefone"),
                rs.getString("situacao")
        );
    }
}