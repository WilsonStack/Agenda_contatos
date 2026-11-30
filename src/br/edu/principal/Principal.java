package br.edu.principal;

import java.sql.SQLException;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

import br.edu.conexao.Conexao;
import br.edu.conexao.InicializadorBanco;
import br.edu.controle.AgendaController;
import br.edu.dao.ContatoDAO;
import br.edu.visao.AgendaFrame;

public class Principal {

    public static void main(String[] args) {

        usarAparenciaDoSistema();

        Conexao conexao = new Conexao();

        InicializadorBanco inicializador = new InicializadorBanco(conexao);

        try {
            // Verificar o banco de dados
            if (!inicializador.bancoExiste()) {

                boolean autorizacao = perguntar("O banco dbAgenda não existe. Deseja criá-lo?");
                if (!inicializador.prepararBanco(autorizacao)) {
                    avisar("Inicialização interrompida.");
                    return;
                }
            }
            // Verificar a tabela
            if (!inicializador.tabelaExiste()) {

                boolean autorizacao = perguntar("A tabela tbContato não existe. Deseja criá-la?");
                if (!inicializador.prepararTabela(autorizacao)) {
                    avisar("Inicialização interrompida.");
                    return;
                }
            }

            // Inicializar o DAO
            ContatoDAO dao = new ContatoDAO(conexao);

            // Inicializar o Controller
            AgendaController controller = new AgendaController(dao);

            // Abrir a tela (a interface gráfica roda na thread do Swing)
            SwingUtilities.invokeLater(() -> new AgendaFrame(controller).setVisible(true));

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                    "Erro na inicialização: " + e.getMessage()
                            + "\nVerifique se o MySQL está em execução e se o usuário e a senha da classe Conexao estão corretos.",
                    "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private static boolean perguntar(String mensagem) {
        int resposta = JOptionPane.showConfirmDialog(null, mensagem,
                "Agenda de Contatos", JOptionPane.YES_NO_OPTION);

        return resposta == JOptionPane.YES_OPTION;
    }

    private static void avisar(String mensagem) {
        JOptionPane.showMessageDialog(null, mensagem,
                "Agenda de Contatos", JOptionPane.INFORMATION_MESSAGE);
    }

    private static void usarAparenciaDoSistema() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // Se falhar, o Swing usa a aparência padrão.
        }
    }
}
