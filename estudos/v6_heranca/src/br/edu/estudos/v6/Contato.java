package br.edu.estudos.v6;

// Classe base (superclasse): guarda o que todo contato tem.
public class Contato {

    private String nome;
    private String celular;
    private String email;

    public Contato(String nome, String celular, String email) {
        this.nome = nome;
        this.celular = celular;
        this.email = email;
    }

    public String getNome() { return nome; }
    public String getCelular() { return celular; }
    public String getEmail() { return email; }

    @Override
    public String toString() {
        return nome + " | " + celular + " | " + email;
    }
}
