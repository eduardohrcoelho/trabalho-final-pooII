package com.edu.agenda.view;

import com.edu.agenda.command.*;
import com.edu.agenda.dao.CompromissoDAO;
import com.edu.agenda.model.Compromisso;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.text.MaskFormatter;
import java.awt.*;
import java.text.ParseException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class MainFrame extends JFrame {
    private static final Logger LOGGER = Logger.getLogger(MainFrame.class.getName());

    private final CompromissoDAO dao = new CompromissoDAO();
    private final CommandInvoker invoker = new CommandInvoker();
    private final CompromissoTableModel tableModel = new CompromissoTableModel();

    private final DateTimeFormatter formatoData = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private final DateTimeFormatter formatoHora = DateTimeFormatter.ofPattern("HH:mm");

    // Campos do formulário
    private JTextField txtCodigo;
    private JTextField txtDescricao;
    private JFormattedTextField txtData;
    private JFormattedTextField txtHorario;
    private JTextField txtNomeContato;
    private JTextField txtTelefone;
    private JComboBox<String> cmbSituacao;

    // Campos de filtro
    private JComboBox<String> cmbFiltroSituacao;
    private JFormattedTextField txtFiltroData;
    private JCheckBox chkApenasAtrasados;

    // Tabela
    private JTable tabela;

    public MainFrame() {
        LOGGER.fine("Construindo interface grafica principal (MainFrame).");
        configurarJanela();
        inicializarComponentes();
        carregarTabela();
    }

    private void configurarJanela() {
        setTitle("Agenda de Compromissos - POO II");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(980, 650);
        setMinimumSize(new Dimension(880, 560));
        setLocationRelativeTo(null);
    }

    private void inicializarComponentes() {
        JPanel painelPrincipal = new JPanel(new BorderLayout(10, 10));
        painelPrincipal.setBorder(new EmptyBorder(12, 12, 12, 12));
        setContentPane(painelPrincipal);

        // --- TOPO: FORMULÁRIO + BOTÕES ---
        JPanel painelTopo = new JPanel(new BorderLayout(8, 8));
        painelTopo.add(criarPainelFormulario(), BorderLayout.CENTER);
        painelTopo.add(criarPainelBotoes(), BorderLayout.SOUTH);
        painelPrincipal.add(painelTopo, BorderLayout.NORTH);

        // --- CENTRO: FILTROS + TABELA ---
        JPanel painelCentro = new JPanel(new BorderLayout(8, 8));
        painelCentro.add(criarPainelFiltros(), BorderLayout.NORTH);
        painelCentro.add(criarPainelTabela(), BorderLayout.CENTER);
        painelPrincipal.add(painelCentro, BorderLayout.CENTER);
    }

    private JPanel criarPainelFormulario() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(new TitledBorder("Dados do Compromisso"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 6, 5, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        txtCodigo = new JTextField(6);
        txtCodigo.setEditable(false);
        txtCodigo.setBackground(new Color(238, 238, 238));

        txtDescricao = new JTextField(25);
        txtData = criarCampoComMascara("##/##/####");
        txtHorario = criarCampoComMascara("##:##");
        txtNomeContato = new JTextField(18);
        txtTelefone = new JTextField(14);
        cmbSituacao = new JComboBox<>(new String[]{"PENDENTE", "CONCLUIDO"});

        // Linha 0: Código | Descrição | Situação
        gbc.gridy = 0;
        gbc.gridx = 0; gbc.weightx = 0; panel.add(new JLabel("Código:"), gbc);
        gbc.gridx = 1; gbc.weightx = 0.15; panel.add(txtCodigo, gbc);

        gbc.gridx = 2; gbc.weightx = 0; panel.add(new JLabel("Descrição:*"), gbc);
        gbc.gridx = 3; gbc.weightx = 0.65; panel.add(txtDescricao, gbc);

        gbc.gridx = 4; gbc.weightx = 0; panel.add(new JLabel("Situação:"), gbc);
        gbc.gridx = 5; gbc.weightx = 0.20; panel.add(cmbSituacao, gbc);

        // Linha 1: Data | Horário | Contato | Telefone
        gbc.gridy = 1;
        gbc.gridx = 0; gbc.weightx = 0; panel.add(new JLabel("Data (dd/mm/aaaa):*"), gbc);
        gbc.gridx = 1; gbc.weightx = 0.20; panel.add(txtData, gbc);

        gbc.gridx = 2; gbc.weightx = 0; panel.add(new JLabel("Horário (hh:mm):*"), gbc);
        gbc.gridx = 3; gbc.weightx = 0.15; panel.add(txtHorario, gbc);

        gbc.gridx = 4; gbc.weightx = 0; panel.add(new JLabel("Contato:*"), gbc);
        gbc.gridx = 5; gbc.weightx = 0.35; panel.add(txtNomeContato, gbc);

        // Linha 2: Telefone WhatsApp
        gbc.gridy = 2;
        gbc.gridx = 0; gbc.weightx = 0; panel.add(new JLabel("WhatsApp (DDD+Nº):*"), gbc);
        gbc.gridx = 1; gbc.gridwidth = 2; gbc.weightx = 0.35; panel.add(txtTelefone, gbc);
        gbc.gridwidth = 1;

        return panel;
    }

    private JPanel criarPainelBotoes() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));

        JButton btnCadastrar = new JButton("Cadastrar");
        JButton btnAlterar = new JButton("Alterar");
        JButton btnExcluir = new JButton("Excluir");
        JButton btnMarcarConcluido = new JButton("Marcar Concluído");
        JButton btnWhatsApp = new JButton("Enviar Lembrete WhatsApp");
        JButton btnLimpar = new JButton("Limpar Campos");

        btnWhatsApp.setBackground(new Color(37, 211, 102));
        btnWhatsApp.setForeground(Color.BLACK);

        btnCadastrar.addActionListener(e -> acaoCadastrar());
        btnAlterar.addActionListener(e -> acaoAlterar());
        btnExcluir.addActionListener(e -> acaoExcluir());
        btnMarcarConcluido.addActionListener(e -> acaoMarcarConcluido());
        btnWhatsApp.addActionListener(e -> acaoPrepararWhatsApp());
        btnLimpar.addActionListener(e -> {
            LOGGER.fine("Evento de usuario: clique no botao Limpar Campos.");
            limparFormulario();
        });

        panel.add(btnCadastrar);
        panel.add(btnAlterar);
        panel.add(btnExcluir);
        panel.add(btnMarcarConcluido);
        panel.add(btnWhatsApp);
        panel.add(btnLimpar);

        return panel;
    }

    private JPanel criarPainelFiltros() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        panel.setBorder(new TitledBorder("Filtros de Exibição"));

        cmbFiltroSituacao = new JComboBox<>(new String[]{"TODOS", "PENDENTE", "CONCLUIDO"});
        txtFiltroData = criarCampoComMascara("##/##/####");
        txtFiltroData.setColumns(8);
        chkApenasAtrasados = new JCheckBox("Destacar / Exibir Apenas Atrasados");

        JButton btnFiltrar = new JButton("Aplicar Filtro");
        JButton btnLimparFiltro = new JButton("Mostrar Todos");

        chkApenasAtrasados.addActionListener(e -> {
            boolean marcado = chkApenasAtrasados.isSelected();
            LOGGER.finer("Evento de usuario: checkbox 'Apenas Atrasados' alterado para " + marcado);
            cmbFiltroSituacao.setEnabled(!marcado);
        });

        btnFiltrar.addActionListener(e -> {
            LOGGER.fine("Evento de usuario: clique no botao Aplicar Filtro.");
            aplicarFiltros();
        });

        btnLimparFiltro.addActionListener(e -> {
            LOGGER.fine("Evento de usuario: clique no botao Mostrar Todos (limpar filtros).");
            cmbFiltroSituacao.setSelectedIndex(0);
            cmbFiltroSituacao.setEnabled(true);
            txtFiltroData.setValue(null);
            chkApenasAtrasados.setSelected(false);
            carregarTabela();
        });

        panel.add(new JLabel("Situação:"));
        panel.add(cmbFiltroSituacao);
        panel.add(new JLabel("Data:"));
        panel.add(txtFiltroData);
        panel.add(chkApenasAtrasados);
        panel.add(btnFiltrar);
        panel.add(btnLimparFiltro);

        return panel;
    }

    private JScrollPane criarPainelTabela() {
        tabela = new JTable(tableModel);
        tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabela.setRowHeight(24);

        // Renderizador customizado para destacar compromissos atrasados em vermelho claro
        tabela.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
                                                           boolean hasFocus, int row, int column) {
                Component cell = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                Compromisso c = tableModel.getCompromissoAt(row);

                if (!isSelected) {
                    boolean atrasado = isCompromissoAtrasado(c);
                    if (atrasado) {
                        cell.setBackground(new Color(255, 215, 215));
                        cell.setForeground(new Color(140, 0, 0));
                    } else if ("CONCLUIDO".equalsIgnoreCase(c.getSituacao())) {
                        cell.setBackground(new Color(225, 248, 228));
                        cell.setForeground(new Color(20, 90, 35));
                    } else {
                        cell.setBackground(Color.WHITE);
                        cell.setForeground(Color.BLACK);
                    }
                }
                return cell;
            }
        });

        // Evento ao clicar em uma linha da tabela
        tabela.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tabela.getSelectedRow() != -1) {
                int linha = tabela.getSelectedRow();
                Compromisso selecionado = tableModel.getCompromissoAt(linha);
                LOGGER.finer("Evento de usuario: selecionou compromisso codigo " + selecionado.getCodigo() + " na JTable.");
                preencherFormulario(selecionado);
            }
        });

        return new JScrollPane(tabela);
    }

    // --- AÇÕES DE USUÁRIO USANDO PADRÃO COMMAND ---

    private void acaoCadastrar() {
        LOGGER.fine("Evento de usuario: clique no botao Cadastrar.");
        try {
            Compromisso novo = lerDadosFormulario(false);
            Command cmd = new CadastrarCompromissoCommand(dao, novo);
            invoker.executarComando(cmd);

            JOptionPane.showMessageDialog(this, "Compromisso cadastrado com sucesso! Código: " + novo.getCodigo());
            limparFormulario();
            aplicarFiltros();
        } catch (IllegalArgumentException ex) {
            LOGGER.finer("Validacao impediu cadastro: " + ex.getMessage());
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Atenção", JOptionPane.WARNING_MESSAGE);
        } catch (Exception ex) {
            LOGGER.log(Level.SEVERE, "Falha ao executar comando de cadastro", ex);
            JOptionPane.showMessageDialog(this, "Erro ao cadastrar: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void acaoAlterar() {
        LOGGER.fine("Evento de usuario: clique no botao Alterar.");
        try {
            Compromisso editado = lerDadosFormulario(true);
            Command cmd = new AlterarCompromissoCommand(dao, editado);
            invoker.executarComando(cmd);

            JOptionPane.showMessageDialog(this, "Compromisso atualizado com sucesso!");
            limparFormulario();
            aplicarFiltros();
        } catch (IllegalArgumentException ex) {
            LOGGER.finer("Validacao impediu alteracao: " + ex.getMessage());
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Atenção", JOptionPane.WARNING_MESSAGE);
        } catch (Exception ex) {
            LOGGER.log(Level.SEVERE, "Falha ao executar comando de alteracao", ex);
            JOptionPane.showMessageDialog(this, "Erro ao alterar: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void acaoExcluir() {
        LOGGER.fine("Evento de usuario: clique no botao Excluir.");
        if (txtCodigo.getText().isBlank()) {
            JOptionPane.showMessageDialog(this, "Selecione um compromisso na tabela para excluir.", "Atenção", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int codigo = Integer.parseInt(txtCodigo.getText());
        int confirmacao = JOptionPane.showConfirmDialog(
                this,
                "Deseja realmente excluir o compromisso código " + codigo + "?",
                "Confirmar Exclusão",
                JOptionPane.YES_NO_OPTION
        );

        if (confirmacao == JOptionPane.YES_OPTION) {
            try {
                Command cmd = new ExcluirCompromissoCommand(dao, codigo);
                invoker.executarComando(cmd);

                JOptionPane.showMessageDialog(this, "Compromisso excluído!");
                limparFormulario();
                aplicarFiltros();
            } catch (Exception ex) {
                LOGGER.log(Level.SEVERE, "Falha ao executar comando de exclusao", ex);
                JOptionPane.showMessageDialog(this, "Erro ao excluir: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            LOGGER.finer("Usuario cancelou a exclusao do compromisso codigo " + codigo);
        }
    }

    private void acaoMarcarConcluido() {
        LOGGER.fine("Evento de usuario: clique no botao Marcar Concluido.");
        if (txtCodigo.getText().isBlank()) {
            JOptionPane.showMessageDialog(this, "Selecione um compromisso na tabela primeiro.", "Atenção", JOptionPane.WARNING_MESSAGE);
            return;
        }
        cmbSituacao.setSelectedItem("CONCLUIDO");
        acaoAlterar();
    }

    private void acaoPrepararWhatsApp() {
        LOGGER.fine("Evento de usuario: clique no botao Enviar Lembrete WhatsApp.");
        try {
            Compromisso selecionado = lerDadosFormulario(false);
            Command cmd = new PrepararWhatsAppCommand(selecionado);
            invoker.executarComando(cmd);
        } catch (IllegalArgumentException ex) {
            LOGGER.finer("Dados incompletos para gerar link WhatsApp: " + ex.getMessage());
            JOptionPane.showMessageDialog(this, "Selecione um compromisso ou preencha os campos antes de abrir o WhatsApp.\n" + ex.getMessage(),
                    "Atenção", JOptionPane.WARNING_MESSAGE);
        } catch (Exception ex) {
            LOGGER.log(Level.SEVERE, "Falha ao executar comando do WhatsApp", ex);
            JOptionPane.showMessageDialog(this, "Erro ao abrir WhatsApp: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    // --- MÉTODOS AUXILIARES ---

    private void carregarTabela() {
        try {
            List<Compromisso> lista = dao.listarTodos();
            tableModel.setCompromissos(lista);
        } catch (Exception ex) {
            LOGGER.log(Level.SEVERE, "Erro ao carregar tabela inicial", ex);
            JOptionPane.showMessageDialog(this, "Erro ao carregar compromissos: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void aplicarFiltros() {
        try {
            String situacao = (String) cmbFiltroSituacao.getSelectedItem();
            boolean apenasAtrasados = chkApenasAtrasados.isSelected();
            LocalDate dataFiltro = null;

            String textoData = txtFiltroData.getText().replace("/", "").trim();
            if (!textoData.isEmpty()) {
                dataFiltro = LocalDate.parse(txtFiltroData.getText().trim(), formatoData);
            }

            List<Compromisso> filtrados = dao.filtrar(situacao, dataFiltro, apenasAtrasados);
            tableModel.setCompromissos(filtrados);
        } catch (DateTimeParseException ex) {
            LOGGER.finer("Data invalida informada no filtro: " + txtFiltroData.getText());
            JOptionPane.showMessageDialog(this, "Data do filtro inválida. Use o formato dd/mm/aaaa.", "Atenção", JOptionPane.WARNING_MESSAGE);
        } catch (Exception ex) {
            LOGGER.log(Level.SEVERE, "Erro ao aplicar filtros na tabela", ex);
            JOptionPane.showMessageDialog(this, "Erro ao filtrar: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private Compromisso lerDadosFormulario(boolean exigirCodigo) {
        if (exigirCodigo && txtCodigo.getText().isBlank()) {
            throw new IllegalArgumentException("Selecione um compromisso na tabela antes de alterar.");
        }

        String descricao = txtDescricao.getText().trim();
        String contato = txtNomeContato.getText().trim();
        String telefone = txtTelefone.getText().trim();
        String dataStr = txtData.getText().trim();
        String horaStr = txtHorario.getText().trim();

        if (descricao.isEmpty() || contato.isEmpty() || telefone.isEmpty()) {
            throw new IllegalArgumentException("Preencha todos os campos obrigatórios (*).");
        }

        LocalDate data;
        LocalTime horario;
        try {
            data = LocalDate.parse(dataStr, formatoData);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Data inválida. Informe no formato dd/mm/aaaa (ex: 25/11/2026).");
        }

        try {
            horario = LocalTime.parse(horaStr, formatoHora);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Horário inválido. Informe no formato hh:mm (ex: 14:30).");
        }

        Compromisso c = new Compromisso(
                descricao,
                data,
                horario,
                contato,
                telefone,
                (String) cmbSituacao.getSelectedItem()
        );

        if (!txtCodigo.getText().isBlank()) {
            c.setCodigo(Integer.parseInt(txtCodigo.getText()));
        }

        return c;
    }

    private void preencherFormulario(Compromisso c) {
        txtCodigo.setText(String.valueOf(c.getCodigo()));
        txtDescricao.setText(c.getDescricao());
        txtData.setText(c.getDataCompromisso().format(formatoData));
        txtHorario.setText(c.getHorario().format(formatoHora));
        txtNomeContato.setText(c.getNomeContato());
        txtTelefone.setText(c.getTelefone());
        cmbSituacao.setSelectedItem(c.getSituacao());
    }

    private void limparFormulario() {
        txtCodigo.setText("");
        txtDescricao.setText("");
        txtData.setValue(null);
        txtHorario.setValue(null);
        txtNomeContato.setText("");
        txtTelefone.setText("");
        cmbSituacao.setSelectedIndex(0);
        tabela.clearSelection();
    }

    private boolean isCompromissoAtrasado(Compromisso c) {
        if (!"PENDENTE".equalsIgnoreCase(c.getSituacao())) {
            return false;
        }
        LocalDate hoje = LocalDate.now();
        LocalTime agora = LocalTime.now();
        return c.getDataCompromisso().isBefore(hoje)
                || (c.getDataCompromisso().isEqual(hoje) && c.getHorario().isBefore(agora));
    }

    private JFormattedTextField criarCampoComMascara(String mascara) {
        try {
            MaskFormatter formatter = new MaskFormatter(mascara);
            formatter.setPlaceholderCharacter('_');
            return new JFormattedTextField(formatter);
        } catch (ParseException e) {
            return new JFormattedTextField();
        }
    }
}
