package br.edu.estudos.v7;

import java.util.ArrayList;
import java.util.List;

public class Principal {

    public static void main(String[] args) {
        // Polimorfismo: a lista guarda Contato, mas cada objeto é de um tipo diferente.
        List<Contato> agenda = new ArrayList<>();
        agenda.add(new Contato("Ana", "85999990000", "ana@email.com"));
        agenda.add(new ContatoPessoal("Bruno", "85988881111", "bruno@email.com", "12/05"));
        agenda.add(new ContatoEmpresa("Loja Sol", "8533332222", "contato@sol.com", "12.345.678/0001-90"));

        // A mesma chamada, exibir(), faz coisas diferentes conforme o objeto real.
        for (Contato c : agenda) {
            System.out.println(c.exibir());
        }
    }
}
