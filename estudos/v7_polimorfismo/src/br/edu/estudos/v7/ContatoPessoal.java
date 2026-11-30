package br.edu.estudos.v7;

public class ContatoPessoal extends Contato {

    private String aniversario;

    public ContatoPessoal(String nome, String celular, String email, String aniversario) {
        super(nome, celular, email);
        this.aniversario = aniversario;
    }

    @Override
    public String exibir() {
        return "Pessoa: " + getNome() + " | " + getCelular() + " | Aniversário: " + aniversario;
    }
}
