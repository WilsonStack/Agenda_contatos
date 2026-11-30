# :ledger: Agenda de Contatos

> **IFCE – Campus Maranguape** · Disciplina de **Programação Orientada a Objetos (POO)**

![Java](https://img.shields.io/badge/Java-21-orange?style=flat-square&logo=openjdk)
![MySQL](https://img.shields.io/badge/MySQL-JDBC-blue?style=flat-square&logo=mysql&logoColor=white)
![IFCE](https://img.shields.io/badge/IFCE-Campus%20Maranguape-green?style=flat-square)
![Versão](https://img.shields.io/badge/vers%C3%A3o-v14.0.0-blue?style=flat-square)
![Licença](https://img.shields.io/badge/licen%C3%A7a-MIT-lightgrey?style=flat-square)

---

## :pushpin: Sobre o projeto

Aplicação em **Java**, com **interface gráfica (Swing)**, para gerenciar contatos (nome, celular e e-mail) guardados no MySQL.

O projeto foi construído de forma **incremental**: cada versão parte da anterior e acrescenta um conceito novo da disciplina, indo de variáveis simples até o padrão **MVC** com persistência em banco de dados **MySQL** usando **JDBC** e **DAO**, e agora com uma janela feita em **Swing**.

Este repositório contém a **versão atual (V14.0.0)**. As versões antigas, em pastas separadas (`v0.0.0` até `v3.3.0`), estão na branch [`backup-pastas-separadas`](https://github.com/wilsonStack/Agenda_contatos/tree/backup-pastas-separadas).

---

## :sparkles: Funcionalidades

| Funcionalidade | O que faz | Onde fica |
| :--- | :--- | :--- |
| **Adicionar** | Cadastra um contato com nome, celular e e-mail no banco | `AgendaController` / `ContatoDAO` |
| **Listar** | Mostra todos os contatos cadastrados | `AgendaController` / `ContatoDAO` |
| **Pesquisar** | Busca por **ID** ou por **nome** (aceita parte do nome) | `AgendaView` / `ContatoDAO` |
| **Atualizar** | Altera um contato localizado por ID ou nome, identificando o registro pelo ID | `AgendaController` / `ContatoDAO` |
| **Excluir** | Remove um contato depois de pedir confirmação (S/N), pelo ID | `AgendaController` / `ContatoDAO` |
| **Criar banco** | Verifica `dbAgenda` e `tbContato` e pede autorização para criá-los | `InicializadorBanco` |
| **Sobre** | Mostra informações do sistema | `AgendaView.mostrarSobre()` |

> **Na janela (V12)**, é possível **listar**, **pesquisar** (por ID ou nome), **adicionar**, **atualizar** e **excluir** contatos. Para atualizar ou excluir, escolha o contato na tabela: os dados vão para o formulário. A exclusão pede confirmação. Desde a V13, nome, celular e e-mail são **validados** antes de gravar (classe `ValidadorContato`).

---

## :rocket: Como executar

**Requisitos:**

- JDK 21 (ou compatível com a configuração do projeto).
- MySQL Server instalado e em execução.
- Driver **MySQL Connector/J** (o `.jar` está na pasta `lib/`).

O projeto usa Java tradicional, **sem Maven**. O `.jar` precisa estar nas bibliotecas do projeto na IDE.

### Pela IDE (IntelliJ IDEA ou Eclipse)

1. Inicie o servidor MySQL.
2. Abra a pasta do projeto na IDE.
3. Adicione o arquivo `lib/mysql-connector-j-*.jar` às bibliotecas do projeto (Build Path no Eclipse, ou *Project Structure > Libraries* no IntelliJ).
4. Confira o usuário e a senha na classe `Conexao`. Não publique senhas reais no repositório.
5. Execute o método `main()` da classe `br.edu.principal.Principal`.
6. Autorize, se for pedido, a criação do banco `dbAgenda` e da tabela `tbContato`.

> **Importante:** o servidor MySQL precisa estar ligado antes de executar a aplicação.

### Pelo executável (.jar)

Na V14, o projeto gera um arquivo executável. Na raiz do projeto, no PowerShell:

```powershell
.\build.bat
```

O script compila o código e cria a pasta `dist/`:

```text
dist/
├── AgendaContatos.jar
└── lib/
    └── mysql-connector-j-*.jar
```

Com o MySQL ligado, execute:

```powershell
java -jar dist\AgendaContatos.jar
```

> **Atenção:** a pasta `lib/` precisa ficar **ao lado** do `AgendaContatos.jar`, porque o `.jar` carrega o driver do MySQL de lá. Para levar o programa para outro computador, copie a pasta `dist` inteira. Nesse computador também são necessários o **Java 21** e o **MySQL**.

---

## :card_index_dividers: Estrutura do projeto

```text
Agenda_contatos/
├── src/
│   └── br/
│       └── edu/
│           ├── principal/
│           │   └── Principal.java            # Ponto de entrada (main)
│           ├── modelo/
│           │   └── Contato.java              # Model
│           ├── visao/
│           │   ├── AgendaFrame.java          # View (janela Swing)
│           │   └── ContatoTableModel.java    # Dados da tabela da janela
│           ├── controle/
│           │   ├── AgendaController.java     # Controller
│           │   └── ValidadorContato.java     # Regras de validação
│           ├── dao/
│           │   └── ContatoDAO.java           # Acesso ao banco (SQL)
│           └── conexao/
│               ├── Conexao.java              # Conexões JDBC
│               └── InicializadorBanco.java   # Cria banco e tabela
├── lib/
│   └── mysql-connector-j-*.jar               # Driver do MySQL
├── build.bat                                 # Gera o executável (V14)
├── manifest.txt                              # Classe principal e driver do .jar
├── LICENSE
└── README.md
```

---

## :building_construction: Arquitetura (MVC + DAO)

```text
Principal  (cria os objetos, conecta as dependências e abre a janela)
   │
   ├── Conexao + InicializadorBanco   → verifica dbAgenda e tbContato
   │
   ├── AgendaFrame (View)             → janela Swing: tabela, formulário e botões
   │     └── AgendaController         → operações do CRUD (+ ValidadorContato)
   │           └── ContatoDAO         → comandos SQL no MySQL (JDBC)
   │
   └── Contato (Model)                → entidade usada por todas as camadas
```

| Classe | Pacote | Responsabilidade |
| :--- | :--- | :--- |
| `Principal` | `principal` | Prepara as dependências e inicia a aplicação |
| `Contato` | `modelo` | Representa um contato: `id`, nome, celular e e-mail |
| `AgendaFrame` | `visao` | Janela Swing: mostra a tabela, lê o formulário e trata os botões |
| `ContatoTableModel` | `visao` | Entrega a lista de contatos para a tabela da janela |
| `AgendaController` | `controle` | Coordena adicionar, listar, pesquisar, atualizar e excluir |
| `ValidadorContato` | `controle` | Confere nome, celular e e-mail antes de gravar |
| `ContatoDAO` | `dao` | Executa os comandos SQL e converte registros em `Contato` |
| `Conexao` | `conexao` | Fornece conexões JDBC com o servidor e com `dbAgenda` |
| `InicializadorBanco` | `conexao` | Verifica o banco e a tabela e os cria quando autorizado |

---

## :floppy_disk: Persistência

Os contatos ficam no **MySQL**. A aplicação usa o banco `dbAgenda` e a tabela `tbContato`:

| Coluna | Tipo | Descrição |
| :--- | :--- | :--- |
| `id` | `INT AUTO_INCREMENT PRIMARY KEY` | Identificador único, gerado pelo banco |
| `nome` | `VARCHAR(100) NOT NULL` | Nome do contato |
| `cel` | `VARCHAR(20)` | Número de celular |
| `email` | `VARCHAR(100)` | Endereço de e-mail |

O atributo Java `celular` corresponde à coluna `cel`.

- Cada inclusão, atualização ou exclusão é gravada **direto no banco**.
- **Não é preciso salvar ao sair**: os contatos continuam lá quando a aplicação é reiniciada.
- A pesquisa por nome usa `LIKE`, então encontra nomes que **contenham** o texto digitado.
- Como nomes podem se repetir, **atualizar e excluir usam o ID** do contato escolhido.
- O arquivo `contatos.txt` das versões antigas deixou de ser usado.

Para conferir os registros no MySQL Workbench:

```sql
USE dbAgenda;

SELECT id, nome, cel, email
FROM tbContato
ORDER BY id;
```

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
| **V5.1.0** | MVC completo | View controla o menu, métodos `executar*()`, `Principal` simplificada |
| **V10.0.0** | JDBC e MySQL | Banco de dados relacional, `Conexao`, `InicializadorBanco`, pesquisa por ID e nome |
| **V11.0.0** | Interface gráfica Swing | `JFrame`, `JTable`, `AbstractTableModel`, eventos (`ActionListener`), `JOptionPane` |
| **V12.0.0** | Swing + MySQL | CRUD completo na janela, seleção na tabela (`ListSelectionListener`), confirmação de exclusão, erros de conexão |
| **V13.0.0** | Refinamento | Validação com expressões regulares (`Pattern`), remoção do código não usado, redução de repetição |
| **V14.0.0** :white_check_mark: | Empacotamento | Compilação com `javac`, arquivo `.jar` executável (`jar`), `manifest.txt`, `build.bat` |

> **Por que não existem V6.0.0 a V9.0.0?** Depois da V5.1.0, a disciplina antecipou herança, polimorfismo, classes abstratas e interfaces. Esses conteúdos foram estudados em atividades separadas e **não entraram no código da Agenda**. Por isso o projeto principal vai direto da V5.1.0 para a V10.0.0.

<details>
<summary><b>O que mudou na V10.0.0</b></summary>

- A persistência em `contatos.txt` foi trocada pelo banco **MySQL**, com **JDBC**.
- Criação da classe `Conexao`, que concentra o acesso ao MySQL.
- Criação da classe `InicializadorBanco`, que verifica `dbAgenda` e `tbContato` e pede autorização antes de criá-los.
- O `ContatoDAO` passou a executar o CRUD com `PreparedStatement`, `ResultSet` e `try-with-resources`.
- A classe `Contato` ganhou o atributo `id`.
- Pesquisa por **ID** e por **nome** (com `LIKE`).
- Atualização e exclusão sempre pelo ID do registro escolhido.
- Não é mais necessário salvar ao sair.
- A arquitetura MVC da V5.1.0 foi mantida.

</details>

<details>
<summary><b>O que mudou na V11.0.0</b></summary>

- O terminal foi substituído por uma **janela Swing** (`AgendaFrame`).
- Criação da classe `ContatoTableModel`, que alimenta a tabela (`JTable`) com a lista de contatos.
- A janela tem campo de busca (por nome ou ID), tabela de contatos e formulário para adicionar.
- Os botões usam eventos (`ActionListener`) para chamar o `AgendaController`.
- A confirmação para criar o banco e a tabela passou a usar caixas de diálogo (`JOptionPane`).
- A `Principal` abre a janela na thread do Swing (`SwingUtilities.invokeLater`).
- O Controller, o DAO e o Model **não mudaram**: só a camada de apresentação foi trocada.

</details>

<details>
<summary><b>O que mudou na V12.0.0</b></summary>

- A janela ganhou os botões **Atualizar** e **Excluir**, que completam o CRUD.
- Ao escolher uma linha da tabela (`ListSelectionListener`), os dados do contato vão para o formulário.
- Atualizar e excluir usam o **ID** do contato escolhido, como no restante do projeto.
- A exclusão pede confirmação com `JOptionPane`.
- Os botões Atualizar e Excluir ficam desabilitados enquanto nenhum contato está escolhido.
- As mensagens de erro do MySQL avisam quando o problema parece ser a conexão (MySQL desligado).

</details>

<details>
<summary><b>O que mudou na V13.0.0</b></summary>

- Criação da classe `ValidadorContato`, que confere os dados antes de gravar no banco:
  - **nome** obrigatório, com até 100 caracteres;
  - **celular** opcional, só com números, espaço, parênteses, `+` e `-`, até 20 caracteres;
  - **e-mail** opcional, no formato `nome@dominio.com`, até 100 caracteres.
- Os limites de tamanho seguem as colunas da tabela `tbContato`.
- Quando há erro, a janela mostra todas as mensagens de uma vez.
- Remoção da classe `AgendaView` (menu do terminal), que não era mais usada.
- O `AgendaController` deixou de importar uma classe da View, que ele não precisava.
- Os métodos de adicionar e atualizar da janela deixaram de repetir código: ambos usam `lerFormulario()`.

</details>

<details>
<summary><b>O que mudou na V14.0.0</b></summary>

- Criação do `build.bat`, que compila o projeto e gera o executável `dist/AgendaContatos.jar`.
- Criação do `manifest.txt`, que informa ao Java qual classe iniciar (`br.edu.principal.Principal`) e onde está o driver do MySQL (`lib/`).
- O script copia o driver para `dist/lib/`, ao lado do `.jar`.
- As pastas `build/` e `dist/` são geradas a cada execução e ficam no `.gitignore`, fora do repositório.
- O código da aplicação **não mudou**: só foi acrescentada a forma de distribuí-lo.

</details>

---

## :brain: Conceitos trabalhados

- Padrão MVC e padrão DAO
- Separação de responsabilidades e baixo acoplamento
- Injeção de dependência por construtor
- Encapsulamento
- Coleções (`List` e `ArrayList`)
- Banco de dados relacional, tabelas e chave primária
- SQL (`CREATE`, `INSERT`, `SELECT`, `UPDATE`, `DELETE`)
- JDBC: `Connection`, `DriverManager`, `PreparedStatement` e `ResultSet`
- Tratamento de exceções (`SQLException`) e `try-with-resources`
- Organização em pacotes e camadas

---

## :crystal_ball: Próxima versão

O roteiro do projeto termina na **V14.0.0**. Não há próxima versão prevista.

---

## :page_facing_up: Licença

Distribuído sob a licença MIT. Veja o arquivo [LICENSE](LICENSE).
