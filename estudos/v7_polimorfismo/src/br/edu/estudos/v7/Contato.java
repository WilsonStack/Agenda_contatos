package br.edu.estudos.v7;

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

    // Método que as subclasses vão sobrescrever (override).
    public String exibir() {
        return "Contato: " + nome + " | " + celular + " | " + email;
    }
}
