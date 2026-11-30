package br.edu.estudos.v7;

public class ContatoEmpresa extends Contato {

    private String cnpj;

    public ContatoEmpresa(String nome, String celular, String email, String cnpj) {
        super(nome, celular, email);
        this.cnpj = cnpj;
    }

    @Override
    public String exibir() {
        return "Empresa: " + getNome() + " | " + getEmail() + " | CNPJ: " + cnpj;
    }
}
