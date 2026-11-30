package br.edu.visao;

import java.util.ArrayList;
import java.util.List;

import javax.swing.table.AbstractTableModel;

import br.edu.modelo.Contato;

// Liga a lista de contatos à tabela (JTable) da tela.
public class ContatoTableModel extends AbstractTableModel {

    private static final long serialVersionUID = 1L;

    private static final String[] COLUNAS = {"ID", "Nome", "Celular", "E-mail"};

    private List<Contato> contatos = new ArrayList<>();

    public void setContatos(List<Contato> novosContatos) {
        this.contatos = new ArrayList<>(novosContatos);
        fireTableDataChanged(); // avisa a tabela para se redesenhar
    }

    public Contato getContato(int linha) {
        return contatos.get(linha);
    }

    @Override
    public int getRowCount() {
        return contatos.size();
    }

    @Override
    public int getColumnCount() {
        return COLUNAS.length;
    }

    @Override
    public String getColumnName(int coluna) {
        return COLUNAS[coluna];
    }

    @Override
    public Object getValueAt(int linha, int coluna) {
        Contato c = contatos.get(linha);

        return switch (coluna) {
            case 0 -> c.getId();
            case 1 -> c.getNome();
            case 2 -> c.getCelular();
            case 3 -> c.getEmail();
            default -> "";
        };
    }
}
