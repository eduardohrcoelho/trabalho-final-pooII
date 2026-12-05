# 📅 Agenda de Compromissos

Aplicação desktop em **Java** para organizar compromissos pessoais e facilitar o envio de lembretes pelo **WhatsApp**, desenvolvida como **trabalho final** da disciplina de **Programação Orientada a Objetos II**.

O projeto reúne quatro conceitos trabalhados na disciplina: interface gráfica com **Java Swing**, persistência de dados com **JDBC**, o padrão de projeto **Command** e o mecanismo de **logging** (`java.util.logging`) para depuração (*debugging*).

---

## 🎓 Informações acadêmicas

| | |
|---|---|
| **Instituição** | Instituto Federal de Minas Gerais (IFMG) — Campus Ouro Branco |
| **Curso** | Bacharelado em Sistemas de Informação |
| **Período** | 4º período |
| **Disciplina** | Programação Orientada a Objetos II |
| **Professora** | Daniela Costa Terra |

## 👥 Integrantes

- Eduardo Coelho
- Eduardo Gomes
- Guilherme Alessandro

---

## ✨ Funcionalidades

O sistema possui um único cadastro, o **Compromisso**, com os campos:

| Campo | Descrição |
|---|---|
| Código | Gerado automaticamente pelo banco de dados |
| Descrição | Texto do compromisso |
| Data | Data do compromisso |
| Horário | Horário do compromisso |
| Nome do contato | Pessoa relacionada ao compromisso |
| Telefone (WhatsApp) | Número usado para o lembrete |
| Situação | `Pendente` ou `Concluído` |

### Operações disponíveis

- **Cadastrar, alterar, consultar e excluir** compromissos (JDBC).
- **Exibir** os compromissos em uma `JTable`.
- **Filtrar** os dados exibidos na tabela, por exemplo:
  - destacar compromissos atrasados;
  - marcar compromissos como concluídos;
  - exibir compromissos por data.
- **Enviar lembrete pelo WhatsApp**: abre uma conversa no navegador com a mensagem previamente preenchida. O envio é sempre confirmado pelo usuário.

---

## 🧩 Conceitos aplicados

### 1. Interface gráfica (Java Swing)
A interface é construída com Swing, com tratamento de eventos de GUI (cliques, seleção de linhas, filtros) e exibição dos dados em `JTable`.

### 2. Persistência (JDBC)
O acesso ao banco de dados é feito via JDBC, concentrado na classe `CompromissoDAO`.

### 3. Padrão Command (GoF)
As operações **cadastrar**, **alterar**, **excluir** e **preparar lembrete do WhatsApp** são encapsuladas como comandos, desacoplando a interface gráfica da lógica de cada operação.

### 4. Logging para depuração (`java.util.logging`)
O mecanismo de logging registra o passo a passo do sistema a cada evento do usuário, usando os níveis **`FINE`**, **`FINER`** e **`FINEST`**, além de `entering()` e `exiting()` para rastrear a entrada e a saída dos métodos. O resultado é gravado em arquivo para conferência do funcionamento.

---

## 🪵 Mecanismo de logging

Caminho percorrido por uma mensagem de log, do código até o arquivo:

```
Código Java ──► Logger ──► LogRecord ──► Filter ──► Handler ──► Formatter ──► Arquivo de log
```

| Etapa | Papel no projeto |
|---|---|
| **Logger** | Ponto de entrada. Cada classe obtém o seu e registra mensagens nos níveis `FINE`, `FINER` e `FINEST`. |
| **LogRecord** | Objeto criado a cada chamada, com os metadados do evento: nível, mensagem, ID da thread, classe e método de origem e data/hora. |
| **Filter** (`AplicacaoFilter`) | Método `isLoggable(LogRecord)` libera apenas os logs originados no pacote `com.edu.agenda`, evitando que logs internos do Swing poluam o arquivo. |
| **Handler** (`LogConfig`) | Destino dos registros: `FileHandler` (grava em `logs/execucao_sistema.log`) e `ConsoleHandler` (exibe no terminal), ambos com `Level.ALL`. |
| **Formatter** (`MyFormatter`) | Método `format(LogRecord)` monta a linha final do arquivo. |

### Formato das linhas do arquivo de log

Cada registro ocupa uma linha, com campos separados por `::`:

```
threadID::level::sourceClass::sourceMethod::date::message
```

<!-- Substitua pela linha real de logs/execucao_sistema.log -->
```
[cole aqui uma linha real gerada pela aplicação]
```

---

## 🗂️ Principais classes

| Classe | Responsabilidade |
|---|---|
| `Main` | Ponto de entrada da aplicação |
| `MainFrame` | Tela principal em Swing e tratamento dos eventos do usuário |
| `CompromissoDAO` | Acesso ao banco de dados via JDBC |
| `AplicacaoFilter` | Filter do logging (somente logs do pacote `com.edu.agenda`) |
| `LogConfig` | Configuração do logging (Handlers e níveis) |
| `MyFormatter` | Formatação das linhas do arquivo de log |

---

## 🛠️ Tecnologias

- Java **[versão]**
- Java Swing
- JDBC com **[nome do banco de dados]**
- `java.util.logging`
- IntelliJ IDEA
- Git e GitHub

---

## ▶️ Como executar

### Pré-requisitos

- JDK **[versão]** instalado
- **[Banco de dados]** instalado e em execução
- Driver JDBC do banco no *classpath* do projeto

### Passo a passo

1. **Clone o repositório**

   ```bash
   git clone https://github.com/eduardohrcoelho/trabalho-final-pooII.git
   cd trabalho-final-pooII
   ```

2. **Crie o banco de dados** executando o script SQL do projeto:

   ```
   [caminho/do/script.sql]
   ```

3. **Configure a conexão** com o banco (URL, usuário e senha) em **[arquivo/classe de configuração]**.

4. **Execute a aplicação**, rodando a classe `Main` pela IDE (IntelliJ IDEA) ou pelo terminal.

5. Após usar o sistema, confira o arquivo de log gerado em:

   ```
   logs/execucao_sistema.log
   ```

> **Observação:** o envio de lembretes pelo WhatsApp usa o navegador padrão do computador (`Desktop.browse`), abrindo uma conversa em `wa.me` com o texto já preenchido. O usuário precisa confirmar o envio.

---

## 🎬 Vídeo de apresentação

Vídeo em formato PiP (*picture-in-picture*) explicando o mecanismo de logging (`Logger`, `Handler`, `LogRecord`, `Filter` e `Formatter`) e demonstrando o debugging na aplicação:

🔗 **[Link do vídeo](https://drive.google.com/drive/folders/1TVk_9ncA0H_gyFINhNWG-7nijoPtTcIQ)**

---

## 📄 Licença

Projeto acadêmico, desenvolvido para fins educacionais no IFMG — Campus Ouro Branco.
