# CampusLab - TP2: rastreabilidade

| Classe do diagrama | Arquivo                | Função                                                    |
| ------------------ | ---------------------- | --------------------------------------------------------- |
| Usuario            | Usuario.java           | Dados cadastrais e classe abstrata                        |
| Solicitante        | Solicitante.java       | Herda Usuario e representa aluno ou professor             |
| Responsavel        | Responsavel.java       | Herda Usuario e possui permissões administrativas         |
| Equipamento        | Equipamento.java       | Dados e situação de cada unidade                          |
| Emprestimo         | Emprestimo.java        | Solicitante, equipamento, datas e situação da operação    |
| StatusEquipamento  | StatusEquipamento.java | Situações dos equipamentos                                |
| StatusEmprestimo   | StatusEmprestimo.java  | Situações dos empréstimos                                 |
| CampusLab          | CampusLab.java         | Coleções, regras de negócio, consultas e arquivo de dados |
| Main               | Main.java              | Menus, entrada de dados e tratamento de exceções          |

O diagrama de classes e o código usam os mesmos atributos, métodos e relacionamentos. Os casos de uso UC01, UC02 e UC03 correspondem a solicitar(), analisar() e devolver() de CampusLab. O Main utiliza o retorno de isResponsavel() e getFuncao() de forma polimórfica. Os objetos são armazenados em ArrayList. Matrículas e patrimônios duplicados são verificados antes da inclusão.

**Decisões:** uma solicitação autorizada mantém o equipamento reservado e conta no limite de dois. O prazo é de sete dias desde a retirada. O cancelamento é permitido enquanto aguarda análise. Os dados são salvos em campuslab.dat. A matrícula simula o acesso por perfil; não há senha nesta versão.

**Ajuste de fluxo:** no UC01 a confirmação é coletada antes da chamada solicitar(), que valida as regras e registra a reserva. Os diagramas refletem essa ordem. Foram omitidas constantes técnicas de serialização do UML.
