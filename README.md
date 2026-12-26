# Agenda de Contatos

Aplicacao de console em Java para adicionar, listar, buscar, editar, remover e salvar contatos em arquivo.

## Funcionalidades

- Adicionar contatos
- Listar contatos
- Buscar contato pelo nome
- Editar o telefone de um contato
- Remover contatos
- Persistir e carregar contatos em `contato.ser`

## Tecnologias

- Java
- Serializacao Java (`ObjectOutputStream` e `ObjectInputStream`)
- IntelliJ IDEA

## Como executar

Requisitos:

- JDK 8 ou superior

Na raiz do projeto, compile os arquivos:

```bash
javac -d out src/*.java
```

Execute o programa:

```bash
java -cp out Main
```

Os contatos sao armazenados no arquivo `contato.ser`, criado na pasta onde o programa foi executado.

## Estrutura

```text
src/
  Contato.java
  GerenciadorDeContatos.java
  Main.java
```
