package br.edu.estudos.v6;

// "extends" = herança: ContatoPessoal é um Contato com algo a mais.
public class ContatoPessoal extends Contato {

    private String aniversario;

    public ContatoPessoal(String nome, String celular, String email, String aniversario) {
        super(nome, celular, email);   // chama o construtor da superclasse
        this.aniversario = aniversario;
    }

    public String getAniversario() { return aniversario; }

    @Override
    public String toString() {
        return super.toString() + " | Aniversário: " + aniversario;
    }
}
