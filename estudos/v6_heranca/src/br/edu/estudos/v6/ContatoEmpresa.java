package br.edu.estudos.v6;

public class ContatoEmpresa extends Contato {

    private String cnpj;

    public ContatoEmpresa(String nome, String celular, String email, String cnpj) {
        super(nome, celular, email);
        this.cnpj = cnpj;
    }

    public String getCnpj() { return cnpj; }

    @Override
    public String toString() {
        return super.toString() + " | CNPJ: " + cnpj;
    }
}
