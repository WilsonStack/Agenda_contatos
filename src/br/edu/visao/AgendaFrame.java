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

    private final JLabel lblStatus = new JLabel(" ");

    public AgendaFrame(AgendaController controller) {
        super("Agenda de Contatos");
        this.controller = controller;

        montarTela();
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
        btnLimpar.addActionListener(e -> limparCampos());

        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.LEFT));
        botoes.add(btnAdicionar);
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
        String nome = txtNome.getText().trim();

        if (nome.isEmpty()) {
            JOptionPane.showMessageDialog(this, "O nome é obrigatório.",
                    "Campo vazio", JOptionPane.WARNING_MESSAGE);
            txtNome.requestFocus();
            return;
        }

        Contato contato = new Contato(nome, txtCelular.getText().trim(), txtEmail.getText().trim());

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

    private void limparCampos() {
        txtNome.setText("");
        txtCelular.setText("");
        txtEmail.setText("");
        tabela.clearSelection();
        txtNome.requestFocus();
    }

    private void mostrarErro(String mensagem, SQLException e) {
        JOptionPane.showMessageDialog(this, mensagem + "\nMotivo: " + e.getMessage(),
                "Erro", JOptionPane.ERROR_MESSAGE);
    }
}
