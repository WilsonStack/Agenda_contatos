package br.edu.controle;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

import br.edu.modelo.Contato;

// V13.0.0 - Regras de validação dos dados de um contato.
// Os limites de tamanho seguem as colunas da tabela tbContato.
public class ValidadorContato {

    private static final int MAX_NOME = 100;
    private static final int MAX_CELULAR = 20;
    private static final int MAX_EMAIL = 100;

    // Celular: só números, espaços, parênteses, + e -.
    private static final Pattern CELULAR = Pattern.compile("^[0-9()+\\s-]+$");

    // E-mail simples: texto@dominio.algo
    private static final Pattern EMAIL = Pattern.compile("^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$");

    private ValidadorContato() {
        // Classe só com métodos estáticos: não precisa de objetos.
    }

    // Devolve a lista de problemas encontrados. Lista vazia = contato válido.
    public static List<String> validar(Contato contato) {
        List<String> erros = new ArrayList<>();

        String nome = valor(contato.getNome());
        String celular = valor(contato.getCelular());
        String email = valor(contato.getEmail());

        if (nome.isEmpty()) {
            erros.add("O nome é obrigatório.");
        } else if (nome.length() > MAX_NOME) {
            erros.add("O nome pode ter no máximo " + MAX_NOME + " caracteres.");
        }

        if (!celular.isEmpty()) {
            if (celular.length() > MAX_CELULAR) {
                erros.add("O celular pode ter no máximo " + MAX_CELULAR + " caracteres.");
            } else if (!CELULAR.matcher(celular).matches()) {
                erros.add("O celular deve ter apenas números (pode usar espaço, parênteses, + e -).");
            }
        }

        if (!email.isEmpty()) {
            if (email.length() > MAX_EMAIL) {
                erros.add("O e-mail pode ter no máximo " + MAX_EMAIL + " caracteres.");
            } else if (!EMAIL.matcher(email).matches()) {
                erros.add("O e-mail informado não é válido (exemplo: nome@email.com).");
            }
        }

        return erros;
    }

    private static String valor(String texto) {
        return texto == null ? "" : texto.trim();
    }
}
