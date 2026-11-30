package br.edu.estudos.v9;

public class ContatoEmpresa extends Contato implements Exportavel {

    public ContatoEmpresa(String nome, String celular) {
        super(nome, celular);
    }

    @Override
    public String getTipo() {
        return "Empresa";
    }

    @Override
    public String exportarCsv() {
        return getTipo() + ";" + getNome() + ";" + getCelular();
    }
}
