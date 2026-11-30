package br.edu.estudos.v8;

// Classe abstrata: não pode ser instanciada (new Contato(...) não compila).
public abstract class Contato {

    private String nome;
    private String celular;

    public Contato(String nome, String celular) {
        this.nome = nome;
        this.celular = celular;
    }

    public String getNome() { return nome; }
    public String getCelular() { return celular; }

    // Método abstrato: sem corpo. Toda subclasse é obrigada a implementar.
    public abstract String getTipo();

    // Método concreto: já vem pronto e usa o método abstrato.
    public String exibir() {
        return "[" + getTipo() + "] " + nome + " | " + celular;
    }
}
