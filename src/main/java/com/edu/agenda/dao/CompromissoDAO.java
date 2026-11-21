package com.edu.agenda.dao;

import com.edu.agenda.model.Compromisso;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class CompromissoDAO {

    // Cria o Logger vinculado ao nome desta classe (com.edu.dao.CompromissoDAO).
    // Toda mensagem registrada aqui carregará esse nome como origem (SourceClassName).
    private static final Logger LOGGER = Logger.getLogger(CompromissoDAO.class.getName());

    /**
     * Cadastra um novo compromisso no MySQL e preenche o codigo gerado (AUTO_INCREMENT) no objeto.
     */
    public void inserir(Compromisso c) throws SQLException {
        // Registra automaticamente (nível FINER) a entrada no método e os dados do objeto 'c'
        LOGGER.entering(CompromissoDAO.class.getName(), "inserir", c);

        // Os sinais de '?' são espaços reservados que serão preenchidos com segurança pelo PreparedStatement
        String sql = "INSERT INTO compromisso (descricao, data_compromisso, horario, nome_contato, telefone, situacao) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        // Try-with-resources: abre a conexão e o comando SQL, e garante que ambos serão fechados
        // automaticamente ao final do bloco, evitando vazamento de conexões no MySQL.
        // RETURN_GENERATED_KEYS pede ao banco que devolva o 'codigo' criado pelo AUTO_INCREMENT.
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            // Substitui cada '?' pelos atributos do objeto Compromisso (a contagem começa em 1)
            stmt.setString(1, c.getDescricao());
            stmt.setDate(2, Date.valueOf(c.getDataCompromisso())); // Converte LocalDate (Java) -> Date (SQL)
            stmt.setTime(3, Time.valueOf(c.getHorario()));         // Converte LocalTime (Java) -> Time (SQL)
            stmt.setString(4, c.getNomeContato());
            stmt.setString(5, c.getTelefone());
            stmt.setString(6, c.getSituacao());

            LOGGER.finer("Executando INSERT no banco para: " + c.getDescricao());

            // Envia o comando INSERT para o MySQL executar
            stmt.executeUpdate();

            // Recupera o código gerado pelo banco para atualizar o objeto em memória
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) { // Move o cursor para o resultado retornado
                    c.setCodigo(rs.getInt(1)); // Pega o valor da 1ª coluna (o codigo)
                    LOGGER.fine("Compromisso cadastrado com sucesso. Codigo gerado: " + c.getCodigo());
                }
            }
        } catch (SQLException e) {
            // Registra o erro grave com o rastreamento completo da exceção antes de repassá-lo à tela
            LOGGER.log(Level.SEVERE, "Erro ao inserir compromisso no banco", e);
            throw e;
        }

        // Registra automaticamente (nível FINER) a saída do método
        LOGGER.exiting(CompromissoDAO.class.getName(), "inserir");
    }

    /**
     * Atualiza os dados de um compromisso já existente, localizando-o pelo seu 'codigo'.
     */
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
            stmt.setInt(7, c.getCodigo()); // O 7º '?' corresponde ao 'WHERE codigo = ?'

            // executeUpdate() retorna quantas linhas foram modificadas no banco
            int linhasAfetadas = stmt.executeUpdate();
            LOGGER.fine("Compromisso codigo " + c.getCodigo() + " atualizado. Linhas afetadas: " + linhasAfetadas);
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Erro ao atualizar compromisso codigo " + c.getCodigo(), e);
            throw e;
        }

        LOGGER.exiting(CompromissoDAO.class.getName(), "atualizar");
    }

    /**
     * Remove definitivamente um compromisso do banco pelo seu 'codigo'.
     */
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

    /**
     * Retorna todos os registros sem aplicar filtros (reaproveita o método filtrar).
     */
    public List<Compromisso> listarTodos() throws SQLException {
        LOGGER.finer("Consultando todos os compromissos cadastrados.");
        return filtrar("TODOS", null, false);
    }

    /**
     * Consulta compromissos aplicando filtros dinâmicos de situação, data ou atraso.
     */
    public List<Compromisso> filtrar(String situacao, LocalDate data, boolean apenasAtrasados) throws SQLException {
        LOGGER.fine(String.format("Filtrando compromissos -> situacao=%s, data=%s, apenasAtrasados=%b",
                situacao, data, apenasAtrasados));

        // 'WHERE 1=1' é sempre verdadeiro e permite concatenar qualquer filtro seguinte direto com 'AND'
        StringBuilder sql = new StringBuilder(
                "SELECT codigo, descricao, data_compromisso, horario, nome_contato, telefone, situacao " +
                        "FROM compromisso WHERE 1=1"
        );

        // Guarda os valores que vão substituir os '?' na ordem em que forem adicionados
        List<Object> parametros = new ArrayList<>();

        if (apenasAtrasados) {
            // CURDATE() e CURTIME() são funções nativas do MySQL que pegam a data e hora atuais do servidor
            sql.append(" AND situacao = 'PENDENTE' AND (data_compromisso < CURDATE() OR (data_compromisso = CURDATE() AND horario < CURTIME()))");
        } else if (situacao != null && !situacao.equalsIgnoreCase("TODOS")) {
            sql.append(" AND situacao = ?");
            parametros.add(situacao.toUpperCase());
        }

        if (data != null) {
            sql.append(" AND data_compromisso = ?");
            parametros.add(Date.valueOf(data));
        }

        // Ordena do compromisso mais antigo/próximo para o mais distante
        sql.append(" ORDER BY data_compromisso ASC, horario ASC");

        // Log no nível mais detalhado (FINEST) exibindo a query SQL final montada
        LOGGER.finest("SQL montado para consulta: " + sql);

        List<Compromisso> lista = new ArrayList<>();

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql.toString())) {

            // Preenche dinamicamente todos os '?' que foram adicionados na lista de parâmetros
            for (int i = 0; i < parametros.size(); i++) {
                stmt.setObject(i + 1, parametros.get(i));
            }

            // executeQuery() roda o SELECT e devolve um ResultSet (cursor apontando para as linhas retornadas)
            try (ResultSet rs = stmt.executeQuery()) {
                // Enquanto houver uma próxima linha no resultado, converte a linha em um objeto Compromisso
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

    /**
     * Metodo auxiliar que lê a linha atual do ResultSet e transforma em um objeto Compromisso.
     */
    private Compromisso mapearResultSet(ResultSet rs) throws SQLException {
        return new Compromisso(
                rs.getInt("codigo"),
                rs.getString("descricao"),
                rs.getDate("data_compromisso").toLocalDate(), // Converte Date (SQL) -> LocalDate (Java)
                rs.getTime("horario").toLocalTime(),         // Converte Time (SQL) -> LocalTime (Java)
                rs.getString("nome_contato"),
                rs.getString("telefone"),
                rs.getString("situacao")
        );
    }
}