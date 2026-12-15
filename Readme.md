# Tomichi

O **Tomichi** é um projeto de gerenciamento de tarefas e hábitos desenvolvido em Java. Seu objetivo é ajudar usuários a organizar atividades, construir rotinas e acompanhar seu progresso.

A proposta inclui o acompanhamento por **supporters**: pessoas autorizadas pelo usuário a visualizar suas atividades compartilhadas, preservando a privacidade das demais tarefas.

> **Status:** em desenvolvimento. O projeto possui regras de domínio, casos de uso para gerenciamento de tarefas, armazenamento em memória e testes unitários. A execução principal disponibiliza uma CLI de usuários. A API REST é a próxima etapa.

## Proposta do produto

O Tomichi trabalha com dois papéis:

| Papel | Responsabilidade |
|---|---|
| **Performer** | Criar, organizar e realizar suas atividades |
| **Supporter** | Acompanhar atividades cujo compartilhamento tenha sido autorizado |

A proposta permite que um performer tenha vários supporters e que um supporter acompanhe vários performers.

As classes iniciais desses papéis e do relacionamento já existem. A gestão dos vínculos e as regras de autorização ainda serão implementadas.

## Funcionalidades implementadas

### Tarefas

- Criação de tarefas com performer, título, descrição opcional e início planejado.
- Listagem, consulta por identificador e exclusão em memória.
- Atualização parcial de status, início e prazo planejado.
- Alteração de título e descrição diretamente pelo modelo.
- Ativação e desativação de tarefas.
- Configuração de visibilidade privada ou compartilhada.
- Configuração do tipo de frequência.
- Histórico das alterações de estado e datas.
- Validação de título, descrição e consistência entre início e prazo.
- Registro da conclusão efetiva, permitindo execução antecipada ou atrasada.

As operações de tarefas estão disponíveis por chamadas Java aos modelos e casos de uso. Ainda não existem rotas HTTP nem menu de tarefas na CLI.

### Usuários

A interface de terminal permite:

- Cadastrar performers.
- Consultar usuários pelo username.
- Atualizar username e e-mail.
- Excluir usuários.
- Listar os usuários cadastrados.

Os dados são armazenados em memória e são perdidos quando a aplicação é encerrada.

## Funcionalidades parcialmente implementadas

| Recurso | Situação atual |
|---|---|
| Recorrência | Existem os tipos de frequência, mas novos ciclos ainda não são gerados |
| Frequência semanal | Existe o campo de dias da semana, ainda sem operação de configuração |
| Frequência mensal | Existe o tipo `MONTHLY`, ainda sem configuração de dias do mês |
| Compartilhamento | A tarefa possui uma marca de visibilidade, mas ainda não há controle de acesso |
| Vínculos entre usuários | Existe o modelo do relacionamento, ainda sem operações de gestão |
| Integração com Spring | Existem componentes anotados, mas a inicialização atual ainda monta a CLI manualmente |

## Modelagem

| Classe | Responsabilidade |
|---|---|
| `UserModel` | Dados comuns dos usuários |
| `UserPerformerModel` | Representação de quem realiza as atividades |
| `UserSupporterModel` | Representação de quem acompanha as atividades |
| `SupportRelationshipModel` | Representação do vínculo entre performer e supporter |
| `TaskModel` | Configuração da tarefa e aplicação das regras de negócio |
| `TaskRecordModel` | Registro dos valores de execução em determinado momento |
| `TaskId` | Identificador de tarefa baseado em UUID |

### Tarefa e histórico

A `TaskModel` mantém a configuração da tarefa e uma lista de `TaskRecordModel`.

Cada alteração de status, início ou prazo gera um novo registro. Os registros anteriores são preservados, e o último representa o estado atual da execução.

Cada registro contém:

- Identificador sequencial dentro da tarefa.
- Status.
- Início planejado.
- Prazo planejado.
- Data de criação do registro.
- Data de conclusão efetiva, quando houver.

O histórico retornado pelo modelo não permite alteração externa da lista.

**Na implementação atual, os registros representam mudanças de estado.** Eles ainda não identificam separadamente cada ocorrência de um hábito recorrente.

### Status

| Status | Significado |
|---|---|
| `PENDING` | Aguardando execução |
| `DONE` | Concluída |
| `WAITING` | Aguardando uma ação externa |
| `PAUSED` | Temporariamente pausada |

Ao concluir uma tarefa, o horário atual é registrado como conclusão. Ao mudar para outro status, a conclusão do estado atual é removida, preservando os registros anteriores.

### Frequências

| Frequência | Finalidade prevista |
|---|---|
| `ONETIME` | Execução única |
| `DAILY` | Recorrência diária |
| `WEEKLY` | Recorrência em dias selecionados da semana |
| `MONTHLY` | Recorrência em dias selecionados do mês |

Atualmente, alterar a frequência modifica apenas a configuração. A geração automática de ocorrências será implementada posteriormente.

## Arquitetura

O projeto está organizado em camadas.

Os caminhos abaixo são relativos a `src/main/java/io/github/vitorhgomesl/tomichi/`.

| Caminho | Responsabilidade |
|---|---|
| `application/` | Casos de uso de tarefas |
| `application/input/` | Dados de entrada dos casos de uso |
| `application/output/` | Dados de saída da aplicação |
| `domain/model/` | Modelos e regras de negócio |
| `domain/enums/` | Status e frequências |
| `domain/exception/` | Exceções específicas do domínio |
| `domain/TaskId.java` | Identidade das tarefas |
| `domain/TaskRepository.java` | Contrato de armazenamento de tarefas |
| `domain/interfaces/` | CLI provisória e seu contrato |
| `infrastructure/repository/` | Implementações de armazenamento em memória |
| `Main.java` | Entrada atual da aplicação |

### Casos de uso

| Classe | Operação |
|---|---|
| `CreateTaskUseCase` | Criar tarefa |
| `GetTasksUseCase` | Listar tarefas |
| `GetTaskByIdUseCase` | Consultar tarefa pelo identificador |
| `UpdateTaskUseCase` | Atualizar status e datas |
| `DeleteTaskUseCase` | Excluir tarefa |

Os casos de uso recebem `TaskRepository` pelo construtor. A implementação atual é `InMemoryTaskRepository`, que utiliza um `HashMap`.

Essa separação permite usar um repositório simulado nos testes e implementar persistência em banco posteriormente.

### Fluxo de criação de uma tarefa

1. O chamador fornece um `CreateTaskInput`.
2. O `CreateTaskUseCase` constrói uma `TaskModel`.
3. O modelo valida os dados e cria o primeiro registro do histórico.
4. O caso de uso solicita o armazenamento ao `TaskRepository`.
5. A tarefa salva é convertida em `TaskOutput`.
6. A saída é devolvida ao chamador.

A CLI atual possui um fluxo independente: recebe os dados do terminal e utiliza `UserDAO` para gerenciar usuários.

## Tecnologias

### Utilizadas atualmente

| Tecnologia | Uso |
|---|---|
| Java 25 | Linguagem principal |
| Maven | Dependências, compilação e execução de testes |
| Spring Boot 3.5.16 | Base para integração e evolução da aplicação |
| Lombok | Geração de getters e verificações de nulidade |
| JUnit 5 | Testes automatizados |
| Mockito | Simulação de dependências nos testes |

### Planejadas

- Spring Web para a API REST.
- Spring Data JPA e PostgreSQL para persistência.
- Flyway para versionamento do banco.
- Spring Security para autenticação e autorização.
- Docker para execução em contêineres.
- GitHub Actions para integração contínua.
- AWS para implantação.

## Como executar

### Requisitos

- JDK 25.
- Maven instalado.
- IDE com suporte a projetos Maven, como IntelliJ IDEA.
- Acesso à internet para baixar dependências ainda não disponíveis localmente.

### Executar a CLI

1. Abra o projeto na IDE como um projeto Maven.
2. Aguarde a resolução das dependências.
3. Configure o SDK do projeto para Java 25.
4. Execute o método `main` da classe:

   `io.github.vitorhgomesl.tomichi.Main`

O terminal apresentará o menu de gerenciamento de usuários.

**A execução atual não inicia um servidor HTTP.**

## Testes

Para executar os testes pelo Maven, utilize na raiz do projeto:

```bash
mvn test
```

A suíte atual possui **62 testes ativos**:

| Classe | Quantidade | Foco |
|---|---:|---|
| `TaskModelTest` | 56 | Inicialização, status, datas, histórico e preservação dos dados |
| `CreateTaskUseCaseTest` | 1 | Criação e interação com o repositório |
| `UpdateTaskUseCaseTest` | 5 | Atualização, consistência das datas e tarefa inexistente |

Os testes de aplicação utilizam Mockito para simular `TaskRepository`.

Entre os comportamentos verificados estão:

- Estado inicial da tarefa.
- Registro e remoção da conclusão.
- Preservação dos registros anteriores.
- Proteção da lista de histórico.
- Rejeição de datas inconsistentes.
- Conclusão antes ou depois do prazo.
- Atualização conjunta de início e prazo.
- Preservação do estado em cenários de falha.
- Tratamento de tarefa inexistente na atualização.

Os arquivos de testes de usuários e relacionamentos ainda estão vazios. O teste antigo do repositório está comentado e precisa ser atualizado.

## Próximos passos

- [x] Definir a proposta inicial do produto.
- [x] Criar a modelagem conceitual inicial.
- [x] Configurar Java e Maven.
- [x] Implementar as regras iniciais de tarefas.
- [x] Implementar histórico de mudanças de execução.
- [x] Criar o contrato e o repositório de tarefas em memória.
- [x] Implementar os casos de uso de CRUD de tarefas.
- [x] Criar uma CLI provisória para usuários.
- [x] Implementar testes unitários de tarefas, criação e atualização.
- [ ] Completar validações de entradas, usuários e relacionamentos.
- [ ] Padronizar exceções e formatos dos dados de saída.
- [ ] Ampliar os testes de casos de uso e repositórios.
- [ ] Conectar a inicialização do Spring e registrar todos os casos de uso.
- [ ] Implementar controllers, rotas e tratamento de erros HTTP.
- [ ] Disponibilizar a edição das demais configurações de tarefas.
- [ ] Integrar PostgreSQL, JPA e migrações.
- [ ] Implementar autenticação e autorização.
- [ ] Definir ocorrências e implementar recorrência.
- [ ] Implementar gestão de supporters e compartilhamento autorizado.
- [ ] Implementar indicadores de acompanhamento.
- [ ] Documentar a API.
- [ ] Configurar integração contínua.
- [ ] Conteinerizar e implantar a aplicação.

## Desenvolvimento assistido por IA

O projeto utiliza inteligência artificial como apoio à revisão de código, documentação, discussão de arquitetura e elaboração de testes.

O desenvolvimento busca manter a compreensão das implementações e a validação das sugestões por meio das regras do produto e de testes.

## Origem

Esta versão é uma reconstrução em Java do projeto originalmente desenvolvido em Python.

A implementação anterior está disponível em [Tomichi Python — versão desatualizada](https://github.com/VitorHGomesL/Tomichi-python-outdated).

## Licença

O repositório contém a licença **GNU GPL v3**. Consulte o arquivo [LICENSE](LICENSE).

## Autor

**Vitor Gomes**

[GitHub](https://github.com/VitorHGomesL) · [LinkedIn](https://www.linkedin.com/in/vitorhgomesl/).linkedin.com/in/vitorhgomesl/)