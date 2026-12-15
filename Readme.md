# Tomichi

![Java](https://img.shields.io/badge/Java-25-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.16-brightgreen)
![Maven](https://img.shields.io/badge/Maven-Build-red)
![JUnit](https://img.shields.io/badge/JUnit-5-green)
![Mockito](https://img.shields.io/badge/Mockito-Testing-green)
![License](https://img.shields.io/badge/License-GPLv3-blue)
![Status](https://img.shields.io/badge/Status-In%20Development-yellow)

## Sobre o projeto

O **Tomichi** é uma aplicação de gerenciamento de tarefas e hábitos desenvolvida em Java, com foco na organização pessoal, construção de rotinas e acompanhamento do progresso individual.

Seu principal diferencial é a proposta de acompanhamento por pessoas de confiança, denominadas **supporters**, que poderão acompanhar atividades e hábitos compartilhados voluntariamente pelo usuário.

O projeto está sendo desenvolvido com foco em:

- Arquitetura de software sustentável.
- Separação de responsabilidades.
- Modelagem de domínio.
- Qualidade e manutenção de código.
- Testes automatizados.
- Segurança e privacidade.
- Evolução incremental da aplicação.

> O Tomichi está em desenvolvimento ativo. Atualmente, possui uma camada de domínio funcional, 15 casos de uso para gerenciamento de tarefas, persistência em memória e testes unitários. A implementação da API REST está planejada para as próximas etapas.

---

## Proposta do produto

O Tomichi trabalha com dois papéis principais.

| Papel | Responsabilidade |
|---|---|
| Performer | Criar, organizar e realizar atividades e hábitos. |
| Supporter | Acompanhar atividades cujo compartilhamento tenha sido autorizado pelo performer. |

A proposta permite que um performer possua múltiplos supporters e que um supporter acompanhe diferentes performers.

O compartilhamento deverá respeitar as configurações individuais de privacidade de cada tarefa.

As entidades iniciais desses papéis e seus relacionamentos já estão presentes no domínio. A gestão dos vínculos e o controle efetivo de acesso serão implementados posteriormente.

---

## Funcionalidades

### Gerenciamento de tarefas

- [x] Criação de tarefas.
- [x] Consulta por identificador.
- [x] Listagem de tarefas.
- [x] Exclusão de tarefas.
- [x] Alteração de título.
- [x] Alteração de descrição.
- [x] Remoção de descrição.
- [x] Alteração de status.
- [x] Alteração da data de início.
- [x] Reagendamento do prazo planejado.
- [x] Ativação e desativação de tarefas.
- [x] Configuração de frequência.
- [x] Configuração de compartilhamento.
- [x] Configuração de privacidade.
- [x] Histórico de alterações de execução.
- [x] Registro da conclusão efetiva.
- [ ] Configuração dos dias de recorrência.
- [ ] Geração automática de novas ocorrências.
- [ ] Indicadores de desempenho.

### Gerenciamento de usuários

Atualmente, uma interface provisória de terminal permite:

- Cadastro de performers.
- Consulta de usuários pelo username.
- Atualização de username e e-mail.
- Exclusão de usuários.
- Listagem de usuários cadastrados.

O gerenciamento de usuários ainda será migrado para a arquitetura de casos de uso utilizada pelas tarefas.

### Compartilhamento e acompanhamento

- [x] Modelagem inicial de performers e supporters.
- [x] Modelagem do relacionamento entre usuários.
- [x] Configuração de tarefas privadas e compartilhadas.
- [ ] Gerenciamento de vínculos entre usuários.
- [ ] Convites para supporters.
- [ ] Aceitação e remoção de vínculos.
- [ ] Controle de acesso às tarefas compartilhadas.
- [ ] Acompanhamento do progresso.
- [ ] Notificações.

As configurações de compartilhamento já existem, mas ainda não representam um sistema completo de autorização.

---

## Arquitetura

O Tomichi utiliza uma arquitetura em camadas, incorporando princípios de Clean Architecture e Domain-Driven Design (DDD).

A organização busca manter as regras de negócio independentes dos detalhes de infraestrutura e das interfaces externas.

### Princípios utilizados

| Conceito | Aplicação |
|---|---|
| Layered Architecture | Separação entre domínio, aplicação e infraestrutura. |
| Clean Architecture | Independência do domínio em relação aos detalhes externos. |
| Domain-Driven Design | Modelagem orientada às regras de negócio. |
| Single Responsibility Principle | Separação das responsabilidades das classes. |
| Dependency Injection | Dependências recebidas pelo construtor. |
| Repository Pattern | Abstração dos mecanismos de persistência. |
| Use Case Pattern | Isolamento das operações da aplicação. |
| DTO Pattern | Representações específicas de entrada e saída. |
| Encapsulation | Proteção do estado interno dos modelos. |

Esses princípios são adotados de maneira incremental, conforme as necessidades do projeto.

### Estrutura de diretórios

Estrutura simplificada dos principais pacotes:

```text
src/
├── main/
│   └── java/
│       └── io.github.vitorhgomesl.tomichi/
│           │
│           ├── application/
│           │   └── task/
│           │       ├── input/
│           │       ├── output/
│           │       └── usecase/
│           │           ├── configuration/
│           │           ├── creation/
│           │           ├── execution/
│           │           ├── lifecycle/
│           │           ├── query/
│           │           └── sharing/
│           │
│           ├── domain/
│           │   ├── enums/
│           │   ├── exception/
│           │   ├── interfaces/
│           │   ├── model/
│           │   ├── TaskId.java
│           │   └── TaskRepository.java
│           │
│           ├── infrastructure/
│           │   └── repository/
│           │
│           └── Main.java
│
└── test/
    └── java/
        └── io.github.vitorhgomesl.tomichi/
            ├── application/
            ├── infrastructure/
            └── model/
```

### Camada de domínio

Responsável pela representação das entidades, estados e regras de negócio.

O domínio concentra comportamentos como:

- Validação de atributos.
- Transições de estado.
- Consistência entre datas.
- Gerenciamento do histórico.
- Configuração das tarefas.
- Identificação das entidades.

As regras de tarefas são executadas pelo domínio, evitando sua duplicação nos casos de uso.

### Camada de aplicação

Responsável por coordenar as operações do sistema.

Os casos de uso possuem responsabilidades específicas e são organizados de acordo com o comportamento que representam.

Em geral, uma operação de atualização segue o fluxo:

1. Receber e validar os dados de entrada.
2. Recuperar a tarefa pelo repositório.
3. Executar a operação de domínio.
4. Persistir o estado atualizado.
5. Converter o resultado em um DTO de saída.

### Camada de infraestrutura

Responsável pelas implementações concretas dos mecanismos de armazenamento.

Atualmente, a persistência é realizada em memória.

A utilização de contratos de repositório permite evoluir para um banco de dados relacional sem concentrar detalhes de persistência nas regras de negócio.

---

## Casos de uso

A camada de aplicação possui atualmente **15 UseCases**, distribuídos em seis grupos funcionais.

### Creation

Responsável pela criação de tarefas.

| UseCase | Operação |
|---|---|
| CreateTaskUseCase | Criar uma nova tarefa. |

### Configuration

Responsável pelas configurações gerais da tarefa.

| UseCase | Operação |
|---|---|
| ChangeTaskTitleUseCase | Alterar o título. |
| ChangeTaskDescriptionUseCase | Alterar a descrição. |
| RemoveTaskDescriptionUseCase | Remover a descrição. |
| ChangeTaskFrequencyUseCase | Alterar a frequência. |

### Execution

Responsável pelas alterações do estado de execução.

| UseCase | Operação |
|---|---|
| ChangeTaskStatusUseCase | Alterar o status atual. |
| ChangeTaskStartDateUseCase | Alterar a data de início. |
| RescheduleTaskUseCase | Alterar o prazo planejado. |

### Lifecycle

Responsável pelo ciclo de vida das tarefas.

| UseCase | Operação |
|---|---|
| ActivateTaskUseCase | Ativar uma tarefa. |
| DeactivateTaskUseCase | Desativar uma tarefa. |
| DeleteTaskUseCase | Excluir uma tarefa. |

### Query

Responsável pelas operações de consulta.

| UseCase | Operação |
|---|---|
| GetTaskByIdUseCase | Consultar uma tarefa pelo identificador. |
| GetTasksUseCase | Listar as tarefas armazenadas. |

### Sharing

Responsável pelas configurações de compartilhamento.

| UseCase | Operação |
|---|---|
| ShareTaskWithSupportersUseCase | Habilitar o compartilhamento. |
| MakeTaskPrivateUseCase | Tornar a tarefa privada. |

### Decisão arquitetural

A utilização de casos de uso específicos permite que operações distintas evoluam independentemente.

Essa abordagem favorece:

- Testes unitários isolados.
- Facilidade de manutenção.
- Clareza das operações de negócio.
- Evolução independente das funcionalidades.
- Identificação das dependências de cada operação.
- Implementação futura de regras específicas de autorização.

Embora essa estratégia aumente a quantidade de classes, a organização por grupos funcionais facilita a navegação pelo código.

---

## Fluxo de dados

### Fluxo atual

```mermaid
flowchart TD
    A[Chamador] --> B[Input DTO]
    B --> C[UseCase]
    C --> D[TaskRepository]
    D --> E[TaskModel]
    C --> E
    E --> F[Regras de negócio]
    F --> G[Estado atualizado]
    G --> C
    C --> H[Persistência]
    H --> I[Output DTO]
    I --> J[Chamador]
```

### Fluxo planejado para a API REST

```mermaid
flowchart TD
    A[Cliente HTTP] --> B[Controller]
    B --> C[Input DTO]
    C --> D[UseCase]
    D --> E[Domain Model]
    D --> F[Repository Interface]
    F --> G[Repository Implementation]
    G --> H[(Database)]
    D --> I[Output DTO]
    I --> B
    B --> J[HTTP Response]
```

A segunda representação corresponde à arquitetura planejada. Controllers, endpoints HTTP e banco de dados ainda não estão implementados.

---

## Injeção de dependências

Os casos de uso recebem suas dependências pelo construtor.

Exemplo:

```java
public class ChangeTaskStatusUseCase {

    private final TaskRepository repository;

    public ChangeTaskStatusUseCase(TaskRepository repository) {
        this.repository = repository;
    }
}
```

O caso de uso depende do contrato `TaskRepository`, e não diretamente da implementação `InMemoryTaskRepository`.

Isso permite substituir o mecanismo de armazenamento sem modificar o comportamento principal do caso de uso.

Também possibilita a utilização de dependências simuladas durante os testes unitários com Mockito.

Os casos de uso estão anotados com `@Service`, preparando sua integração com o mecanismo de injeção de dependências do Spring.

A inicialização atual da aplicação, entretanto, ainda utiliza uma CLI construída manualmente.

---

## Data Transfer Objects

A camada de aplicação utiliza DTOs para representar os dados recebidos e retornados por seus casos de uso.

### Inputs

Os DTOs de entrada representam os dados necessários para uma determinada operação.

Exemplo:

```java
public record ChangeTaskStatusInput(
        @NonNull TaskId taskId,
        @NonNull TaskStatus taskStatus
) {
}
```

A utilização de inputs específicos permite estabelecer os atributos obrigatórios de cada operação.

Operações que necessitam somente do identificador da tarefa podem receber diretamente um `TaskId`, evitando DTOs desnecessários.

### Outputs

Atualmente, existem duas representações principais de saída.

| DTO | Responsabilidade |
|---|---|
| TaskOutput | Representação geral de uma tarefa. |
| TaskRecordOutput | Representação de um registro de execução. |

As alterações de configuração retornam `TaskOutput`, enquanto as operações relacionadas ao estado de execução retornam `TaskRecordOutput`.

A conversão entre os modelos de domínio e os DTOs utiliza métodos estáticos de mapeamento:

```java
TaskOutput.from(task);
```

```java
TaskRecordOutput.from(record);
```

A separação permite evoluir os contratos de saída independentemente dos modelos internos.

O isolamento completo das representações de domínio nos DTOs será refinado antes da exposição da API REST.

---

## Modelagem de domínio

### Principais classes

| Classe | Responsabilidade |
|---|---|
| UserModel | Representação dos dados comuns dos usuários. |
| UserPerformerModel | Representação de quem realiza as atividades. |
| UserSupporterModel | Representação de quem acompanha as atividades. |
| SupportRelationshipModel | Representação do relacionamento entre usuários. |
| TaskModel | Configuração, estado e regras de negócio das tarefas. |
| TaskRecordModel | Registro imutável do estado de execução. |
| TaskId | Identificação das tarefas baseada em UUID. |
| TaskRepository | Contrato de persistência das tarefas. |

### TaskModel

A `TaskModel` atua como raiz do agregado responsável pelo gerenciamento da tarefa e de seu histórico.

Suas responsabilidades incluem:

- Controle da identidade da tarefa.
- Gerenciamento dos registros de execução.
- Validação de título e descrição.
- Controle de status.
- Validação de datas.
- Configuração de frequência.
- Ativação e desativação.
- Configuração de privacidade.
- Preservação do histórico.

As alterações são realizadas por métodos de domínio específicos, evitando a utilização indiscriminada de setters.

### TaskRecordModel

O `TaskRecordModel` representa um estado de execução registrado em determinado momento.

É implementado utilizando um `record` Java, garantindo a imutabilidade de seus componentes.

Cada registro contém:

| Atributo | Responsabilidade |
|---|---|
| recordId | Identificador sequencial dentro da tarefa. |
| taskStatus | Status registrado. |
| taskScheduledAt | Prazo planejado de conclusão. |
| recordCreatedAt | Data de criação do registro. |
| taskCompletedAt | Data efetiva de conclusão, quando existente. |
| taskStartDate | Data planejada de início. |

### Histórico de execução

O Tomichi preserva os estados anteriores de uma tarefa.

Em vez de sobrescrever um registro existente, alterações relacionadas à execução geram novos registros.

```mermaid
flowchart LR
    A[Record 0: PENDING] --> B[Record 1: PAUSED]
    B --> C[Record 2: PENDING]
    C --> D[Record 3: DONE]
```

Nesse exemplo, todos os estados anteriores são preservados.

O registro mais recente representa o estado atual da tarefa.

Alterações como título, descrição, frequência e compartilhamento modificam diretamente a configuração da tarefa, sem gerar novos registros de execução.

Essa estratégia estabelece uma base para futuras funcionalidades de acompanhamento e análise de progresso.

Atualmente, os registros representam mudanças de estado. A modelagem de ocorrências individuais de hábitos recorrentes ainda será desenvolvida.

### Encapsulamento do histórico

A lista interna de registros não pode ser modificada diretamente por meio do getter.

```java
public List<TaskRecordModel> getTaskRecords() {
    return List.copyOf(taskRecords);
}
```

Dessa forma, as alterações devem ocorrer por meio dos comportamentos definidos pelo domínio.

---

## Regras de negócio

### Título

- Obrigatório.
- Não pode estar vazio.
- Possui limite de 100 caracteres.
- Espaços excedentes no início e no final são removidos.

### Descrição

- Opcional.
- Possui limite de 800 caracteres.
- Quando informada, não pode estar vazia.
- Pode ser removida por uma operação específica.

### Datas

- O prazo planejado não pode anteceder a data de início.
- A data de conclusão efetiva é registrada quando a tarefa recebe o status `DONE`.
- A conclusão pode ocorrer antes ou depois do prazo planejado.
- Alterações de datas preservam os registros anteriores.

### Estado inicial

Uma tarefa recém-criada possui:

- Status `PENDING`.
- Frequência `ONETIME`.
- Configuração ativa.
- Visibilidade privada.
- Primeiro registro de execução.
- Prazo inicial de um dia após a data de início.

Caso a data de início não seja informada, a data e hora atuais são utilizadas.

---

## Status das tarefas

| Status | Descrição |
|---|---|
| PENDING | Aguardando execução. |
| DONE | Concluída. |
| WAITING | Aguardando uma ação ou condição externa. |
| PAUSED | Temporariamente pausada. |

Alterar uma tarefa para `DONE` registra sua conclusão efetiva.

Ao alterar o status para outro valor, a conclusão do estado atual é removida, sem modificar os registros históricos.

Uma tentativa de alterar uma tarefa para o status que ela já possui é rejeitada pelo domínio.

---

## Frequências

| Frequência | Comportamento previsto |
|---|---|
| ONETIME | Execução única. |
| DAILY | Recorrência diária. |
| WEEKLY | Recorrência semanal. |
| MONTHLY | Recorrência mensal. |

A configuração do tipo de frequência já está disponível por meio de um caso de uso específico.

O mecanismo responsável pela geração automática de ocorrências, configuração de dias e transição entre ciclos ainda será implementado.

---

## Persistência

Atualmente, o armazenamento de tarefas é realizado pelo `InMemoryTaskRepository`.

A implementação utiliza:

```java
Map<TaskId, TaskModel>
```

As operações são definidas pelo contrato `TaskRepository`.

| Método | Responsabilidade |
|---|---|
| save | Armazenar ou atualizar uma tarefa. |
| findById | Recuperar uma tarefa pelo identificador. |
| findAll | Recuperar as tarefas armazenadas. |
| delete | Excluir uma tarefa. |

Os casos de uso de atualização persistem explicitamente o agregado após executar as alterações de domínio.

Os dados armazenados em memória são perdidos quando a aplicação é encerrada.

A implementação futura utilizará PostgreSQL e Spring Data JPA.

---

## Tratamento de exceções

O projeto utiliza exceções específicas para representar determinadas situações de negócio.

| Exceção | Responsabilidade |
|---|---|
| TaskNotFoundException | Representar uma tarefa inexistente. |
| UserNotFoundException | Representar um usuário inexistente. |
| IllegalArgumentException | Representar argumentos incompatíveis com as regras de negócio. |
| IllegalStateException | Representar operações incompatíveis com o estado atual. |
| NullPointerException | Representar a ausência de atributos obrigatórios protegidos por verificações de nulidade. |

Com a implementação da API REST, será desenvolvida uma estratégia centralizada de tratamento de exceções e conversão para respostas HTTP adequadas.

---

## Tecnologias

### Utilizadas atualmente

| Tecnologia | Finalidade |
|---|---|
| Java 25 | Linguagem principal. |
| Spring Boot 3.5.16 | Base do framework da aplicação. |
| Maven | Gerenciamento de dependências e build. |
| Lombok | Redução de código repetitivo. |
| JUnit 5 | Testes unitários. |
| Mockito | Simulação de dependências. |
| Git | Controle de versão. |
| GitHub | Hospedagem e gerenciamento do projeto. |

### Tecnologias planejadas

| Tecnologia | Finalidade |
|---|---|
| Spring Web | Desenvolvimento da API REST. |
| Spring Data JPA | Persistência de dados. |
| PostgreSQL | Banco de dados relacional. |
| Flyway | Versionamento do banco de dados. |
| Spring Security | Autenticação e autorização. |
| OpenAPI / Swagger | Documentação da API. |
| Docker | Conteinerização. |
| GitHub Actions | Integração contínua. |
| AWS | Infraestrutura e implantação. |

---

## Segurança

A segurança será desenvolvida como parte da evolução arquitetural do projeto.

Entre os objetivos estão:

- Autenticação segura.
- Autorização baseada na identidade do usuário.
- Verificação de propriedade das tarefas.
- Controle de acesso dos supporters.
- Proteção de informações pessoais.
- Validação de entradas.
- Tratamento seguro de exceções.
- Gerenciamento de credenciais e segredos.
- Prevenção de vulnerabilidades descritas pelo OWASP Top 10.
- Testes de segurança e autorização.

Atualmente, os mecanismos completos de autenticação e autorização ainda não estão implementados.

---

## Testes automatizados

O Tomichi utiliza JUnit 5 e Mockito para validar os comportamentos da aplicação.

### Cobertura atual

| Classe | Testes ativos | Responsabilidade |
|---|---:|---|
| TaskModelTest | 56 | Validação das regras de domínio. |
| CreateTaskUseCaseTest | 1 | Validação da criação de tarefas. |
| Total | 57 | |

Entre os comportamentos verificados estão:

- Inicialização de tarefas.
- Alterações de status.
- Registro de conclusão.
- Preservação de estados anteriores.
- Consistência entre datas.
- Conclusão antecipada ou atrasada.
- Validação de argumentos.
- Encapsulamento do histórico.
- Preservação do estado em operações inválidas.
- Criação de tarefas pela camada de aplicação.

### Estratégia de testes

Os testes são divididos de acordo com as responsabilidades das camadas.

**Testes de domínio**

Validam diretamente os modelos e suas regras de negócio, sem depender do Spring ou de mecanismos externos.

**Testes de aplicação**

Utilizam Mockito para simular as dependências dos casos de uso, permitindo verificar:

- Execução das operações.
- Interação com repositórios.
- Tratamento de falhas.
- Conversão dos resultados.
- Persistência das alterações.

A ampliação dos testes para os novos casos de uso constitui a próxima etapa do desenvolvimento.

Os testes de integração, persistência e segurança serão desenvolvidos conforme essas funcionalidades forem implementadas.

### Executando os testes

Na raiz do projeto:

```bash
mvn clean test
```

Para executar uma classe específica:

```bash
mvn test -Dtest=TaskModelTest
```

---

## Como executar

### Pré-requisitos

- JDK 25.
- Apache Maven.
- Git.
- IDE compatível com Java e Maven.

### Clonando o repositório

```bash
git clone https://github.com/VitorHGomesL/Tomichi.git
```

```bash
cd Tomichi
```

### Compilando o projeto

```bash
mvn clean compile
```

### Executando a aplicação atual

1. Abra o projeto como um projeto Maven na IDE.
2. Configure o SDK para Java 25.
3. Importe as dependências do Maven.
4. Execute o método `main` da classe:

```text
io.github.vitorhgomesl.tomichi.Main
```

A execução atual disponibiliza uma interface provisória de terminal para gerenciamento de usuários.

As operações de tarefas estão disponíveis por meio dos modelos e casos de uso Java.

O projeto ainda não inicia um servidor HTTP.

---

## Roadmap

### Etapa 1 — Fundação e domínio

- [x] Definição da proposta do produto.
- [x] Modelagem conceitual inicial.
- [x] Configuração do projeto Java.
- [x] Implementação das entidades iniciais.
- [x] Implementação das regras de tarefas.
- [x] Implementação do histórico de execução.
- [x] Implementação dos testes iniciais de domínio.

### Etapa 2 — Camada de aplicação

- [x] Implementação do contrato de repositório.
- [x] Implementação do armazenamento em memória.
- [x] Implementação dos DTOs.
- [x] Implementação dos casos de uso de criação.
- [x] Implementação dos casos de uso de consulta.
- [x] Implementação dos casos de uso de configuração.
- [x] Implementação dos casos de uso de execução.
- [x] Implementação dos casos de uso de ciclo de vida.
- [x] Implementação dos casos de uso de compartilhamento.
- [x] Organização dos casos de uso por funcionalidade.
- [x] Anotação dos casos de uso como componentes do Spring.
- [ ] Testes unitários de todos os casos de uso.
- [ ] Revisão dos contratos de entrada e saída.
- [ ] Implementação dos casos de uso de usuários.
- [ ] Implementação dos casos de uso de relacionamentos.

### Etapa 3 — API REST

- [ ] Inicialização completa do contexto Spring.
- [ ] Implementação dos controllers.
- [ ] Definição dos endpoints.
- [ ] Validação das requisições.
- [ ] Tratamento centralizado de exceções.
- [ ] Padronização das respostas HTTP.
- [ ] Documentação com OpenAPI.
- [ ] Testes de integração.

### Etapa 4 — Persistência

- [ ] Modelagem relacional definitiva.
- [ ] Configuração do PostgreSQL.
- [ ] Implementação das entidades de persistência.
- [ ] Integração com Spring Data JPA.
- [ ] Implementação das migrações com Flyway.
- [ ] Gerenciamento de transações.
- [ ] Testes de persistência.

### Etapa 5 — Segurança

- [ ] Implementação da autenticação.
- [ ] Implementação da autorização.
- [ ] Gerenciamento seguro de credenciais.
- [ ] Verificação da propriedade das tarefas.
- [ ] Controle de acesso dos supporters.
- [ ] Revisão de segurança baseada no OWASP.
- [ ] Testes de segurança.

### Etapa 6 — Funcionalidades avançadas

- [ ] Configuração de recorrência semanal.
- [ ] Configuração de recorrência mensal.
- [ ] Modelagem das ocorrências individuais.
- [ ] Geração automática de novos ciclos.
- [ ] Gerenciamento de vínculos entre usuários.
- [ ] Sistema de convites.
- [ ] Acompanhamento de tarefas compartilhadas.
- [ ] Indicadores de desempenho.
- [ ] Notificações.

### Etapa 7 — Infraestrutura e implantação

- [ ] Conteinerização com Docker.
- [ ] Configuração dos ambientes.
- [ ] Pipeline de integração contínua.
- [ ] Automação dos testes.
- [ ] Logging estruturado.
- [ ] Monitoramento da aplicação.
- [ ] Implantação em ambiente AWS.

---

## Desenvolvimento assistido por inteligência artificial

O Tomichi utiliza ferramentas de inteligência artificial como apoio ao desenvolvimento de software, incluindo:

- Discussões arquiteturais.
- Revisões de código.
- Identificação de problemas.
- Elaboração de testes.
- Documentação técnica.
- Planejamento de funcionalidades.

As sugestões são analisadas considerando as necessidades do produto, as regras de negócio e os princípios de engenharia de software adotados.

O objetivo é utilizar a inteligência artificial como ferramenta de produtividade e aprendizado, mantendo a compreensão técnica das decisões e implementações.

---

## Histórico do projeto

O Tomichi foi originalmente desenvolvido em Python.

A versão atual representa uma reconstrução do projeto em Java, com uma nova abordagem arquitetural e maior foco em engenharia de software, modelagem de domínio, testes e manutenção.

A implementação anterior está disponível em:

[Tomichi Python — versão desatualizada](https://github.com/VitorHGomesL/Tomichi-python-outdated)

---

## Licença

Este projeto está licenciado sob a GNU General Public License v3.0.

Consulte o arquivo [LICENSE](LICENSE) para mais informações.

---

## Autor

**Vitor Gomes**

Estudante de Análise e Desenvolvimento de Sistemas, com foco em desenvolvimento backend Java e engenharia de software.

- [GitHub](https://github.com/VitorHGomesL)
- [LinkedIn](https://www.linkedin.com/in/vitorhgomesl/)

---

**Tomichi — Habit and Task Management System**