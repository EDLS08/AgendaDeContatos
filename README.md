# Agenda de Contatos | Contact Manager

Aplicação de console desenvolvida em Java para demonstrar o gerenciamento de contatos, aplicando Programação Orientada a Objetos, coleções e serialização de objetos para persistência local em arquivo.

A implementação permite adicionar, listar, buscar, editar e remover contatos, além de salvar e recuperar os dados armazenados.

## Funcionalidades

- **Adicionar contatos:** registra nome e telefone.
- **Listar contatos:** exibe os contatos cadastrados.
- **Buscar contatos:** localiza um contato pelo nome, sem diferenciar letras maiúsculas e minúsculas.
- **Editar contatos:** atualiza o telefone de um contato encontrado pelo nome.
- **Remover contatos:** remove um contato da lista.
- **Salvar contatos:** grava os objetos em um arquivo local.
- **Carregar contatos:** recupera os contatos salvos ao iniciar o processo de carregamento.

> **Observação:** o arquivo `Main.java` contém uma sequência de demonstração das operações. A aplicação ainda não possui um menu interativo para entrada de dados pelo usuário.

## Tecnologias e conceitos

- Java
- Programação Orientada a Objetos (POO)
- `ArrayList` para armazenar os contatos
- Encapsulamento e métodos getters/setters
- Interface `Serializable`
- Serialização e desserialização com `ObjectOutputStream` e `ObjectInputStream`
- Manipulação de arquivos com `File`, `FileInputStream` e `FileOutputStream`
- Tratamento de exceções de entrada e saída

## Estrutura do projeto

```text
AgendaDeContatos/
├── src/
│   ├── Contato.java
│   ├── GerenciadorDeContatos.java
│   └── Main.java
├── .gitignore
└── README.md
```

### Responsabilidade das classes

- **Contato:** representa um contato, armazenando nome e telefone. Implementa `Serializable` para permitir a persistência dos objetos.
- **GerenciadorDeContatos:** mantém a coleção de contatos e implementa as operações de cadastro, listagem, busca, edição, remoção, gravação e leitura.
- **Main:** instancia o gerenciador e demonstra o fluxo de utilização das funcionalidades.

## Persistência dos dados

Os contatos são armazenados no arquivo `contato.ser`, criado no diretório em que o programa é executado.

A gravação utiliza serialização Java. Na leitura, os objetos são recuperados até o fim do arquivo. Caso o arquivo ainda não exista, a agenda é iniciada vazia.

## Como executar

**Requisitos:** JDK instalado e configurado no ambiente.

Na raiz do projeto, compile os arquivos:

```bash
javac -d out src/*.java
```

Execute a aplicação:

```bash
java -cp out Main
```

Após a execução, o programa demonstra operações com contatos e a gravação e recuperação dos dados no arquivo local.

## Objetivo de aprendizagem

Projeto desenvolvido para praticar a organização de classes em Java, manipulação de coleções, encapsulamento, tratamento de exceções e persistência de objetos em arquivos.

---

# English

A Java console application developed to demonstrate contact management using Object-Oriented Programming, collections, and object serialization for local file persistence.

The project supports adding, listing, searching, editing, and removing contacts, as well as saving and loading stored data.

## Features

- Add contacts with a name and phone number.
- List stored contacts.
- Search for a contact by name, ignoring case.
- Update a contact's phone number.
- Remove a contact.
- Save contacts to a local file.
- Load previously saved contacts.

> **Note:** `Main.java` currently runs a predefined demonstration of these operations. An interactive user input menu has not been implemented.

## Technologies and concepts

- Java
- Object-Oriented Programming (OOP)
- `ArrayList`
- Encapsulation and getters/setters
- Java object serialization
- File handling and exception handling

## Run

Compile from the project root:

```bash
javac -d out src/*.java
```

Run:

```bash
java -cp out Main
```

Contact data is stored locally in `contato.ser`.
