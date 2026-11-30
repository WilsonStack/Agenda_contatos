package br.edu.estudos.v9;

// extends: herda de Contato. implements: assina o contrato Exportavel.
public class ContatoPessoal extends Contato implements Exportavel {

    public ContatoPessoal(String nome, String celular) {
        super(nome, celular);
    }

    @Override
    public String getTipo() {
        return "Pessoal";
    }

    @Override
    public String exportarCsv() {
        return getTipo() + ";" + getNome() + ";" + getCelular();
    }
}
