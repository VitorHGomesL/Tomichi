/*
package io.github.vitorhgomesl.tomichi.infrastructure.repository;

import io.github.vitorhgomesl.tomichi.domain.TaskId;
import io.github.vitorhgomesl.tomichi.domain.enums.TaskStatus;
import io.github.vitorhgomesl.tomichi.domain.model.TaskModel;
import io.github.vitorhgomesl.tomichi.domain.model.TaskRecordModel;
import io.github.vitorhgomesl.tomichi.domain.model.UserPerformerModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.scheduling.config.Task;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;


class InMemoryTaskRepositoryTest {


    private TaskModel taskModel;
    private TaskRecordModel taskRecord;
    private UserPerformerModel userPerformer;
    private InMemoryTaskRepository repository;

    @BeforeEach
    void setUp(){
        repository = new InMemoryTaskRepository();
        userPerformer = new UserPerformerModel(
                UUID.randomUUID(),
                "Lucas",
                "lucas@email.com"
        );

        taskModel = new TaskModel(
                userPerformer,
                "Testar a criação de tasks e criar os testes",
                "Implementação de tasks");

    }

    @Test
    void shouldCreateTask(){

        TaskModel taskModel2 = new TaskModel(
                userPerformer,
                "Testar a criação de tasks e criar os testes de outro jeito!",
                "Implementação de tasks 2");

        repository.save(taskModel);
        repository.save(taskModel2);

        assertEquals(2, repository.FindAll().size());

    }

}*/