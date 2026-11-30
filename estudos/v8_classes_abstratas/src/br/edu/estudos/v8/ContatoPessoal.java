package br.edu.estudos.v8;

public class ContatoPessoal extends Contato {

    public ContatoPessoal(String nome, String celular) {
        super(nome, celular);
    }

    @Override
    public String getTipo() {
        return "Pessoal";
    }
}
