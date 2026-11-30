package br.edu.estudos.v6;

public class Principal {

    public static void main(String[] args) {
        Contato c1 = new Contato("Ana", "85999990000", "ana@email.com");
        ContatoPessoal c2 = new ContatoPessoal("Bruno", "85988881111", "bruno@email.com", "12/05");
        ContatoEmpresa c3 = new ContatoEmpresa("Loja Sol", "8533332222", "contato@sol.com", "12.345.678/0001-90");

        System.out.println(c1);
        System.out.println(c2);
        System.out.println(c3);

        // ContatoPessoal herdou getNome() de Contato:
        System.out.println("Nome herdado: " + c2.getNome());
    }
}
