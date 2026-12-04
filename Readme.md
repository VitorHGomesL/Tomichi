# Tomichi

O Tomichi é uma aplicação de gerenciamento de tarefas e hábitos que busca auxiliar usuários na organização de suas atividades, na construção de rotinas e no acompanhamento de seu progresso.

Seu principal diferencial é o acompanhamento compartilhado de atividades, permitindo que amigos, familiares ou mentores participem desse processo, sem comprometer a privacidade e a autonomia do usuário.

## Funcionalidades

- Gerenciamento de tarefas pontuais e recorrentes;
- Configuração de recorrências diárias, semanais e mensais;
- Seleção de múltiplos dias da semana ou do mês para realização de tarefas;
- Gerenciamento de status das atividades;
- Histórico de execução das tarefas;
- Acompanhamento de progresso;
- Vinculação entre usuários;
- Controle de visibilidade das tarefas;
- Gerenciamento de atividades privadas e compartilhadas.

## Tipos de usuário

### Performer

Responsável pela criação, organização e execução de suas atividades. Possui autonomia para gerenciar suas tarefas e escolher quais deseja compartilhar com seus Supporters.

### Supporter

Responsável por acompanhar o progresso de um ou mais Performers, tendo acesso apenas às atividades cujo compartilhamento tenha sido autorizado.

Um Performer pode possuir múltiplos Supporters, assim como um Supporter pode acompanhar múltiplos Performers.

## Gerenciamento de tarefas

O sistema busca atender desde tarefas simples e pontuais até atividades recorrentes que exigem acompanhamento contínuo.

As tarefas podem possuir diferentes frequências de execução:

| Frequência | Descrição |
|---|---|
| `ONE_TIME` | Execução única |
| `DAILY` | Execução diária |
| `WEEKLY` | Execução em dias específicos da semana |
| `MONTHLY` | Execução em dias específicos do mês |

Cada ocorrência de uma tarefa possui seu próprio status:

| Status | Descrição |
|---|---|
| `PENDING` | Aguardando execução |
| `DONE` | Concluída |
| `WAITING` | Aguardando uma ação externa |
| `PAUSED` | Temporariamente suspensa |

A renovação dos ciclos de tarefas recorrentes considera o status de cada ocorrência, preservando o histórico de execução e permitindo que o usuário decida sobre a continuidade de atividades ainda em andamento.

## Modelagem de dados

A modelagem inicial do sistema é composta por cinco entidades principais:

| Entidade | Responsabilidade |
|---|---|
| `UserPerformerModel` | Representação dos usuários executores |
| `UserSupporterModel` | Representação dos usuários acompanhantes |
| `SupportRelationshipModel` | Gerenciamento dos vínculos entre usuários |
| `TaskModel` | Definição e configuração das tarefas |
| `TaskRecordModel` | Registro individual das ocorrências e seus respectivos status |

A distinção entre `TaskModel` e `TaskRecordModel` permite manter as configurações da tarefa independentes de seu histórico de execução, evitando redundância de informações e possibilitando análises posteriores de desempenho.

## Stack tecnológica

O desenvolvimento será realizado de maneira incremental, incorporando as seguintes tecnologias conforme a evolução do projeto:

| Tecnologia | Aplicação |
|---|---|
| Java 25 | Linguagem principal |
| Maven | Gerenciamento de dependências e build |
| Spring Boot | Desenvolvimento da API REST |
| Spring Data JPA | Persistência de dados |
| PostgreSQL | Banco de dados relacional |
| Flyway | Versionamento do banco de dados |
| Spring Security | Autenticação e autorização |
| JUnit e Mockito | Testes automatizados |
| Docker | Conteinerização |
| AWS | Infraestrutura em nuvem |
| GitHub Actions | Integração contínua |
| GitHub Copilot | Desenvolvimento assistido por IA |

## Arquitetura

Inicialmente, o Tomichi adota uma arquitetura em camadas, buscando manter uma separação clara entre a representação das entidades, as regras de negócio, a persistência e o tratamento de exceções.

```text
src/
├── main/
│   ├── java/
│   │   └── io.github.vitorhgomesl.tomichi/
│   │       ├── model/
│   │       ├── enums/
│   │       ├── repository/
│   │       ├── service/
│   │       └── exception/
│   └── resources/
└── test/
    └── java/
```

Essa estrutura evoluirá de acordo com as necessidades da aplicação e sua integração com o ecossistema Spring.

## Roadmap

- [x] Definição do escopo inicial
- [x] Modelagem conceitual do banco de dados
- [x] Configuração do projeto Java e Maven
- [ ] Implementação das entidades e regras de negócio
- [ ] Persistência em memória
- [ ] Integração com PostgreSQL
- [ ] Desenvolvimento da API REST
- [ ] Implementação das regras de recorrência
- [ ] Compartilhamento de tarefas e controle de permissões
- [ ] Autenticação e autorização
- [ ] Testes automatizados
- [ ] Documentação da API
- [ ] Conteinerização com Docker
- [ ] Implantação na AWS
- [ ] Configuração de CI/CD

## Desenvolvimento assistido por IA

O Tomichi também explora a utilização de inteligência artificial como ferramenta de suporte à engenharia de software, abrangendo atividades como elaboração de especificações técnicas, revisão de código, refatoração e geração de testes.

A proposta é integrar essas ferramentas ao processo de desenvolvimento sem abrir mão da compreensão das implementações, da autonomia técnica e da qualidade do software produzido.

## Status do projeto

**Em desenvolvimento.**

Esta versão representa uma reconstrução do [Tomichi original](https://github.com/VitorHGomesL/Tomichi), anteriormente desenvolvido em Python, utilizando agora Java e o ecossistema Spring.

## Autor

**Vitor Gomes**

[GitHub](https://github.com/VitorHGomesL) | [LinkedIn](https://www.linkedin.com/in/vitorhgomesl/)