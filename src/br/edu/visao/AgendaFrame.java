package br.edu.visao;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;

import br.edu.controle.AgendaController;
import br.edu.controle.ValidadorContato;
import br.edu.modelo.Contato;

// V11.0.0 - Interface gráfica com Java Swing (View).
public class AgendaFrame extends JFrame {

    private static final long serialVersionUID = 1L;

    private final AgendaController controller;

    private final ContatoTableModel tabelaModelo = new ContatoTableModel();
    private final JTable tabela = new JTable(tabelaModelo);

    private final JComboBox<String> cmbCriterio = new JComboBox<>(new String[] {"Nome", "ID"});
    private final JTextField txtBusca = new JTextField(20);

    private final JTextField txtNome = new JTextField(20);
    private final JTextField txtCelular = new JTextField(20);
    private final JTextField txtEmail = new JTextField(20);

    private final JButton btnAtualizar = new JButton("Atualizar");
    private final JButton btnExcluir = new JButton("Excluir");

    private final JLabel lblStatus = new JLabel(" ");

    public AgendaFrame(AgendaController controller) {
        super("Agenda de Contatos");
        this.controller = controller;

        montarTela();
        atualizarBotoes();
        listarTodos();
    }

    // ---------- Montagem da tela ----------

    private void montarTela() {
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(760, 520);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(8, 8));

        add(criarPainelBusca(), BorderLayout.NORTH);
        add(criarPainelTabela(), BorderLayout.CENTER);
        add(criarPainelInferior(), BorderLayout.SOUTH);
    }

    private JPanel criarPainelBusca() {
        JPanel painel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        painel.setBorder(BorderFactory.createTitledBorder("Pesquisar"));

        JButton btnBuscar = new JButton("Buscar");
        JButton btnTodos = new JButton("Mostrar todos");

        btnBuscar.addActionListener(e -> buscar());
        txtBusca.addActionListener(e -> buscar()); // Enter também busca
        btnTodos.addActionListener(e -> {
            txtBusca.setText("");
            listarTodos();
        });

        painel.add(new JLabel("Buscar por:"));
        painel.add(cmbCriterio);
        painel.add(txtBusca);
        painel.add(btnBuscar);
        painel.add(btnTodos);

        return painel;
    }

    private JScrollPane criarPainelTabela() {
        tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabela.setFillsViewportHeight(true);

        // Ao escolher uma linha, os dados do contato vão para o formulário.
        tabela.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                carregarSelecionado();
            }
        });

        return new JScrollPane(tabela);
    }

    private JPanel criarPainelInferior() {
        JPanel campos = new JPanel(new GridLayout(3, 2, 6, 6));
        campos.add(new JLabel("Nome:"));
        campos.add(txtNome);
        campos.add(new JLabel("Celular:"));
        campos.add(txtCelular);
        campos.add(new JLabel("E-mail:"));
        campos.add(txtEmail);

        JButton btnAdicionar = new JButton("Adicionar");
        JButton btnLimpar = new JButton("Limpar campos");

        btnAdicionar.addActionListener(e -> adicionar());
        btnAtualizar.addActionListener(e -> atualizar());
        btnExcluir.addActionListener(e -> excluir());
        btnLimpar.addActionListener(e -> limparCampos());

        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.LEFT));
        botoes.add(btnAdicionar);
        botoes.add(btnAtualizar);
        botoes.add(btnExcluir);
        botoes.add(btnLimpar);

        JPanel formulario = new JPanel(new BorderLayout(6, 6));
        formulario.setBorder(BorderFactory.createTitledBorder("Contato"));
        formulario.add(campos, BorderLayout.CENTER);
        formulario.add(botoes, BorderLayout.SOUTH);

        JPanel inferior = new JPanel(new BorderLayout());
        inferior.add(formulario, BorderLayout.CENTER);
        inferior.add(lblStatus, BorderLayout.SOUTH);

        return inferior;
    }

    // ---------- Ações ----------

    private void listarTodos() {
        try {
            tabelaModelo.setContatos(controller.listarContatos());
            lblStatus.setText(tabelaModelo.getRowCount() + " contato(s) cadastrado(s).");
        } catch (SQLException e) {
            mostrarErro("Não foi possível listar os contatos.", e);
        }
    }

    private void buscar() {
        String texto = txtBusca.getText().trim();

        if (texto.isEmpty()) {
            listarTodos();
            return;
        }

        try {
            List<Contato> resultado = new ArrayList<>();

            if (cmbCriterio.getSelectedItem().equals("ID")) {
                int id = Integer.parseInt(texto);
                Contato contato = controller.pesquisarContatoPorId(id);

                if (contato != null) {
                    resultado.add(contato);
                }
            } else {
                resultado = controller.pesquisarContatosPorNome(texto);
            }

            tabelaModelo.setContatos(resultado);
            lblStatus.setText(resultado.size() + " contato(s) encontrado(s).");

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Para buscar por ID, digite apenas números.",
                    "Valor inválido", JOptionPane.WARNING_MESSAGE);
        } catch (SQLException e) {
            mostrarErro("Não foi possível pesquisar.", e);
        }
    }

    private void adicionar() {
        Contato contato = lerFormulario(0);

        if (contato == null) {
            return;
        }

        try {
            if (controller.adicionarContato(contato)) {
                limparCampos();
                listarTodos();
                lblStatus.setText("Contato adicionado com sucesso.");
            } else {
                JOptionPane.showMessageDialog(this, "O contato não foi adicionado.",
                        "Aviso", JOptionPane.WARNING_MESSAGE);
            }
        } catch (SQLException e) {
            mostrarErro("Não foi possível adicionar o contato.", e);
        }
    }

    // V12 - Atualizar o contato escolhido na tabela (identificado pelo ID).
    private void atualizar() {
        Contato escolhido = contatoSelecionado();

        if (escolhido == null) {
            JOptionPane.showMessageDialog(this, "Escolha um contato na tabela.",
                    "Nenhum contato escolhido", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Contato contato = lerFormulario(escolhido.getId());

        if (contato == null) {
            return;
        }

        try {
            if (controller.atualizarContato(contato)) {
                limparCampos();
                listarTodos();
                lblStatus.setText("Contato atualizado com sucesso.");
            } else {
                JOptionPane.showMessageDialog(this, "O contato não foi atualizado.",
                        "Aviso", JOptionPane.WARNING_MESSAGE);
            }
        } catch (SQLException e) {
            mostrarErro("Não foi possível atualizar o contato.", e);
        }
    }

    // V12 - Excluir o contato escolhido na tabela, depois de confirmar.
    private void excluir() {
        Contato escolhido = contatoSelecionado();

        if (escolhido == null) {
            JOptionPane.showMessageDialog(this, "Escolha um contato na tabela.",
                    "Nenhum contato escolhido", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int resposta = JOptionPane.showConfirmDialog(this,
                "Excluir o contato \"" + escolhido.getNome() + "\" (ID " + escolhido.getId() + ")?",
                "Confirmar exclusão", JOptionPane.YES_NO_OPTION);

        if (resposta != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            if (controller.excluirContato(escolhido.getId())) {
                limparCampos();
                listarTodos();
                lblStatus.setText("Contato excluído com sucesso.");
            } else {
                JOptionPane.showMessageDialog(this, "O contato não foi excluído.",
                        "Aviso", JOptionPane.WARNING_MESSAGE);
            }
        } catch (SQLException e) {
            mostrarErro("Não foi possível excluir o contato.", e);
        }
    }

    // V13 - Monta o contato com os dados do formulário e valida.
    // Se houver problema, mostra as mensagens e devolve null.
    private Contato lerFormulario(int id) {
        Contato contato = new Contato(id, txtNome.getText().trim(),
                txtCelular.getText().trim(), txtEmail.getText().trim());

        List<String> erros = ValidadorContato.validar(contato);

        if (!erros.isEmpty()) {
            JOptionPane.showMessageDialog(this, String.join("\n", erros),
                    "Dados inválidos", JOptionPane.WARNING_MESSAGE);
            txtNome.requestFocus();
            return null;
        }

        return contato;
    }

    // Devolve o contato da linha escolhida, ou null se nenhuma estiver escolhida.
    private Contato contatoSelecionado() {
        int linha = tabela.getSelectedRow();

        if (linha < 0) {
            return null;
        }

        return tabelaModelo.getContato(linha);
    }

    private void carregarSelecionado() {
        Contato c = contatoSelecionado();

        if (c != null) {
            txtNome.setText(c.getNome());
            txtCelular.setText(c.getCelular());
            txtEmail.setText(c.getEmail());
        }

        atualizarBotoes();
    }

    // Atualizar e Excluir só funcionam com um contato escolhido.
    private void atualizarBotoes() {
        boolean temEscolhido = tabela.getSelectedRow() >= 0;

        btnAtualizar.setEnabled(temEscolhido);
        btnExcluir.setEnabled(temEscolhido);
    }

    private void limparCampos() {
        txtNome.setText("");
        txtCelular.setText("");
        txtEmail.setText("");
        tabela.clearSelection();
        atualizarBotoes();
        txtNome.requestFocus();
    }

    private void mostrarErro(String mensagem, SQLException e) {
        String dica = "";

        // Códigos SQLState que começam com "08" indicam falha de conexão.
        if (e.getSQLState() != null && e.getSQLState().startsWith("08")) {
            dica = "\nVerifique se o MySQL está em execução.";
        }

        JOptionPane.showMessageDialog(this, mensagem + "\nMotivo: " + e.getMessage() + dica,
                "Erro", JOptionPane.ERROR_MESSAGE);
    }
}
