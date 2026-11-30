package br.edu.estudos.v9;

import java.util.ArrayList;
import java.util.List;

public class Principal {

    public static void main(String[] args) {
        // A lista guarda qualquer objeto que cumpra o contrato Exportavel.
        List<Exportavel> exportaveis = new ArrayList<>();
        exportaveis.add(new ContatoPessoal("Bruno", "85988881111"));
        exportaveis.add(new ContatoEmpresa("Loja Sol", "8533332222"));

        for (Exportavel e : exportaveis) {
            System.out.println(e.exportarCsv());
        }
    }
}
