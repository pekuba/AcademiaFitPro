# AcademiaFitPro

Sistema desktop desenvolvido em Java, com interface gráfica em Swing e integração com banco de dados MySQL por meio de JDBC.

O projeto tem como objetivo auxiliar no gerenciamento de treinos de academia, permitindo que o usuário cadastre sua conta, registre treinos, adicione exercícios, visualize histórico e acompanhe sua evolução ao longo do tempo.

## Sobre o projeto

O AcademiaFitPro foi desenvolvido como projeto acadêmico com foco na aplicação prática de conceitos de Programação Orientada a Objetos, interface gráfica em Java, manipulação de dados e integração com banco de dados relacional.

A aplicação permite que cada usuário tenha seus próprios treinos cadastrados, utilizando um controle de usuário logado para organizar as informações de forma individual.

## Funcionalidades

- Cadastro de usuários
- Login de usuários
- Cadastro de treinos
- Cadastro de exercícios vinculados aos treinos
- Visualização do histórico de treinos
- Modificação de treinos cadastrados
- Repetição de treinos anteriores
- Acompanhamento da evolução do usuário
- Registro de cargas, séries e repetições
- Integração com banco de dados MySQL

## Tecnologias utilizadas

- Java
- Java Swing
- JDBC
- MySQL
- Programação Orientada a Objetos
- Visual Studio Code

## Estrutura do projeto

```text
ACADEMIAFITPRO/
├── lib/
│   └── mysql-connector-j-8.4.0.jar
├── script - banco/
│   └── academiafitpro_script.sql
├── src/
├── README.md
└── .gitignore
```

## Banco de dados

O projeto utiliza banco de dados MySQL.

O script de criação do banco está disponível na pasta:

```text
script - banco/academiafitpro_script.sql
```

Antes de executar o sistema, é necessário importar esse script no MySQL para criar as tabelas utilizadas pela aplicação.

Também é necessário configurar os dados de conexão com o banco na classe responsável pela conexão JDBC.

Exemplo de configuração:

```java
private static final String URL = "jdbc:mysql://localhost:3306/academiafitpro";
private static final String USER = "root";
private static final String PASS = "sua_senha";
```

## Como executar o projeto

1. Clone este repositório:

```bash
git clone https://github.com/seu-usuario/AcademiaFitPro.git
```

2. Abra o projeto em uma IDE Java, como Visual Studio Code, Eclipse, NetBeans ou IntelliJ IDEA.

3. Importe o script SQL no MySQL:

```text
script - banco/academiafitpro_script.sql
```

4. Configure a conexão com o banco de dados na classe de conexão JDBC.

5. Verifique se o conector MySQL está presente na pasta:

```text
lib/mysql-connector-j-8.4.0.jar
```

6. Execute a classe principal do projeto.

## Objetivo acadêmico

Este projeto foi criado com o objetivo de aplicar, na prática, conceitos estudados durante a graduação, como:

- Programação Orientada a Objetos
- Criação de interfaces gráficas com Java Swing
- Manipulação de eventos com ActionListener
- Organização de classes em camadas
- Integração com banco de dados usando JDBC
- Operações de cadastro, leitura, atualização e exclusão de dados

## Autor

Desenvolvido por Pedro Kuba Bloise.
