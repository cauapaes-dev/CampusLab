# CampusLab

Sistema de gerenciamento de equipamentos e empréstimos de laboratórios acadêmicos.

## Sobre o projeto

O CampusLab é um projeto acadêmico que tem como objetivo organizar o controle de equipamentos e solicitações de empréstimos de uma instituição de ensino.

No TP1 foram levantados os requisitos, elaborados os casos de uso e criado um protótipo em Java. No TP2, o programa passou a utilizar orientação a objetos, com classes, herança, polimorfismo, encapsulamento, coleções e tratamento de exceções.

## Funcionalidades

- Cadastro e consulta de usuários e equipamentos.
- Solicitação, análise e cancelamento de empréstimos.
- Registro de retirada e devolução.
- Controle de manutenção dos equipamentos.
- Consulta de solicitações e histórico.

## Estrutura do repositório

- `docs/` — Diagramas UML e relatório de rastreabilidade.
- `src/` — Código-fonte do programa em Java.

Os diagramas do TP2 incluem o diagrama de classes e os diagramas de sequência e comunicação dos cenários de solicitação, análise e devolução de empréstimo.

## Tecnologias utilizadas

- Java (JDK 21)
- IntelliJ IDEA Community Edition
- Draw.io
- Git e GitHub

## Como executar

Abra o projeto no IntelliJ, configure o JDK 21 e execute o arquivo `src/Main.java`.

O programa possui usuários cadastrados para demonstração:

- `ALU001` — Solicitante (aluno).
- `PRO001` — Solicitante (professor).
- `LAB001` — Responsável pelo laboratório.
- `INA001` — Solicitante inativo.

Os dados são armazenados localmente no arquivo `campuslab.dat`.

## Autor

Cauã Paes Brito — Projeto acadêmico (TP2).
