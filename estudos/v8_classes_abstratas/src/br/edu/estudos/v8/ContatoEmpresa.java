package br.edu.estudos.v8;

public class ContatoEmpresa extends Contato {

    public ContatoEmpresa(String nome, String celular) {
        super(nome, celular);
    }

    @Override
    public String getTipo() {
        return "Empresa";
    }
}
