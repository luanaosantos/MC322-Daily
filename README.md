# DAILY — Seu dia no seu tempo

Aplicativo de organização pessoal desenvolvido em Java 17+ com interface JavaFX.

## Requisitos

- JDK 17 ou superior
- Maven 3.9 ou superior
- Conexão com a internet na primeira execução (para baixar as dependências JavaFX)

## Executar no terminal

Na pasta raiz do projeto:

```bash
mvn clean javafx:run
```

No VS Code, abra a pasta raiz e execute o comando acima no terminal integrado. O JavaFX é baixado pelo Maven; não é necessário adicionar JARs manualmente.

## Dados locais

O DAILY grava os dados em `~/.daily/dados.ser` (pasta do usuário). O arquivo é criado automaticamente ao salvar alterações.

## Organização

- `src/`: classes de domínio, serviços, persistência e aplicação JavaFX.
- `docs/`: diagrama UML e documento de requisitos.
- `pom.xml`: configuração Maven e dependência JavaFX Controls.

## Observação

O projeto mantém as classes de domínio no pacote padrão para preservar a estrutura original do trabalho. A interface está em `App.java` e utiliza JavaFX Controls.
