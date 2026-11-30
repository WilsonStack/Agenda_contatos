package br.edu.estudos.v8;

import java.util.ArrayList;
import java.util.List;

public class Principal {

    public static void main(String[] args) {
        // Contato c = new Contato("X", "1");   // ERRO: classe abstrata não pode ser instanciada

        List<Contato> agenda = new ArrayList<>();
        agenda.add(new ContatoPessoal("Bruno", "85988881111"));
        agenda.add(new ContatoEmpresa("Loja Sol", "8533332222"));

        for (Contato c : agenda) {
            System.out.println(c.exibir());
        }
    }
}
