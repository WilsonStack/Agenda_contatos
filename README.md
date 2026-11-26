# :ledger: Agenda de Contatos

> **IFCE – Campus Maranguape** · Disciplina de **Programação Orientada a Objetos (POO)**

![Java](https://img.shields.io/badge/Java-17%2B-orange?style=flat-square&logo=openjdk)
![IFCE](https://img.shields.io/badge/IFCE-Campus%20Maranguape-green?style=flat-square)
![Versão](https://img.shields.io/badge/vers%C3%A3o-v5.1.0-blue?style=flat-square)
![Licença](https://img.shields.io/badge/licen%C3%A7a-MIT-lightgrey?style=flat-square)

---

## :pushpin: Sobre o projeto

Aplicação de terminal em **Java** para cadastrar, listar, pesquisar, atualizar e excluir contatos (nome, celular e e-mail).

O projeto foi construído de forma **incremental**: cada versão parte da anterior e acrescenta um conceito novo da disciplina, indo de variáveis simples até o padrão **MVC** com persistência em arquivo usando **DAO**.

Este repositório contém a **versão atual (V5.1.0)**. As versões antigas, em pastas separadas (`v0.0.0` até `v3.3.0`), estão na branch [`backup-pastas-separadas`](https://github.com/wilsonStack/Agenda_contatos/tree/backup-pastas-separadas).

---

## :sparkles: Funcionalidades

| Funcionalidade | O que faz | Onde fica |
| :--- | :--- | :--- |
| **Adicionar** | Cadastra um contato com nome, celular e e-mail | `AgendaController.adicionarContato()` |
| **Listar** | Mostra todos os contatos cadastrados | `AgendaController.listarContatos()` |
| **Pesquisar** | Busca um contato pelo nome (sem diferenciar maiúsculas e minúsculas) | `AgendaController.pesquisarContato()` |
| **Atualizar** | Substitui nome, celular e e-mail de um contato existente | `AgendaController.atualizarContato()` |
| **Excluir** | Remove um contato depois de pedir confirmação (S/N) | `AgendaController.excluirContato()` |
| **Carregar** | Lê os contatos de `contatos.txt` ao iniciar | `ContatoDAO.carregarContatos()` |
| **Salvar** | Grava os contatos em `contatos.txt` ao escolher **Sair** | `ContatoDAO.salvarContatos()` |
| **Sobre** | Mostra informações do sistema | `AgendaView.mostrarSobre()` |

Menu exibido no terminal:

```text
1 - Adicionar contato
2 - Listar contatos
3 - Procurar contato
4 - Alterar contato
5 - Excluir contato
6 - Sair
7 - Sobre
```

---

## :rocket: Como executar

**Requisito:** JDK 17 ou superior.

### Pela IDE (IntelliJ IDEA ou Eclipse)

1. Abra a pasta do projeto na IDE.
2. Se a IDE pedir, marque a pasta `src` como pasta de código-fonte.
3. Execute o método `main()` da classe `br.edu.principal.Principal`.

### Pelo terminal

Na raiz do projeto, compile:

```bash
javac -d bin src/br/edu/modelo/Contato.java src/br/edu/dao/ContatoDAO.java src/br/edu/controle/AgendaController.java src/br/edu/visao/AgendaView.java src/br/edu/principal/Principal.java
```

Depois execute:

```bash
java -cp bin br.edu.principal.Principal
```

> **Importante:** execute a partir da raiz do projeto. O arquivo `contatos.txt` é procurado na pasta de onde o programa foi iniciado.

---

## :card_index_dividers: Estrutura do projeto

```text
Agenda_contatos/
├── src/
│   └── br/
│       └── edu/
│           ├── principal/
│           │   └── Principal.java          # Ponto de entrada (main)
│           ├── modelo/
│           │   └── Contato.java            # Model
│           ├── visao/
│           │   └── AgendaView.java         # View
│           ├── controle/
│           │   └── AgendaController.java   # Controller
│           └── dao/
│               └── ContatoDAO.java         # Persistência em arquivo
├── contatos.txt                            # Dados de exemplo
├── LICENSE
└── README.md
```

---

## :building_construction: Arquitetura (MVC + DAO)

```text
Principal  (cria os objetos, conecta as dependências e chama view.iniciar())
   │
   ├── AgendaView (View)          → menu, leitura do teclado, mensagens na tela
   │     └── AgendaController     → operações do CRUD sobre a lista de contatos
   │           └── ContatoDAO     → leitura e gravação de contatos.txt
   │
   └── Contato (Model)            → entidade usada por todas as camadas
```

| Classe | Pacote | Responsabilidade |
| :--- | :--- | :--- |
| `Principal` | `principal` | Cria a lista, o DAO, o Controller e a View, e inicia a aplicação |
| `Contato` | `modelo` | Representa um contato: atributos privados, construtores, getters e setters |
| `AgendaView` | `visao` | Controla o menu (`iniciar()`), lê os dados e mostra os resultados |
| `AgendaController` | `controle` | Executa adicionar, listar, pesquisar, atualizar, excluir e salvar |
| `ContatoDAO` | `dao` | Carrega e salva os contatos no arquivo informado no construtor |

Fluxo de uma operação (exemplo: adicionar):

```text
Usuário escolhe 1 → AgendaView.executarInclusao() → lerContato()
                  → AgendaController.adicionarContato(contato)
                  → contato entra na List<Contato>
```

A classe `Principal` só monta as peças e entrega o controle para a View:

```java
List<Contato> contatos = new ArrayList<>();

ContatoDAO dao = new ContatoDAO("contatos.txt");
dao.carregarContatos(contatos);

AgendaController controller = new AgendaController(contatos, dao);

Scanner sc = new Scanner(System.in);
AgendaView view = new AgendaView(sc, controller);

view.iniciar();

sc.close();
```

---

## :floppy_disk: Persistência

Os contatos ficam em `contatos.txt`, um por linha, no formato `nome;celular;email`:

```text
Maria Souza;85999999999;maria@email.com
João Lima;85988888888;joao@email.com
```

- **Ao iniciar:** o `ContatoDAO` lê o arquivo. Linhas que não têm exatamente 3 campos preenchidos são ignoradas, com o aviso `Registro inválido ignorado`.
- **Ao sair (opção 6):** os contatos são gravados no arquivo. Se a gravação falhar, a aplicação avisa e continua aberta.
- As alterações só são gravadas na opção **Sair**. Se o programa for fechado de outro jeito, as mudanças daquela execução se perdem.

---

## :bar_chart: Evolução das versões

| Versão | Abordagem | Principais conceitos |
| :--- | :--- | :--- |
| **V0.0.0** | Variáveis | `Scanner`, `if/else`, `while`, um contato em memória |
| **V0.1.0** | Arrays | Vetores, índices, `for`, capacidade fixa |
| **V0.2.0** | `List` e `ArrayList` | Coleções dinâmicas: `add()`, `get()`, `remove()`, `size()` |
| **V0.3.0** | CRUD completo | `set()` para alterar contatos |
| **V1.0.0** | Modularização | Métodos estáticos no pacote `br.edu.principal` |
| **V1.1.0** | Organização em classes | Classes `Agenda`, `Uteis` e `Principal` |
| **V1.1.1** | Correção (patch) | Opção Sair e buffer do `Scanner` |
| **V2.0.0** | Manipulação de arquivos | Introdução à manipulação de arquivos |
| **V2.1.0** | Persistência em TXT | Classe `Persistencia` e arquivo `contatos.txt` |
| **V3.0.0** | Classes e objetos | Classe `Contato` e operador `new` |
| **V3.1.0** | Coleção de objetos | `List<Contato>`, `for-each` e Generics |
| **V3.2.0** | CRUD com objetos | CRUD e persistência sobre `List<Contato>` |
| **V3.3.0** | Encapsulamento | `private`, construtor, `this`, getters e setters |
| **V4.0.0** | DAO e pacotes | `ContatoDAO`, organização em pacotes, `import` |
| **V4.1.0** | DAO orientado a objetos | Construtor e métodos de instância, caminho do arquivo configurável |
| **V5.0.0** | MVC | `AgendaController`, `AgendaView`, injeção de dependência, confirmação na exclusão |
| **V5.1.0** :white_check_mark: | MVC completo | View controla o menu, métodos `executar*()`, `Principal` simplificada |

<details>
<summary><b>O que mudou na V5.1.0</b></summary>

- O controle do menu saiu da `Principal` e foi para a `AgendaView` (método `iniciar()`).
- A View recebe o Controller pelo construtor.
- Cada operação do CRUD ganhou um método `executar*()` na View.
- Entrada de dados e mensagens ficaram centralizadas na View.
- As funções de apresentação da classe `Uteis` foram para a `AgendaView`, e `Uteis` foi removida.
- A `Principal` ficou responsável só por criar e conectar os componentes.
- Atualização e exclusão reutilizam o método de pesquisa.
- A persistência em TXT com DAO foi mantida.

</details>

---

## :brain: Conceitos trabalhados

- Padrão MVC e padrão DAO
- Separação de responsabilidades e baixo acoplamento
- Injeção de dependência por construtor
- Encapsulamento
- Coleções (`List` e `ArrayList`)
- Leitura e gravação de arquivos com `java.io`
- Tratamento de exceções com `try-with-resources`
- Organização em pacotes e camadas

---

## :crystal_ball: Próxima versão

**V6.0.0 — JDBC + MySQL**

A persistência em TXT será trocada por um banco de dados **MySQL**, usando **JDBC**. A mudança fica concentrada na camada DAO: a View e o Controller continuam iguais. Essa é a vantagem de separar as responsabilidades.

---

## :page_facing_up: Licença

Distribuído sob a licença MIT. Veja o arquivo [LICENSE](LICENSE).
